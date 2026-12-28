package com.blasllavero.lectav

import android.content.Context
import androidx.core.content.FileProvider

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withContext

import java.io.File
import java.io.RandomAccessFile

import java.util.UUID
import kotlin.coroutines.coroutineContext

/** Only bundled, offline voices are available in this build. */
internal object EmbeddedSpeech {
    data class Voice(val id:String,val label:String,val file:String)
    val catalog = BuiltinSpeech.languages.flatMap { code ->
        BuiltinSpeech.pair(code).map { id ->
            Voice(id, (AppLanguageSupport.contentNames[code] ?: code) + " · eSpeak NG " + id.last(), "")
        }
    }

    private class LocalEngine(val context:Context, val id:String) {
        val sampleRate=22050
        fun generate(part:String):ByteArray = BuiltinSpeech.pcm(context,id,part)
        fun destroy() = Unit
    }

    fun languageVoices(ctx:Context):List<Voice> {
        val language=AppLanguageSupport.contentLanguageCode(ctx)
        return catalog.filter { it.id.substringBefore('-')==language }
    }
    fun installedForLanguage(ctx:Context) = languageVoices(ctx)
    fun installed(ctx:Context) = catalog
    suspend fun install(ctx:Context,id:String) = withContext(Dispatchers.IO) {
        require(catalog.any { it.id==id })
        BuiltinSpeech.prepare(ctx)
        Unit
    }
    fun preferredVoiceId(ctx:Context):String {
        val localeVoices=installedForLanguage(ctx)
        val selected=ctx.getSharedPreferences("lectav_generator",Context.MODE_PRIVATE)
            .getString("preferredSpeechVoice",null)
        return if(localeVoices.any { it.id==selected }) selected!!
            else localeVoices.firstOrNull()?.id.orEmpty()
    }
    fun setPreferredVoiceId(ctx:Context,id:String) {
        require(catalog.any{it.id==id})
        check(ctx.getSharedPreferences("lectav_generator",Context.MODE_PRIVATE)
            .edit().putString("preferredSpeechVoice",id).commit())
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
