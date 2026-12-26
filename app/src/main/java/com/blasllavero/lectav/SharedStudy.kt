// SPDX-License-Identifier: GPL-3.0-or-later
package com.blasllavero.lectav

import android.net.Uri
import android.widget.MediaController
import android.widget.VideoView
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

// Project a course into the student library without creating a second bookmark or changing its content key.
internal fun SavedSettings.libraryCourses():List<SavedCourse> {
    val own=savedCourses.filter { it.role==activeRole }
    if(activeRole!="student")return own
    return (own+savedCourses.filter { it.role=="teacher" }.map { it.copy(role="student") })
        .distinctBy { it.countryCode to courseKey(it) }
}

internal fun matchingAvatar(pdf:LocalMaterial,files:List<LocalMaterial>):LocalMaterial? =
    if(pdf.sessionKey.isBlank())null else files.lastOrNull {
        it.courseKey==pdf.courseKey && it.sessionKey==pdf.sessionKey && it.type=="video"
    }

@Composable
internal fun LessonReader(pdf:LocalMaterial,files:List<LocalMaterial>,page:Int,query:String) {
    val ctx=LocalContext.current
    val choices=remember(pdf,files) {
        if(pdf.sessionKey.startsWith("index|"))files.filter {
            it.type=="video" && it.courseKey==pdf.courseKey &&
                it.sessionKey.substringBefore('|')==pdf.sessionKey.substringAfter('|')
        }.distinctBy { it.sessionKey } else listOfNotNull(matchingAvatar(pdf,files))
    }
    var selected by remember(pdf.id) { mutableIntStateOf(0) }
    val clip=choices.getOrNull(selected)
    if(choices.size>1) {
        var menu by remember { mutableStateOf(false) }
        Box {
            OutlinedButton(onClick={menu=true}) { Text(clip?.name ?: "Avatar") }
            DropdownMenu(expanded=menu,onDismissRequest={menu=false}) {
                choices.forEachIndexed { i,v ->
                    DropdownMenuItem(text={Text(v.name)},onClick={selected=i;menu=false})
                }
            }
        }
    }
    var visible by remember(pdf.id) { mutableStateOf(false) }
    var index by remember(pdf.id) { mutableStateOf<StudyPdfIndex?>(null) }
    var error by remember(pdf.id) { mutableStateOf("") }
    LaunchedEffect(pdf.id) {
        try { index=StudyPdfTools.loadIndex(ctx,pdf) }
        catch(e:CancellationException) { throw e }
        catch(e:Exception) { error=e.localizedMessage.orEmpty() }
    }
    if(error.isNotBlank())Text(error,color=MaterialTheme.colorScheme.error)
    if(clip!=null)OutlinedButton(onClick={visible=!visible}) {
        Text(if(visible)"Amaga l’avatar" else "Mostra l’avatar al costat del PDF")
    } else Text("No hi ha cap avatar vinculat a aquesta sessió.",style=MaterialTheme.typography.bodySmall)
    BoxWithConstraints(Modifier.fillMaxWidth()) {
        val wide=maxWidth>=600.dp
        val height=(androidx.compose.ui.platform.LocalConfiguration.current.screenHeightDp*0.78f).dp.coerceAtLeast(420.dp)
        Column {
            Row(Modifier.fillMaxWidth().height(height)) {
                SearchableStudyPdf(pdf,index,Modifier.weight(1f).fillMaxHeight(),page,query)
                if(visible && wide && clip!=null) {
                    Spacer(Modifier.width(10.dp))
                    SessionVideo(clip,Modifier.weight(0.78f).height(height*0.67f))
                }
            }
            if(visible && !wide && clip!=null)SessionVideo(clip,Modifier.fillMaxWidth().height(220.dp))
        }
    }
}

@Composable
private fun SessionVideo(file:LocalMaterial,modifier:Modifier) {
    val context=LocalContext.current
    var error by remember(file.id) { mutableStateOf(false) }
    val player=remember(file.id,context) {
        VideoView(context).apply {
            setMediaController(MediaController(context))
            setOnErrorListener { _,_,_ -> error=true;true }
        }
    }
    key(file.id) { AndroidView(factory={player},modifier=modifier) }
    DisposableEffect(player) {
        player.setVideoURI(Uri.parse(file.uri))
        player.start()
        onDispose { player.stopPlayback() }
    }
    if(error)Text("No s’ha pogut reproduir l’avatar.")
}

@Composable
internal fun LibrarySearch(documents:List<LocalMaterial>,open:(String,Int,String)->Unit) {
    val ctx=LocalContext.current
    var query by remember { mutableStateOf("") }
    var request by remember { mutableStateOf("") }
    var scanned by remember { mutableIntStateOf(0) }
    var skipped by remember { mutableIntStateOf(0) }
    val results=remember { mutableStateListOf<Pair<LocalMaterial,StudyPdfMatch>>() }
    val pdfs=remember(documents) { documents.filter { it.name.endsWith(".pdf",true) }.distinctBy { it.uri } }
    if(pdfs.isEmpty())return
    OutlinedTextField(query,{query=it.take(100)},modifier=Modifier.fillMaxWidth(),singleLine=true,
        label={Text(AppLanguageSupport.status(ctx,"Cerca a tots els PDF","Search all PDFs","Buscar en todos los PDF"))})
    Row {
        Button(onClick={request=query.trim()},enabled=query.isNotBlank() && query.trim()!=request) { Text("Cerca") }
        if(request.isNotEmpty())TextButton(onClick={request="";query=""}) { Text("Tanca la cerca") }
    }
    LaunchedEffect(request,pdfs) {
        results.clear();scanned=0;skipped=0
        if(request.isEmpty())return@LaunchedEffect
        for(doc in pdfs) {
            try {
                val hits=withContext(Dispatchers.IO) {
                    val idx=StudyPdfTools.loadIndex(ctx,doc)
                    StudyPdfTools.search(idx,request,Int.MAX_VALUE).distinctBy { it.page }
                }
                results.addAll(hits.map { doc to it })
            } catch(e:CancellationException) { throw e }
            catch(e:Exception) { skipped++ }
            scanned++
        }
    }
    if(request.isNotEmpty()) {
        Text("$scanned / ${pdfs.size} PDF · ${results.size} resultats · $skipped errors de lectura")
        androidx.compose.foundation.lazy.LazyColumn(Modifier.fillMaxWidth().heightIn(max=300.dp)) {
            items(results.size) { i ->
                val (doc,hit)=results[i]
                TextButton(onClick={open(doc.id,(hit.page ?:1)-1,request)}) {
                    Text(doc.name+" · "+(hit.page?.let { "pàg. $it" } ?:"text original")+"\n"+hit.excerpt)
                }
            }
        }
    }
}
