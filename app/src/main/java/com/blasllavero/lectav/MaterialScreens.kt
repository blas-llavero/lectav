package com.blasllavero.lectav

import android.content.Intent
import android.media.MediaPlayer
import android.graphics.Bitmap
import android.graphics.pdf.PdfRenderer
import android.net.Uri
import android.provider.OpenableColumns
import android.widget.MediaController
import android.widget.Toast
import android.widget.VideoView
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.platform.LocalConfiguration
import kotlinx.coroutines.delay
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Composable
internal fun MaterialsScreen(
    course: SavedCourse,
    files: List<LocalMaterial>,
    plan: CoursePlan?,
    onAdd: suspend (String,String,String) -> Boolean,
    onOpen: (String) -> Unit,
    onUpdate: (String,Boolean) -> Unit,
    onRemove: (String) -> Unit,
    onGenerate: () -> Unit,
    onExported: (String, String) -> Unit
) {
    val context=LocalContext.current
    val scope=rememberCoroutineScope()
    var kind by remember { mutableStateOf("lesson") }
    var importError by remember { mutableStateOf(false) }
    var removeId by remember { mutableStateOf<String?>(null) }
    val picker=rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if(uri!=null) {
            importError=runCatching {
                context.contentResolver.takePersistableUriPermission(
                    uri,Intent.FLAG_GRANT_READ_URI_PERMISSION)
                val resolver=context.contentResolver
                val cursor=resolver.query(uri,arrayOf(OpenableColumns.DISPLAY_NAME),null,null,null)
                val name=cursor?.use { c ->
                    if(c.moveToFirst()) c.getString(0) else null
                } ?: "Document"
                val mime=resolver.getType(uri).orEmpty()
                val valid=when(kind) {
                    "video" -> mime=="video/mp4" || name.endsWith(".mp4",true)
                    "audio", "podcast" -> mime in setOf("audio/mpeg","audio/mp3","audio/wav","audio/x-wav") || name.endsWith(".mp3",true) || name.endsWith(".wav",true)
                    else -> mime=="application/pdf" || name.endsWith(".pdf",true)
                }
                if(!valid) error("Invalid document type")
                scope.launch {
                    runCatching { onAdd(uri.toString(),name,kind) }
                        .onSuccess { added ->
                            Toast.makeText(
                                context,
                                if(added) "Fitxer importat correctament: $name"
                                else "Aquest fitxer ja existeix o la biblioteca és plena.",
                                Toast.LENGTH_LONG
                            ).show()
                        }
                        .onFailure {
                            Toast.makeText(
                                context,
                                "No s'ha pogut importar el fitxer: " +
                                    (it.localizedMessage ?: "Error desconegut"),
                                Toast.LENGTH_LONG
                            ).show()
                        }
                }
            }.isFailure
        }
    }
    Text(stringResource(R.string.materials_title),style=MaterialTheme.typography.titleLarge)
    Text(
        "Els PDF generats es guarden primer a la memòria privada de LECTAV. " +
        "Per veure'ls a CX File Explorer o guardar-los a la targeta SD, " +
        "prem «Desa una còpia a una carpeta…» i escull on vols conservar-los.",
        style=MaterialTheme.typography.bodySmall
    )
    Button(onClick = onGenerate, modifier = Modifier.fillMaxWidth()) {
        Text("Genera teoria, exercicis o solucionari")
    }
    Text(stringResource(R.string.materials_intro),style=MaterialTheme.typography.bodySmall)
    OutlinedButton(onClick={kind="lesson";picker.launch(arrayOf("application/pdf"))}) {
        Text(stringResource(R.string.material_import_lesson))
    }
    OutlinedButton(onClick={kind="exercise";picker.launch(arrayOf("application/pdf"))}) {
        Text(stringResource(R.string.material_import_exercise))
    }
    OutlinedButton(onClick={kind="video";picker.launch(arrayOf("video/mp4"))}) {
        Text(stringResource(R.string.material_import_video))
    }
    OutlinedButton(onClick={kind="audio";picker.launch(arrayOf("audio/*"))}) {
        Text("Importa àudio MP3/WAV")
    }
    OutlinedButton(onClick={kind="podcast";picker.launch(arrayOf("audio/mpeg"))}) {
        Text("Importa podcast MP3/WAV")
    }
    OutlinedButton(onClick={kind="transcript";picker.launch(arrayOf("application/pdf"))}) {
        Text("Importa transcripció PDF")
    }
    if(importError) Text(stringResource(R.string.material_error),color=MaterialTheme.colorScheme.error)
    if(files.isEmpty()) Text(stringResource(R.string.materials_empty))
    files.forEach { file ->
        Card(modifier=Modifier.fillMaxWidth()) {
            Column(Modifier.padding(12.dp),verticalArrangement=Arrangement.spacedBy(8.dp)) {
                Text(file.name,style=MaterialTheme.typography.titleMedium)
                Text(if(file.type in setOf("audio","podcast","transcript")) when(file.type) {
                    "audio" -> "Àudio"
                    "podcast" -> "Podcast"
                    else -> "Transcripció PDF"
                } else stringResource(when(file.type) {
                    "video"->R.string.material_kind_video
                    "exercise"->R.string.material_kind_exercise
                    else->R.string.material_kind_lesson
                }),style=MaterialTheme.typography.bodySmall)
                if(course.role=="student") {
                    Text(stringResource(when {
                        file.completed->R.string.material_completed
                        file.opened->R.string.material_opened
                        else->R.string.material_not_opened
                    }))
                }
                if (file.origin == "generated") {
                    Text("Material creat amb LECTAV · esborrany")
                }
                Text(
                    MaterialLocation.source(context, file),
                    style=MaterialTheme.typography.bodySmall
                )
                if (file.lastExportUri.isNotBlank()) {
                    Text(
                        "Darrera còpia exportada: " +
                            MaterialLocation.selectedLocation(file.lastExportUri),
                        style=MaterialTheme.typography.bodySmall
                    )
                }
                Row(horizontalArrangement=Arrangement.spacedBy(8.dp)) {
                    Button(onClick={onOpen(file.id)}) {Text(stringResource(R.string.library_open))}
                    OutlinedButton(onClick={
                        runCatching {
                            val intent=Intent(Intent.ACTION_SEND).apply {
                                type = materialMime(file.type,file.name)
                                putExtra(Intent.EXTRA_STREAM, Uri.parse(file.uri))
                                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                            }
                            context.startActivity(Intent.createChooser(intent,"Comparteix material"))
                        }
                    }) { Text("Comparteix") }
                    TextButton(onClick={removeId=file.id}) {
                        Text(stringResource(R.string.library_remove))
                    }
                }
                ExportDocumentButton(
                    sourceUri = file.uri,
                    displayName = MaterialFileNames.forMaterial(file, plan),
                    mime = materialMime(file.type,file.name),
                    onExported = { destination -> onExported(file.id, destination) }
                )
                if(course.role=="student" && file.type !in setOf("video","audio","podcast")) OutlinedButton(
                    onClick={onUpdate(file.id,!file.completed)}
                ) {
                    Text(stringResource(if(file.completed) R.string.material_mark_pending
                        else R.string.material_mark_complete))
                }
            }
        }
    }
    Text(stringResource(R.string.materials_storage_note),style=MaterialTheme.typography.bodySmall)
    if(removeId!=null) AlertDialog(
        onDismissRequest={removeId=null},
        title={Text(stringResource(R.string.material_remove_title))},
        text={Text(stringResource(R.string.material_remove_body))},
        confirmButton={TextButton(onClick={removeId?.let(onRemove);removeId=null}) {
            Text(stringResource(R.string.library_remove))
        }},
        dismissButton={TextButton(onClick={removeId=null}) {
            Text(stringResource(R.string.library_cancel))
        }}
    )
}

