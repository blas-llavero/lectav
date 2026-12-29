/*
 * LECTAV — study workspace: explanatory quiz alongside searchable PDF.
 * Copyright (C) 2026 Blas Llavero
 * SPDX-License-Identifier: GPL-3.0-or-later
 */
package com.blasllavero.lectav

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

@Composable
internal fun StudentStudyScreen(
    source:LocalMaterial, relatedFiles:List<LocalMaterial>,
    usageGuard:ChatGPTUsageGuard
) {
    val context=LocalContext.current
    val scope=rememberCoroutineScope()
    val eligible=remember(source.id,relatedFiles) {
        relatedFiles.filter { it.courseKey==source.courseKey &&
            it.sessionKey==source.sessionKey &&
            it.name.endsWith(".pdf",true) }
            .sortedWith(compareBy<LocalMaterial> {
                when(it.type) {"lesson"->0;"exercise"->1;"solutions"->2;else->3}
            }.thenByDescending { it.createdAt })
    }
    var selectedId by remember(source.id) { mutableStateOf(source.id) }
    val current=eligible.firstOrNull { it.id==selectedId }
        ?:eligible.firstOrNull() ?:source
    var chooseDocument by remember { mutableStateOf(false) }
    var index by remember(current.id) { mutableStateOf<StudyPdfIndex?>(null) }
    var quiz by remember(current.id) { mutableStateOf<StudyQuiz?>(null) }
    var answers by remember(current.id) { mutableStateOf(emptyList<Int>()) }
    var questionIndex by remember(current.id) { mutableIntStateOf(0) }
    var loading by remember(current.id) { mutableStateOf(true) }
    var generation by remember(current.id) { mutableStateOf(false) }
    var error by remember(current.id) { mutableStateOf("") }
    var confirmRegenerate by remember(current.id) { mutableStateOf(false) }
    val auth by ChatGPTAuth.state.collectAsState()

    LaunchedEffect(current.id) {
        loading=true
        index=null
        error=""
        quiz=StudyQuizStore.load(context,current.id)
        quiz?.let { answers=StudyQuizStore.answers(context,it) }
        try {
            index=StudyPdfTools.loadIndex(context,current)
        } catch(e:CancellationException) {
            throw e
        } catch(e:Exception) {
            error=AppLanguageSupport.status(context,
                "No s'ha pogut llegir el text del PDF: ",
                "Cannot read PDF text: ",
                "No se puede leer el texto del PDF: ")+
                (e.localizedMessage ?: e.javaClass.simpleName)
        } finally { loading=false }
    }

    fun generateQuiz() {
        if(generation || index?.quizText.isNullOrBlank())return
        generation=true
        error=""
        scope.launch {
            try {
                val newQuiz=StudyQuizGenerator.create(
                    context.applicationContext,current,index!!.quizText,usageGuard)
                StudyQuizStore.save(context,newQuiz)
                quiz=newQuiz
                answers=List(newQuiz.questions.size) { -1 }
                questionIndex=0
            } catch(e:CancellationException) {
                throw e
            } catch(e:Exception) {
                error=e.localizedMessage ?: "No s'ha pogut crear el qüestionari."
            } finally { generation=false }
        }
    }

    Column(verticalArrangement=Arrangement.spacedBy(10.dp)) {
        Text(AppLanguageSupport.status(context,
            "Estudia i comprova els teus coneixements",
            "Study and check your understanding",
            "Estudia y comprueba tus conocimientos"),
            style=MaterialTheme.typography.titleLarge)
        Text(AppLanguageSupport.status(context,
            "Pots consultar el document mentre contestes. Cada resposta inclou una explicació.",
            "Consult the PDF while answering. Each answer includes a specific explanation.",
            "Consulta el PDF mientras respondes. Cada respuesta incluye una explicación."),
            style=MaterialTheme.typography.bodyMedium)
        Box(modifier=Modifier.fillMaxWidth()) {
            OutlinedButton(onClick={chooseDocument=true},
                modifier=Modifier.fillMaxWidth()) {
                Text(AppLanguageSupport.status(context,
                    "Document per repassar: ","Study document: ",
                    "Documento de repaso: ")+current.name.take(65))
            }
            DropdownMenu(expanded=chooseDocument,onDismissRequest={chooseDocument=false}) {
                eligible.forEach { doc ->
                    DropdownMenuItem(text={Text(doc.name.take(100))},
                        onClick={chooseDocument=false;selectedId=doc.id})
                }
            }
        }
        Text(AppLanguageSupport.status(context,
            "Qüestionari generat amb IA: és material de pràctica i pot contenir errors. Revisa les explicacions amb el PDF abans de fer-lo servir per avaluar.",
            "AI-generated practice may contain mistakes. Check explanations against the PDF before using it for assessment.",
            "La práctica generada con IA puede contener errores. Contrasta las explicaciones con el PDF antes de evaluar."),
            style=MaterialTheme.typography.bodySmall)
        if(error.isNotBlank())Text(error,color=MaterialTheme.colorScheme.error)
        if(loading)Text(AppLanguageSupport.status(context,
            "Preparant el document…","Preparing document…","Preparando documento…"))
        val wide=LocalConfiguration.current.screenWidthDp>=760
        if(wide) {
            Row(modifier=Modifier.fillMaxWidth().height(650.dp),
                horizontalArrangement=Arrangement.spacedBy(14.dp)) {
                SearchableStudyPdf(current,index,Modifier.weight(1f).fillMaxHeight())
                StudyQuizPanel(quiz,answers,questionIndex,loading,generation,
                    auth.inferenceAllowed,!index?.quizText.isNullOrBlank(),
                    onQuestion={questionIndex=it},onGenerate={
                        if(quiz!=null)confirmRegenerate=true else generateQuiz()
                    },onAnswer={ choice ->
                        quiz?.let { item ->
                            if(answers.getOrNull(questionIndex)==-1) {
                                answers=answers.toMutableList().apply {
                                    set(questionIndex,choice)
                                }
                                StudyQuizStore.saveAnswers(context,item,answers)
                            }
                        }
                    },onReset={
                        quiz?.let { item ->
                            answers=List(item.questions.size) { -1 }
                            questionIndex=0
                            StudyQuizStore.saveAnswers(context,item,answers)
                        }
                    },modifier=Modifier.weight(1f).fillMaxHeight())
            }
        } else {
            SearchableStudyPdf(current,index,Modifier.fillMaxWidth().height(485.dp))
            StudyQuizPanel(quiz,answers,questionIndex,loading,generation,
                auth.inferenceAllowed,!index?.quizText.isNullOrBlank(),
                onQuestion={questionIndex=it},onGenerate={
                    if(quiz!=null)confirmRegenerate=true else generateQuiz()
                },onAnswer={ choice ->
                    quiz?.let { item ->
                        if(answers.getOrNull(questionIndex)==-1) {
                            answers=answers.toMutableList().apply {
                                set(questionIndex,choice)
                            }
                            StudyQuizStore.saveAnswers(context,item,answers)
                        }
                    }
                },onReset={
                    quiz?.let { item ->
                        answers=List(item.questions.size) { -1 }
                        questionIndex=0
                        StudyQuizStore.saveAnswers(context,item,answers)
                    }
                },modifier=Modifier.fillMaxWidth().height(540.dp))
        }
    }
    if(confirmRegenerate)AlertDialog(
        onDismissRequest={confirmRegenerate=false},
        title={Text(AppLanguageSupport.status(context,
            "Tornar a generar el test?","Generate a new quiz?","¿Generar otro test?"))},
        text={Text(AppLanguageSupport.status(context,
            "Se substituirà el qüestionari desat i es reiniciaran les respostes. Es farà una nova consulta a ChatGPT.",
            "Saved questions and answers will be reset. A new ChatGPT request is required.",
            "Se sustituirán las preguntas y respuestas guardadas. Se hará otra consulta a ChatGPT."))},
        confirmButton={TextButton(onClick={
            confirmRegenerate=false
            generateQuiz()
        }) {Text(AppLanguageSupport.status(context,
            "Genera","Generate","Generar"))}},
        dismissButton={TextButton(onClick={confirmRegenerate=false}) {
            Text(AppLanguageSupport.status(context,"Cancel·la","Cancel","Cancelar"))
        }}
    )
}

