// SPDX-License-Identifier: GPL-3.0-or-later
package com.blasllavero.lectav

import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

@Composable
internal fun CatalogueCredits() {
    val context=LocalContext.current
    var open by remember { mutableStateOf(false) }
    Text(AppLanguageSupport.status(context,
        "Els plans estatals són referències generals. Comprova la normativa de la teva regió.",
        "National plans are references. Check regional requirements.",
        "Los planes estatales son referencias. Comprueba la normativa regional."),
        style=MaterialTheme.typography.bodySmall)
    TextButton(onClick={open=true}) { Text("Fonts · Fuentes · Sources") }
    if(open) {
        val text=remember { context.assets.open("catalogue-notices.txt").bufferedReader().use { it.readText() } }
        val linkColor=MaterialTheme.colorScheme.primary
        val linkedText=remember(text,linkColor) {
            buildAnnotatedString {
                append(text)
                val style=TextLinkStyles(style=SpanStyle(color=linkColor,textDecoration=TextDecoration.Underline))
                Regex("https://[^\\s]+").findAll(text).forEach { match ->
                    addLink(LinkAnnotation.Url(match.value,style),match.range.first,match.range.last+1)
                }
            }
        }
        AlertDialog(onDismissRequest={open=false},confirmButton={
            TextButton(onClick={open=false}) { Text("OK") }
        },text={ androidx.compose.foundation.text.selection.SelectionContainer {
            Text(linkedText,Modifier.verticalScroll(rememberScrollState()))
        }})
    }
}

@Composable
internal fun OwnProgrammeEditor(country:String,region:String,stage:String,selected:(RegionalProgramme)->Unit) {
    val ctx=LocalContext.current
    val deviceLocales=androidx.core.app.LocaleManagerCompat.getSystemLocales(ctx)
    val labels=courseLabels[deviceLocales[0]?.language] ?: courseLabels.getValue("en")
    key(country,region,stage) {
        var open by remember { mutableStateOf(false) }
        val heading=labels.heading
        OutlinedButton(onClick={open=true},modifier=Modifier.fillMaxWidth()) { Text("+  $heading") }
        if(open) {
            var name by remember { mutableStateOf("") }
            var subjects by remember { mutableStateOf("") }
            var permitted by remember { mutableStateOf(false) }
            var error by remember { mutableStateOf(false) }
            val names=subjects.lines().map { it.trim() }.filter { it.isNotBlank() }.distinct()
            AlertDialog(onDismissRequest={open=false},title={Text(heading)},text={
                Column(Modifier.verticalScroll(rememberScrollState())) {
                    OutlinedTextField(name,{name=it.take(140)},singleLine=true,
                        label={Text(labels.course)})
                    Spacer(Modifier.height(8.dp))
                    OutlinedTextField(subjects,{subjects=it.take(6100)},minLines=3,maxLines=7,
                        label={Text(labels.modules)})
                    Text(labels.hint)
                    Row {
                        Checkbox(permitted,{permitted=it})
                        Text(labels.rights)
                    }
                    if(error) Text(labels.errorText)
                }
            },confirmButton={
                TextButton(enabled=permitted && name.trim().length>=4 && names.size in 1..40 &&
                    names.all { it.length in 3..150 },onClick={
                        runCatching { RegionalCurriculumCatalogue.createOwn(ctx,country,region,stage,name,names) }
                            .onSuccess { open=false;selected(it) }.onFailure { error=true }
                    }) { Text(labels.save) }
            },dismissButton={TextButton(onClick={open=false}) { Text(labels.cancel) }})
        }
    }
}

private data class CourseLabels(val heading:String,val course:String,val modules:String,val hint:String,val rights:String,val errorText:String,val save:String,val cancel:String)
private val courseLabels=mapOf(
    "ca" to CourseLabels("Afegeix un curs propi","Curs o titulació","Matèries o mòduls","Un per línia · 1–40 · mínim 3 caràcters. Títol de 4 o més.","Són dades pròpies o tinc permís per usar-les.","No s’ha pogut desar.","Desa","Cancel·la"),
    "es" to CourseLabels("Añade un curso propio","Curso o titulación","Materias o módulos","Uno por línea · 1–40 · mínimo 3 caracteres. Título de 4 o más.","Son datos propios o tengo permiso para usarlos.","No se ha podido guardar.","Guardar","Cancelar"),
    "en" to CourseLabels("Add your own course","Course or degree","Subjects or modules","One per line · 1–40 · 3+ characters. Title of 4 or more.","These are my data or I have permission to use them.","Could not save.","Save","Cancel"),
    "fr" to CourseLabels("Ajouter mon propre cours","Cours ou diplôme","Matières ou modules","Un par ligne · 1–40 · 3 caractères minimum. Titre de 4 caractères minimum.","Ces données m’appartiennent ou j’ai le droit de les utiliser.","Enregistrement impossible.","Enregistrer","Annuler"),
    "pt" to CourseLabels("Adicionar o meu próprio curso","Curso ou formação","Disciplinas ou módulos","Um por linha · 1–40 · mínimo de 3 caracteres. Título com pelo menos 4.","Os dados são meus ou tenho autorização para os usar.","Não foi possível guardar.","Guardar","Cancelar"),
    "de" to CourseLabels("Eigenen Kurs hinzufügen","Kurs oder Abschluss","Fächer oder Module","Ein Eintrag pro Zeile · 1–40 · mindestens 3 Zeichen. Titel ab 4 Zeichen.","Ich besitze diese Daten oder darf sie verwenden.","Speichern fehlgeschlagen.","Speichern","Abbrechen"),
    "ar" to CourseLabels("أضف دورتك الخاصة","الدورة أو الشهادة","المواد أو الوحدات","عنصر واحد في كل سطر · من 1 إلى 40 · 3 أحرف على الأقل. العنوان 4 أحرف على الأقل.","هذه بياناتي أو لدي إذن باستخدامها.","تعذر الحفظ.","حفظ","إلغاء"),
    "hi" to CourseLabels("अपना पाठ्यक्रम जोड़ें","पाठ्यक्रम या डिग्री","विषय या मॉड्यूल","हर पंक्ति में एक · 1–40 · कम से कम 3 अक्षर। शीर्षक में कम से कम 4 अक्षर।","यह मेरा डेटा है या मुझे इसके उपयोग की अनुमति है।","सहेजा नहीं जा सका।","सहेजें","रद्द करें"),
    "zh" to CourseLabels("添加自己的课程","课程或学位","科目或模块","每行一项，共 1–40 项，每项至少 3 个字符，标题至少 4 个字符。","这些数据归我所有或我已获准使用。","无法保存。","保存","取消"),
    "ja" to CourseLabels("自分のコースを追加","コースまたは学位","科目またはモジュール","1 行に 1 件、合計 1～40 件。各項目は 3 文字以上、タイトルは 4 文字以上。","自分のデータ、または使用許可を得たデータです。","保存できませんでした。","保存","キャンセル"),
)
