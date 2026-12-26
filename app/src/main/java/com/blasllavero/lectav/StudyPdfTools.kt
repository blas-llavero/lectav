/*
 * LECTAV — offline, searchable PDF companion for interactive lessons.
 * Copyright (C) 2026 Blas Llavero
 * SPDX-License-Identifier: GPL-3.0-or-later
 */
package com.blasllavero.lectav

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Color
import android.graphics.pdf.PdfRenderer
import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.tom_roush.pdfbox.android.PDFBoxResourceLoader
import com.tom_roush.pdfbox.io.MemoryUsageSetting
import com.tom_roush.pdfbox.pdmodel.PDDocument
import com.tom_roush.pdfbox.text.PDFTextStripper
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withContext
import java.io.File
import kotlin.coroutines.coroutineContext

internal data class StudyPdfIndex(val pages:List<String>,val originalSource:String) {
    val quizText:String get() = originalSource.takeIf { it.isNotBlank() }
        ?:pages.joinToString("\n").take(22_000)
    val sourceOnly:Boolean get() = pages.isEmpty() && originalSource.isNotBlank()
}
internal data class StudyPdfMatch(val page:Int?,val excerpt:String)

internal object StudyPdfTools {
    private const val MAX_PDF_BYTES=140L*1024L*1024L

    suspend fun loadIndex(context:Context, material:LocalMaterial):StudyPdfIndex =
        withContext(Dispatchers.IO) {
            require(material.name.endsWith(".pdf",true)) { "Cal seleccionar un PDF." }
            // Generated visual PDFs preserve their original Markdown privately.
            // This text can be searched without falsely claiming PDF page positions.
            val original=LocalPdfSource.readForMaterial(context,material).orEmpty()
            LocalPdfSource.pageText(context,Uri.parse(material.uri))?.let {
                return@withContext StudyPdfIndex(it,original)
            }
            val temp=File.createTempFile("lectav_study_",".pdf",context.cacheDir)
            try {
                context.contentResolver.openInputStream(Uri.parse(material.uri))?.use { input ->
                    temp.outputStream().buffered().use { out ->
                        val bytes=ByteArray(32*1024)
                        var total=0L
                        while(true) {
                            coroutineContext.ensureActive()
                            val n=input.read(bytes)
                            if(n<0)break
                            total+=n
                            require(total<=MAX_PDF_BYTES) {
                                "El PDF és massa gran per a la cerca de text."
                            }
                            out.write(bytes,0,n)
                        }
                    }
                } ?:error("No es pot llegir aquest PDF.")
                PDFBoxResourceLoader.init(context.applicationContext)
                val pageTexts=ArrayList<String>()
                PDDocument.load(temp,MemoryUsageSetting.setupTempFileOnly()).use { pdf ->
                    require(pdf.numberOfPages in 1..120) {
                        "Aquest PDF supera el límit de pàgines del cercador."
                    }
                    val stripper=PDFTextStripper()
                    for(number in 1..pdf.numberOfPages) {
                        coroutineContext.ensureActive()
                        stripper.startPage=number
                        stripper.endPage=number
                        pageTexts.add(stripper.getText(pdf))
                    }
                }
                StudyPdfIndex(pageTexts.takeIf { pages -> pages.any { it.isNotBlank() } }.orEmpty(),original)
            } catch(e:kotlinx.coroutines.CancellationException) { throw e }
            catch(e:Exception) {
                if(original.isBlank())throw e
                StudyPdfIndex(emptyList(),original)
            } finally { temp.delete() }
        }

    fun search(index:StudyPdfIndex,needle:String,maxResults:Int=20,byPage:Boolean=false):List<StudyPdfMatch> {
        val phrase=needle.trim().take(100)
        // Page searches keep only one excerpt per page, even for one-letter words.
        if(phrase.isEmpty() || (!byPage && phrase.length<2))return emptyList()
        val texts=if(index.pages.isNotEmpty())
            index.pages.mapIndexed { i,text -> (i+1) to text }
        else listOf(null to index.originalSource)
        val results=mutableListOf<StudyPdfMatch>()
        for((page,text) in texts) {
            var from=0
            while(results.size<maxResults) {
                val at=text.indexOf(phrase,from,ignoreCase=true)
                if(at<0)break
                val left=(at-60).coerceAtLeast(0)
                val right=(at+phrase.length+90).coerceAtMost(text.length)
                results.add(StudyPdfMatch(page,
                    text.substring(left,right).replace(Regex("""\s+""")," ").trim()))
                if(byPage)break
                from=at+phrase.length
            }
            if(results.size>=maxResults)break
        }
        return results
    }
    suspend fun render(context:Context,uri:String,pageIndex:Int):Pair<Bitmap,Int> =
        withContext(Dispatchers.IO) {
            val descriptor=context.contentResolver.openFileDescriptor(Uri.parse(uri),"r")
                ?:error("No es pot obrir el PDF.")
            descriptor.use { fd ->
                PdfRenderer(fd).use { renderer ->
                    require(renderer.pageCount>0)
                    val index=pageIndex.coerceIn(0,renderer.pageCount-1)
                    renderer.openPage(index).use { page ->
                        val width=650
                        val height=(width.toFloat()*page.height/page.width.coerceAtLeast(1))
                            .toInt().coerceIn(100,1600)
                        val bmp=Bitmap.createBitmap(width,height,Bitmap.Config.ARGB_8888)
                        bmp.eraseColor(Color.WHITE)
                        page.render(bmp,null,null,PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)
                        bmp to renderer.pageCount
                    }
                }
            }
        }
}

