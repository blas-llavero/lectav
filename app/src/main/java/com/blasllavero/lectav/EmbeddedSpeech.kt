package com.blasllavero.lectav

import android.content.Context
import androidx.core.content.FileProvider
import com.CodeBySonu.VoxSherpa.VoiceEngine
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withContext
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import org.apache.commons.compress.archivers.tar.TarArchiveInputStream
import org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream
import java.io.File
import java.io.RandomAccessFile
import java.net.HttpURLConnection
import java.net.URL
import java.util.UUID
import kotlin.coroutines.coroutineContext

/** GPL speech in LECTAV's own process. Models are downloaded on demand,
 * never bundled, re-uploaded or sent to a service. */
internal object EmbeddedSpeech {
    private const val HOST="https://github.com/k2-fsa/sherpa-onnx/releases/download/tts-models/"
    // The automatic runner and Settings can request the same package at the
    // same time. Serialize the installation and re-check the verified files.
    private val installMutex=Mutex()
    data class Voice(val id:String,val label:String,val file:String)
    private val neural=listOf(
        Voice("ca-ona","Català · Ona (INT8)","vits-piper-ca_ES-upc_ona-x_low-int8.tar.bz2"),
        Voice("ca-pau","Català · Pau (INT8)","vits-piper-ca_ES-upc_pau-x_low-int8.tar.bz2"),
        Voice("es-miro","Castellà · Miro (INT8)","vits-piper-es_ES-miro-high-int8.tar.bz2"),
        Voice("es-sharvard","Castellà · Sharvard (INT8)","vits-piper-es_ES-sharvard-medium-int8.tar.bz2"),
        Voice("en-amy","English · Amy","vits-piper-en_US-amy-low.tar.bz2"),
        Voice("en-lessac","English · Lessac","vits-piper-en_US-lessac-medium.tar.bz2")
    )
    val catalog = neural + BuiltinSpeech.languages.flatMap { code ->
        BuiltinSpeech.pair(code).map { id ->
            Voice(id, (AppLanguageSupport.contentNames[code] ?: code) + " · eSpeak NG " + id.last(), "")
        }
    }

    private class LocalEngine(val context:Context, val id:String) {
        private var neuralEngine:VoiceEngine? = null
        val sampleRate:Int
        init {
            if(BuiltinSpeech.supports(id)) {
                BuiltinSpeech.prepare(context)
                sampleRate=22050
            } else {
                val files=model(voiceDir(context,id))?:error("Veu no instal·lada.")
                val engine=VoiceEngine()
                try {
                    val status=engine.loadModel(context,files.first.absolutePath,files.second.absolutePath)
                    require(status=="Success") { "Error motor de veu: "+status }
                    sampleRate=engine.sampleRate
                    neuralEngine=engine
                } catch(e:Throwable) { engine.destroy();throw e }
            }
        }
        fun generate(part:String):ByteArray? =
            if(BuiltinSpeech.supports(id)) BuiltinSpeech.pcm(context,id,part)
            else neuralEngine?.generateAudioPCM(part,1.0f,1.0f)
        fun destroy() { neuralEngine?.destroy() }
    }

    private fun voiceDir(ctx:Context,id:String)=File(ctx.filesDir,"embedded-tts/voice-"+id)
    private fun espeak(ctx:Context)=File(ctx.filesDir,"espeak-ng-data")
    fun languageVoices(ctx:Context):List<Voice> {
        val language=AppLanguageSupport.contentLanguageCode(ctx)
        return catalog.filter { it.id.substringBefore('-')==language }
    }
    fun installedForLanguage(ctx:Context):List<Voice> {
        val ids=languageVoices(ctx).map { it.id }.toSet()
        val available=installed(ctx).filter { it.id in ids }
        val neuralCount=available.count { !BuiltinSpeech.supports(it.id) }
        return if(neuralCount==1) available.sortedByDescending { BuiltinSpeech.supports(it.id) } else available
    }
    fun preferredVoiceId(ctx:Context):String {
        val localeVoices=installedForLanguage(ctx)
        val selected=ctx.getSharedPreferences("lectav_generator",Context.MODE_PRIVATE)
            .getString("preferredSpeechVoice",null)
        return if(localeVoices.any { it.id==selected }) selected!!
            else localeVoices.firstOrNull { !BuiltinSpeech.supports(it.id) }?.id
                ?: localeVoices.firstOrNull()?.id.orEmpty()
    }
    fun setPreferredVoiceId(ctx:Context,id:String) {
        require(catalog.any{it.id==id})
        check(ctx.getSharedPreferences("lectav_generator",Context.MODE_PRIVATE)
            .edit().putString("preferredSpeechVoice",id).commit())
    }
    private fun model(dir:File):Pair<File,File>? {
        if(!dir.isDirectory)return null
        val fs=dir.walkTopDown().maxDepth(5).filter{it.isFile}.toList()
        val onnx=fs.firstOrNull{it.name.endsWith(".onnx") && it.length()>1024}?:return null
        val tok=fs.firstOrNull{it.name=="tokens.txt" && it.length()>0}?:return null
        return onnx to tok
    }
    fun installed(ctx:Context)=catalog.filter{
        BuiltinSpeech.supports(it.id) || (model(voiceDir(ctx,it.id))!=null && espeak(ctx).resolve("phontab").isFile)
    }