@Composable
private fun StudyQuizPanel(
    quiz:StudyQuiz?,answers:List<Int>,questionIndex:Int,
    loading:Boolean,generating:Boolean,authorized:Boolean,sourceReady:Boolean,
    onQuestion:(Int)->Unit,onGenerate:()->Unit,
    onAnswer:(Int)->Unit,onReset:()->Unit,modifier:Modifier=Modifier
) {
    val context=LocalContext.current
    Column(modifier=modifier.verticalScroll(rememberScrollState()),
        verticalArrangement=Arrangement.spacedBy(12.dp)) {
        Text(AppLanguageSupport.status(context,
            "Qüestionari interactiu","Interactive quiz","Cuestionario interactivo"),
            style=MaterialTheme.typography.titleMedium)
        if(quiz==null) {
            if(!sourceReady && !loading)Text(AppLanguageSupport.status(context,
                "No hi ha text recuperable. Els PDF antics creats com a imatges poden requerir una versió amb text o un document original per construir preguntes fiables.",
                "No extractable text. Old image-only PDFs need a text-based source for trustworthy questions.",
                "No se ha podido extraer texto. Los PDF antiguos solo con imágenes necesitan un documento con texto."),
                style=MaterialTheme.typography.bodySmall)
            if(!authorized)Text(AppLanguageSupport.status(context,
                "Connecta ChatGPT des de Configuració per generar el test. Un cop desat, el podràs respondre sense Internet.",
                "Connect ChatGPT in Settings to create the quiz. Saved quizzes work offline.",
                "Conecta ChatGPT en Configuración para crear el cuestionario. Los test guardados funcionan sin Internet."),
                style=MaterialTheme.typography.bodySmall)
        }
        Button(onClick=onGenerate,
            enabled=sourceReady && !loading && !generating && authorized,
            modifier=Modifier.fillMaxWidth()) {
            Text(if(generating)AppLanguageSupport.status(context,
                "Generant preguntes…","Generating questions…","Generando preguntas…")
            else if(quiz!=null) AppLanguageSupport.status(context,
                "Crea un test nou","Create another quiz","Crear otro test")
            else AppLanguageSupport.status(context,
                "Genera 5 preguntes del PDF","Generate 5 questions from PDF",
                "Generar 5 preguntas del PDF"))
        }
        if(generating)CircularProgressIndicator()
        if(quiz!=null && quiz.questions.isNotEmpty()) {
            val total=quiz.questions.size
            val answered=answers.count { it in 0..3 }
            val correct=quiz.questions.indices.count {
                answers.getOrNull(it)==quiz.questions[it].correct
            }
            Text(AppLanguageSupport.status(context,"Progrés: ","Progress: ","Progreso: ")+
                answered.toString()+" / "+total+
                " · "+AppLanguageSupport.status(context,
                    "Encerts: ","Correct: ","Aciertos: ")+correct)
            val index=questionIndex.coerceIn(0,total-1)
            val question=quiz.questions[index]
            val chosen=answers.getOrNull(index) ?: -1
            Text((index+1).toString()+" / "+total+" · "+question.prompt,
                style=MaterialTheme.typography.titleSmall)
            question.choices.forEachIndexed { choice,option ->
                OutlinedButton(
                    onClick={onAnswer(choice)},
                    enabled=chosen==-1,
                    modifier=Modifier.fillMaxWidth()
                ) {
                    Text("ABCD"[choice].toString()+". "+option,
                        modifier=Modifier.fillMaxWidth())
                }
            }
            if(chosen in 0..3) {
                val isCorrect=chosen==question.correct
                Text(if(isCorrect)AppLanguageSupport.status(context,
                    "Resposta correcta","Correct answer","Respuesta correcta")
                else AppLanguageSupport.status(context,
                    "Resposta incorrecta","Incorrect answer","Respuesta incorrecta"),
                    color=if(isCorrect)MaterialTheme.colorScheme.primary
                    else MaterialTheme.colorScheme.error,
                    style=MaterialTheme.typography.titleSmall)
                Text(question.explanations[chosen])
                if(!isCorrect) {
                    Text(AppLanguageSupport.status(context,
                        "Per què la resposta correcta és bona:",
                        "Why the right answer is correct:",
                        "Por qué la respuesta correcta es válida:"),
                        style=MaterialTheme.typography.labelLarge)
                    Text(question.choices[question.correct]+" — "+
                        question.explanations[question.correct])
                }
                Text(AppLanguageSupport.status(context,
                    "Fragment de referència: ","Supporting document excerpt: ",
                    "Fragmento del documento: ")+question.sourceEvidence,
                    style=MaterialTheme.typography.bodySmall)
            }
            Row(modifier=Modifier.fillMaxWidth(),
                horizontalArrangement=Arrangement.SpaceBetween) {
                OutlinedButton(onClick={onQuestion(index-1)},
                    enabled=index>0) {
                    Text(AppLanguageSupport.status(context,
                        "Anterior","Previous","Anterior"))
                }
                OutlinedButton(onClick={onQuestion(index+1)},
                    enabled=index<total-1) {
                    Text(AppLanguageSupport.status(context,
                        "Següent","Next","Siguiente"))
                }
            }
            if(answered==total) {
                Text(AppLanguageSupport.status(context,
                    "Resultat final: ","Final result: ","Resultado final: ")+
                    correct.toString()+" / "+total,
                    style=MaterialTheme.typography.titleMedium)
                OutlinedButton(onClick=onReset) {
                    Text(AppLanguageSupport.status(context,
                        "Repeteix el mateix test","Retry this quiz","Repetir el mismo test"))
                }
            }
        }
    }
}