@Composable
internal fun SearchableStudyPdf(file:LocalMaterial,index:StudyPdfIndex?,
    modifier:Modifier=Modifier,initialPage:Int=0,initialQuery:String="") {
    val context=LocalContext.current
    var page by remember(file.id,initialPage) { mutableIntStateOf(initialPage) }
    var pages by remember(file.id) { mutableIntStateOf(0) }
    var image by remember(file.id) { mutableStateOf<Bitmap?>(null) }
    var pageError by remember(file.id) { mutableStateOf("") }
    var searchText by remember(file.id,initialQuery) { mutableStateOf(initialQuery) }
    val matches=remember(searchText,index) {
        index?.let { StudyPdfTools.search(it,searchText,Int.MAX_VALUE,byPage=true) }.orEmpty()
    }
    LaunchedEffect(file.uri,page) {
        image=null
        pageError=""
        try {
            val (bmp,count)=StudyPdfTools.render(context,file.uri,page)
            image=bmp
            pages=count
        } catch(e:Exception) {
            pageError=e.localizedMessage ?: "No es pot mostrar aquest PDF."
        }
    }
    Column(modifier=modifier,verticalArrangement=Arrangement.spacedBy(8.dp)) {
        Text(AppLanguageSupport.status(context,
            "PDF de consulta","Reference PDF","PDF de consulta"),
            style=MaterialTheme.typography.titleSmall)
        Text(file.name,style=MaterialTheme.typography.bodySmall,maxLines=2)
        OutlinedTextField(
            value=searchText,
            onValueChange={searchText=it.take(100)},
            modifier=Modifier.fillMaxWidth(),singleLine=true,
            label={Text(AppLanguageSupport.status(context,
                "Cerca paraules al document","Search words in document",
                "Busca palabras en el documento"))}
        )
        if(searchText.isNotBlank()) {
            if(index==null)Text(AppLanguageSupport.status(context,
                "Llegint el text del PDF…","Reading PDF text…","Leyendo el texto del PDF…"),
                style=MaterialTheme.typography.bodySmall)
            else if(matches.isEmpty())Text(AppLanguageSupport.status(context,
                "No s'han trobat coincidències en el text recuperable.",
                "No matches in extractable text.",
                "No hay coincidencias en el texto recuperable."),
                style=MaterialTheme.typography.bodySmall)
            else {
                if(index.sourceOnly)Text(AppLanguageSupport.status(context,
                    "Cerca al text original: aquest PDF és visual i no permet situar automàticament la coincidència en una pàgina.",
                    "Searching saved source text: visual PDF has no reliable page mapping.",
                    "Búsqueda en texto original: este PDF visual no tiene páginas asignables."),
                    style=MaterialTheme.typography.bodySmall)
                Column(modifier=Modifier.fillMaxWidth().heightIn(max=140.dp)
                    .verticalScroll(rememberScrollState()),
                    verticalArrangement=Arrangement.spacedBy(3.dp)) {
                    matches.forEach { hit ->
                        TextButton(onClick={hit.page?.let { page=it-1 }}) {
                            Text((hit.page?.let { it.toString()+" · " } ?: "")+hit.excerpt,
                                style=MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }
        }
        Row(modifier=Modifier.fillMaxWidth(),
            horizontalArrangement=Arrangement.SpaceBetween) {
            OutlinedButton(enabled=page>0,onClick={page--}) {
                Text(AppLanguageSupport.status(context,"Anterior","Previous","Anterior"))
            }
            Text((page+1).toString()+" / "+pages.coerceAtLeast(1),
                style=MaterialTheme.typography.bodyMedium)
            OutlinedButton(enabled=page<pages-1,onClick={page++}) {
                Text(AppLanguageSupport.status(context,"Següent","Next","Siguiente"))
            }
        }
        if(pageError.isNotBlank())
            Text(pageError,color=MaterialTheme.colorScheme.error)
        else if(image==null) CircularProgressIndicator()
        else Column(modifier=Modifier.fillMaxWidth().weight(1f)
            .verticalScroll(remember(file.id,page) { androidx.compose.foundation.ScrollState(0) })) {
            Image(bitmap=image!!.asImageBitmap(),
                contentDescription=AppLanguageSupport.status(context,
                    "Pàgina del PDF","PDF page","Página del PDF"),
                contentScale=ContentScale.FillWidth,
                modifier=Modifier.fillMaxWidth())
        }
    }
}