    private suspend fun download(url:String,dest:File)=withContext(Dispatchers.IO){
        val conn=(URL(url).openConnection() as HttpURLConnection).apply{
            connectTimeout=20000;readTimeout=30000;instanceFollowRedirects=true
        }
        try {
            check(conn.responseCode==200){"Descàrrega fallida HTTP "+conn.responseCode}
            var nTotal=0L
            conn.inputStream.use{input->dest.outputStream().use{out->
                val bytes=ByteArray(65536)
                while(true){
                    coroutineContext.ensureActive()
                    val n=input.read(bytes)
                    if(n<0)break
                    nTotal+=n
                    require(nTotal<=120L*1024*1024){"Descàrrega excessiva."}
                    out.write(bytes,0,n)
                }
            }}
            require(nTotal>1000)
        } finally {conn.disconnect()}
    }

    private suspend fun expand(archive:File,dest:File)=withContext(Dispatchers.IO){
        check(dest.isDirectory || dest.mkdirs())
        val root=dest.canonicalFile.toPath()
        var total=0L
        BZip2CompressorInputStream(archive.inputStream().buffered()).use{bz->
            TarArchiveInputStream(bz).use{tar->
                while(true){
                    coroutineContext.ensureActive()
                    val e=tar.nextTarEntry?:break
                    require(!e.isLink && !e.isSymbolicLink)
                    require(!e.name.startsWith("/") && !e.name.contains('\\') &&
                        e.name.split('/').none{it==".."})
                    val f=File(dest,e.name).canonicalFile
                    require(f.toPath().startsWith(root))
                    if(e.isDirectory){check(f.isDirectory || f.mkdirs());continue}
                    if(!e.isFile)continue
                    total+=e.size
                    require(e.size>=0 && total<=250L*1024*1024)
                    f.parentFile?.mkdirs()
                    f.outputStream().use{out->
                        val bytes=ByteArray(65536)
                        var remain=e.size
                        while(remain>0){
                            coroutineContext.ensureActive()
                            val n=tar.read(bytes,0,minOf(remain,bytes.size.toLong()).toInt())
                            require(n>0)
                            out.write(bytes,0,n)
                            remain-=n
                        }
                    }
                }
            }
        }
    }

    suspend fun install(ctx:Context,id:String)=withContext(Dispatchers.IO){
        installMutex.withLock {
        val voice=catalog.firstOrNull{it.id==id}?:error("Veu desconeguda")
        if(installed(ctx).any { it.id==id }) return@withLock
        val temp=File(ctx.cacheDir,"voice-"+UUID.randomUUID())
        check(temp.mkdirs())
        try{
            if(!espeak(ctx).resolve("phontab").isFile){
                val compressed=File(temp,"espeak.tar.bz2")
                download(HOST+"espeak-ng-data.tar.bz2",compressed)
                val expanded=File(temp,"espeak")
                expand(compressed,expanded)
                val correct=expanded.walkTopDown().maxDepth(6).firstOrNull{
                    it.isDirectory && File(it,"phontab").isFile
                }?:error("Dades de pronunciació incompletes.")
                val staged=File(ctx.filesDir,"espeak-ng-data.tmp")
                staged.deleteRecursively()
                check(correct.copyRecursively(staged,overwrite=true))
                espeak(ctx).deleteRecursively()
                check(staged.renameTo(espeak(ctx)))
            }
            val compressed=File(temp,"model.tar.bz2")
            download(HOST+voice.file,compressed)
            val expanded=File(temp,"model")
            expand(compressed,expanded)
            require(model(expanded)!=null){"Model sense ONNX/tokens."}
            val target=voiceDir(ctx,id)
            val staged=File(target.parentFile,"voice-"+id+".tmp")
            staged.deleteRecursively()
            check(expanded.copyRecursively(staged,overwrite=true))
            target.deleteRecursively()
            check(staged.renameTo(target))
        }finally{temp.deleteRecursively()}
        }
    }

    private fun chunks(original:String, language:String, minLength:Int=10):List<String>{
        val txt=MathSpeechNormalizer.normalize(original,language)
        require(txt.length in minLength..50000){"Guió: de 10 a 50.000 caràcters."}
        val chunks=mutableListOf<String>()
        var current=""
        for(word in txt.split(" ")){
            if(current.isNotBlank() && current.length+word.length+1>280){
                chunks.add(current);current=""
            }
            current=if(current.isBlank())word else current+" "+word
        }
        if(current.isNotBlank())chunks.add(current)
        require(chunks.size<=250)
        return chunks
    }