@Composable
internal fun MaterialViewer(
    file: LocalMaterial,
    plan: CoursePlan? = null,
    relatedMaterials: List<LocalMaterial> = emptyList(),
    onExported: (String) -> Unit = {},
    onHide: () -> Unit = {}
) {
    val context=LocalContext.current
    val isPdf=file.name.endsWith(".pdf",ignoreCase=true)
    val canPreviewExport=isPdf && file.lastExportUri.startsWith("content://") &&
        file.lastExportUri!=file.uri
    var showExport by remember(file.id,file.uri,file.lastExportUri){mutableStateOf(false)}
    val previewUri=if(showExport && canPreviewExport) file.lastExportUri else file.uri
    if(isPdf) {
        Row(
            modifier=Modifier.fillMaxWidth(),
            horizontalArrangement=Arrangement.SpaceBetween,
            verticalAlignment=Alignment.CenterVertically
        ) {
            Text(file.name,modifier=Modifier.weight(1f),
                style=MaterialTheme.typography.titleMedium)
            OutlinedButton(onClick=onHide) {
                Text(stringResource(R.string.viewer_hide))
            }
        }
    } else {
        Text(file.name,style=MaterialTheme.typography.titleMedium)
    }
    Text(MaterialLocation.source(context, file), style=MaterialTheme.typography.bodySmall)
    if (file.lastExportUri.isNotBlank()) {
        Text(
            AppLanguageSupport.status(context,"Darrera còpia exportada: ",
                "Last exported copy: ","Última copia exportada: ") +
                MaterialLocation.selectedLocation(file.lastExportUri),
            style=MaterialTheme.typography.bodySmall
        )
    }
    if(canPreviewExport) {
        OutlinedButton(onClick={showExport=!showExport}) {
            Text(if(showExport) AppLanguageSupport.status(context,
                "Torna a l’original","Back to original","Volver al original")
            else AppLanguageSupport.status(context,
                "Obre la còpia exportada","Open exported copy","Abrir la copia exportada"))
        }
        if(showExport) Text(AppLanguageSupport.status(context,
            "Vista de la còpia exportada","Exported copy preview","Vista de la copia exportada"))
    }
    if(!showExport) ExportDocumentButton(
        sourceUri=file.uri,
        displayName=MaterialFileNames.forMaterial(file,plan),
        mime=materialMime(file.type,file.name),
        onExported=onExported
    )
    if(file.type=="audio" || file.type=="podcast") {
        AudioMaterialPlayer(file)
    } else if(file.type=="video") {
        val theory=relatedMaterials.lastOrNull {
            it.sessionKey==file.sessionKey && it.courseKey==file.courseKey &&
                it.type=="lesson"
        }
        val transcript=relatedMaterials.lastOrNull {
            it.sessionKey==file.sessionKey && it.courseKey==file.courseKey &&
                it.type=="transcript"
        }
        AvatarLessonPlayback(file,theory,transcript)
    } else if(file.type=="not-used") {
        var failed by remember(file.id){mutableStateOf(false)}
        val video=remember(file.id){
            VideoView(context).apply {
                setMediaController(MediaController(context))
                setOnErrorListener { _,_,_ ->failed=true;true }
            }
        }
        DisposableEffect(video) {
            video.setVideoURI(Uri.parse(file.uri))
            video.start()
            onDispose { video.stopPlayback() }
        }
        AndroidView(factory={video},modifier=Modifier.fillMaxWidth().height(290.dp))
        if(failed) Text(stringResource(R.string.material_open_error))
    } else {
        var pageIndex by remember(file.id,previewUri){mutableIntStateOf(0)}
        var totalPages by remember(file.id,previewUri){mutableIntStateOf(0)}
        var image by remember(file.id,previewUri){mutableStateOf<Bitmap?>(null)}
        var error by remember(file.id,previewUri){mutableStateOf(false)}
        LaunchedEffect(previewUri,pageIndex){
            image=null;error=false
            val result=runCatching {
                withContext(Dispatchers.IO){
                    val fd=context.contentResolver.openFileDescriptor(Uri.parse(previewUri),"r")
                        ?:kotlin.error("No PDF")
                    fd.use { descriptor ->
                        PdfRenderer(descriptor).use { renderer ->
                            if(renderer.pageCount<=0) kotlin.error("Empty PDF")
                            val index=pageIndex.coerceIn(0,renderer.pageCount-1)
                            renderer.openPage(index).use { pdfPage ->
                                val w=900
                                val h=(900f*pdfPage.height/pdfPage.width.coerceAtLeast(1))
                                    .toInt().coerceIn(100,1600)
                                val bitmap=Bitmap.createBitmap(w,h,Bitmap.Config.ARGB_8888)
                                bitmap.eraseColor(android.graphics.Color.WHITE)
                                pdfPage.render(bitmap,null,null,PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)
                                bitmap to renderer.pageCount
                            }
                        }
                    }
                }
            }
            val pair=result.getOrNull()
            image=pair?.first
            totalPages=pair?.second ?:0
            error=result.isFailure
        }
        if(error) Text(stringResource(R.string.material_open_error),color=MaterialTheme.colorScheme.error)
        else if(image==null) CircularProgressIndicator()
        else {
            @Composable
            fun PageNavigation() {
                Row(
                    modifier=Modifier.fillMaxWidth(),
                    horizontalArrangement=Arrangement.SpaceBetween,
                    verticalAlignment=Alignment.CenterVertically
                ) {
                    OutlinedButton(enabled=pageIndex>0,onClick={pageIndex--}) {
                        Text(stringResource(R.string.material_prev))
                    }
                    Text(stringResource(R.string.material_page_count,
                        pageIndex+1,totalPages))
                    OutlinedButton(enabled=pageIndex<totalPages-1,
                        onClick={pageIndex++}) {
                        Text(stringResource(R.string.material_next))
                    }
                }
            }
            PageNavigation()
            Image(bitmap=image!!.asImageBitmap(),contentDescription=null,
                modifier=Modifier.fillMaxWidth())
            PageNavigation()
        }
    }
}