    suspend fun synthesize(ctx:Context,script:String,id:String):String=
        withContext(Dispatchers.IO){
            require(languageVoices(ctx).any { it.id==id }) {
                "Voice does not match the selected course content language."
            }
            val output=File(ctx.filesDir,"generated").apply{
                check(isDirectory || mkdirs())
            }.resolve("tts_"+UUID.randomUUID()+".wav")
            val engine=LocalEngine(ctx,id)
            try{
                val sampleRate=engine.sampleRate
                require(sampleRate in 8000..48000) { "Freqüència de veu no vàlida." }
                RandomAccessFile(output,"rw").use{wav->
                    wav.setLength(0);wav.write(ByteArray(44))
                    var count=0L
                    for(part in chunks(script,AppLanguageSupport.contentLanguageCode(ctx))){
                        coroutineContext.ensureActive()
                        val pcm=engine.generate(part)
                            ?:error("No s'ha generat un fragment de veu.")
                        require(pcm.isNotEmpty() && pcm.size%2==0)
                        count+=pcm.size
                        require(count<=350L*1024*1024)
                        wav.write(pcm)
                    }
                    require(count>0)
                    wav.seek(0)
                    fun label(v:String){wav.write(v.toByteArray(Charsets.US_ASCII))}
                    fun n(v:Int){wav.writeInt(Integer.reverseBytes(v))}
                    fun sh(v:Int){wav.writeShort(java.lang.Short.reverseBytes(v.toShort()).toInt())}
                    label("RIFF");n((36+count).toInt());label("WAVE")
                    label("fmt ");n(16);sh(1);sh(1)
                    n(sampleRate);n(sampleRate*2);sh(2);sh(16)
                    label("data");n(count.toInt())
                }
                FileProvider.getUriForFile(ctx,ctx.packageName+".files",output).toString()
            }catch(e:Exception){output.delete();throw e}
            finally{engine.destroy()}
        }
    /** Two installed local voices. Render turns in sequence, retaining at most one
     * engine in memory. Refuse incompatible sample rates rather than corrupt WAV. */
    suspend fun synthesizeDialogue(ctx:Context,script:String,voiceA:String,voiceB:String):String =
        withContext(Dispatchers.IO) {
            require(script.length in 10..8000 && voiceA!=voiceB)
            require(languageVoices(ctx).map { it.id }.containsAll(listOf(voiceA,voiceB))) {
                "Podcast voices must match the selected course content language."
            }
            require(installed(ctx).map { it.id }.containsAll(listOf(voiceA,voiceB))) {
                "Descarrega dues veus diferents a LECTAV."
            }
            val lines=script.lines().map { it.trim() }.filter { it.isNotBlank() }
            require(lines.size in 2..100 && lines.all { Regex("""^[AB]:\s*\S.*""").matches(it) } &&
                lines.any { it.startsWith("A:") } && lines.any { it.startsWith("B:") }) {
                "Cada intervenció ha de començar amb A: o B: i hi ha d'haver dues veus."
            }
            val output=File(ctx.filesDir,"generated").apply {
                check(isDirectory || mkdirs())
            }.resolve("podcast_"+UUID.randomUUID()+".wav")
            var engine:LocalEngine?=null
            var currentVoice=""
            var sampleRate=0
            try {
                RandomAccessFile(output,"rw").use { wav ->
                    wav.setLength(0);wav.write(ByteArray(44))
                    var count=0L
                    for(line in lines) {
                        coroutineContext.ensureActive()
                        val id=if(line.startsWith("A:")) voiceA else voiceB
                        if(id!=currentVoice) {
                            val previous=engine
                            engine=null
                            previous?.destroy()
                            val next=LocalEngine(ctx,id)
                            engine=next
                            val rate=next.sampleRate
                            require(rate in 8000..48000)
                            if(sampleRate==0) sampleRate=rate
                            require(rate==sampleRate) { "Les dues veus han de tenir la mateixa freqüència de mostreig." }
                            currentVoice=id
                        }
                        val current=checkNotNull(engine)
                        for(part in chunks(line.substring(2).trim(),AppLanguageSupport.contentLanguageCode(ctx),1)) {
                            coroutineContext.ensureActive()
                            val pcm=current.generate(part)
                                ?:error("No s'ha generat un fragment de veu.")
                            require(pcm.isNotEmpty() && pcm.size%2==0)
                            count+=pcm.size
                            require(count<=350L*1024*1024)
                            wav.write(pcm)
                        }
                    }
                    require(count>0 && sampleRate>0)
                    wav.seek(0)
                    fun label(v:String){wav.write(v.toByteArray(Charsets.US_ASCII))}
                    fun n(v:Int){wav.writeInt(Integer.reverseBytes(v))}
                    fun sh(v:Int){wav.writeShort(java.lang.Short.reverseBytes(v.toShort()).toInt())}
                    label("RIFF");n((36+count).toInt());label("WAVE")
                    label("fmt ");n(16);sh(1);sh(1)
                    n(sampleRate);n(sampleRate*2);sh(2);sh(16)
                    label("data");n(count.toInt())
                }
                FileProvider.getUriForFile(ctx,ctx.packageName+".files",output).toString()
            } catch(ex:Exception) { output.delete();throw ex }
            finally { engine?.destroy() }
        }

}