/** A live lesson view on tablets. Page and subtitle synchronization use a
 * proportional estimate until timestamps per PDF paragraph are available.
 * The original PDF is not altered and can still be navigated manually. */
@Composable
private fun AvatarLessonPlayback(
    avatar:LocalMaterial,
    theory:LocalMaterial?,
    transcript:LocalMaterial?
) {
    val context=LocalContext.current
    val landscape=LocalConfiguration.current.screenWidthDp>=700
    var playbackMs by remember(avatar.id) { mutableIntStateOf(0) }
    var durationMs by remember(avatar.id) { mutableIntStateOf(0) }
    var autoFollow by remember(avatar.id) { mutableStateOf(true) }
    var script by remember(avatar.id) { mutableStateOf("") }
    var totalPages by remember(theory?.id) { mutableIntStateOf(0) }
    var manualPage by remember(theory?.id) { mutableIntStateOf(0) }
    var image by remember(theory?.id) { mutableStateOf<Bitmap?>(null) }
    var failure by remember(avatar.id) { mutableStateOf(false) }

    LaunchedEffect(avatar.id,transcript?.id,theory?.id) {
        // The avatar narrates the theory PDF, not an AI-rewritten transcript.
        // Derive subtitles from the same authoritative lesson source.
        script=theory?.let { LocalPdfSource.readForMaterial(context,it) }
            ?: transcript?.let { LocalPdfSource.readForMaterial(context,it) }
            ?: ""
    }
    val lines=remember(script) {
        script.replace(Regex("""[#*_`]+"""),"")
            .split(Regex("""(?<=[.!?])\s+|\n+"""))
            .map { it.trim() }.filter { it.length>3 }.chunked(2)
            .map { it.joinToString(" ").take(300) }
    }
    val fraction=if(durationMs>0) playbackMs.toFloat()/durationMs else 0f
    val captionIndex=(fraction*lines.size).toInt().coerceIn(0,(lines.size-1).coerceAtLeast(0))
    val targetPage=if(totalPages>0)
        (fraction*totalPages).toInt().coerceIn(0,totalPages-1) else 0
    val actualPage=if(autoFollow) targetPage else manualPage

    LaunchedEffect(theory?.uri,actualPage) {
        val source=theory ?: return@LaunchedEffect
        val result=runCatching {
            withContext(Dispatchers.IO) {
                val fd=context.contentResolver.openFileDescriptor(Uri.parse(source.uri),"r")
                    ?: error("PDF unavailable")
                fd.use { descriptor ->
                    PdfRenderer(descriptor).use { renderer ->
                        val index=actualPage.coerceIn(0,(renderer.pageCount-1).coerceAtLeast(0))
                        renderer.openPage(index).use { page ->
                            val width=650
                            val height=(width.toFloat()*page.height/page.width.coerceAtLeast(1))
                                .toInt().coerceIn(100,1600)
                            val bitmap=Bitmap.createBitmap(width,height,Bitmap.Config.ARGB_8888)
                            bitmap.eraseColor(android.graphics.Color.WHITE)
                            page.render(bitmap,null,null,PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)
                            bitmap to renderer.pageCount
                        }
                    }
                }
            }
        }
        result.onSuccess { (bitmap,count) ->
            image=bitmap;totalPages=count
        }.onFailure { image=null }
    }

    val video=remember(avatar.id) {
        VideoView(context).apply {
            setMediaController(MediaController(context))
            setOnErrorListener { _,_,_ -> failure=true;true }
            setOnPreparedListener {
                durationMs=duration.coerceAtLeast(0)
                start()
            }
        }
    }
    DisposableEffect(video,avatar.uri) {
        video.setVideoURI(Uri.parse(avatar.uri))
        onDispose { video.stopPlayback() }
    }
    LaunchedEffect(video) {
        while(true) {
            playbackMs=video.currentPosition.coerceAtLeast(0)
            delay(550)
        }
    }

    @Composable fun MoviePane(modifier:Modifier=Modifier) {
        Column(modifier=modifier,verticalArrangement=Arrangement.spacedBy(8.dp)) {
            AndroidView(factory={video},modifier=Modifier.fillMaxWidth().height(270.dp))
            if(failure) Text(stringResource(R.string.material_open_error),
                color=MaterialTheme.colorScheme.error)
            Text(
                if(lines.isEmpty()) stringResource(R.string.avatar_subtitles_unavailable)
                else lines[captionIndex],
                modifier=Modifier.fillMaxWidth(),
                textAlign=TextAlign.Center,
                style=MaterialTheme.typography.bodyMedium
            )
            Text(stringResource(R.string.avatar_caption_estimated),
                style=MaterialTheme.typography.bodySmall)
            LinearProgressIndicator(
                progress={fraction.coerceIn(0f,1f)},modifier=Modifier.fillMaxWidth()
            )
        }
    }
    @Composable fun DocumentPane(modifier:Modifier=Modifier) {
        Column(modifier=modifier,verticalArrangement=Arrangement.spacedBy(8.dp)) {
            Text(stringResource(R.string.avatar_theory_document),
                style=MaterialTheme.typography.titleMedium)
            if(theory==null) Text(stringResource(R.string.avatar_theory_missing))
            else {
                Row(verticalAlignment=Alignment.CenterVertically) {
                    Checkbox(checked=autoFollow,onCheckedChange={
                        autoFollow=it
                        if(!it) manualPage=targetPage
                    })
                    Text(stringResource(R.string.avatar_follow_document))
                }
                if(image!=null) Image(
                    bitmap=image!!.asImageBitmap(),
                    contentDescription=stringResource(R.string.avatar_theory_document),
                    modifier=Modifier.fillMaxWidth()
                ) else CircularProgressIndicator()
                Row(horizontalArrangement=Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(enabled=actualPage>0,onClick={
                        autoFollow=false;manualPage=actualPage-1
                    }) { Text(stringResource(R.string.material_prev)) }
                    Text(stringResource(R.string.material_page_count,
                        actualPage+1,totalPages.coerceAtLeast(1)))
                    OutlinedButton(enabled=actualPage<totalPages-1,onClick={
                        autoFollow=false;manualPage=actualPage+1
                    }) { Text(stringResource(R.string.material_next)) }
                }
            }
        }
    }
    if(landscape) Row(horizontalArrangement=Arrangement.spacedBy(14.dp)) {
        MoviePane(Modifier.weight(1f))
        DocumentPane(Modifier.weight(1f))
    } else Column(verticalArrangement=Arrangement.spacedBy(12.dp)) {
        MoviePane()
        DocumentPane()
    }
}

/** Local MP3 playback; no online services or audio upload. */
@Composable
private fun AudioMaterialPlayer(file: LocalMaterial) {
    val context = LocalContext.current
    var playing by remember(file.id) { mutableStateOf(false) }
    var speed by remember(file.id) { mutableFloatStateOf(1f) }
    var error by remember(file.id) { mutableStateOf("") }
    val player = remember(file.id) { MediaPlayer() }
    DisposableEffect(player, file.uri) {
        runCatching {
            player.setDataSource(context, Uri.parse(file.uri))
            player.setOnCompletionListener { playing = false }
            player.prepare()
            player.playbackParams = player.playbackParams.setSpeed(speed)
        }.onFailure { error = it.localizedMessage ?: "No es pot obrir l'àudio" }
        onDispose {
            runCatching { player.stop() }
            player.release()
        }
    }
    if(error.isNotBlank()) {
        Text(error, color=MaterialTheme.colorScheme.error)
    } else {
        Row(horizontalArrangement=Arrangement.spacedBy(8.dp)) {
            Button(onClick={
                runCatching {
                    if (player.isPlaying) player.pause()
                    else player.start()
                    playing = player.isPlaying
                }.onFailure { error=it.localizedMessage ?: "Error reproduint l'àudio" }
            }) { Text(if(playing) "Pausa" else "Reprodueix") }
            OutlinedButton(onClick={
                runCatching {
                    player.seekTo(0)
                    player.pause()
                    playing=false
                }.onFailure { error=it.localizedMessage ?: "No s'ha pogut reiniciar" }
            }) { Text("Inici") }
        }
        Text("Velocitat de reproducció")
        Row(horizontalArrangement=Arrangement.spacedBy(4.dp)) {
            listOf(0.75f,1f,1.25f,1.5f,2f).forEach { rate ->
                TextButton(onClick={
                    runCatching {
                        player.playbackParams=player.playbackParams.setSpeed(rate)
                        speed=rate
                    }.onFailure { error=it.localizedMessage ?: "Velocitat no compatible" }
                }) { Text("${rate}×") }
            }
        }
    }
}
