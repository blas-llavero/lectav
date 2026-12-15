"""Run python3 tests/queue_retry.py with kotlinc and java on PATH.
Extract production retry and outer queue fragments. Fake the clock, generator,
authorization, prerequisite lookup and storage. No Android or network required.
"""
from pathlib import Path
import tempfile, subprocess, re
src = (Path(__file__).resolve().parents[1] / "app/src/main/java/com/blasllavero/lectav/AutomaticCourseScreen.kt").read_text().splitlines()
fixture = r'''import java.util.concurrent.CancellationException

@@24:66@@
object Active { fun ensureActive() {} }
fun currentCoroutineContext()=Active
object AutomaticRunControl{
 var internetAvailable=true;var paused=false;var stoppedByUser=false;var currentTaskProgress=0f;var serviceConnectionWarning="";var completedInRun=0
 fun report(s:String){};fun fail(e:Exception){}
}
object AppLanguageSupport{fun status(c:Int,a:String,b:String,d:String)=b}
object AutoGenerationConfig{fun requireChatGPTAuthorized(c:Int,a:String){};fun recordProgress(c:Int,p:String){}}
data class Task(val kind:String)
var scenario=""
var waits=mutableListOf<Long>()
suspend fun delay(ms:Long){ waits.add(ms)
 if(scenario=="stop") AutomaticRunControl.stoppedByUser=true
 if(scenario=="pause") {
 AutomaticRunControl.internetAvailable=waits.size>=2
 AutomaticRunControl.paused=waits.size<3
 }
 if(waits.size==7)throw CancellationException("watchdog") }
suspend fun main(){
for(mode in listOf("ok","socket","dns","mixed","dnsRecovered","pause","stop")){
 scenario=mode; waits.clear()
 val queued=listOf(Task("lesson"),Task("exercise"),Task("solutions"),Task("lesson2"))
 val context=0;val accountEmail="";var completed=0;var otherFailures=0;var progress=""
 val calls=mutableListOf<String>();val saved=mutableListOf<String>()
 try{
@@618:641@@

val stepPrefix=task.kind
@@896:913@@
check(!AutomaticRunControl.paused && AutomaticRunControl.internetAvailable && !AutomaticRunControl.stoppedByUser)
calls.add(stepPrefix)
val result=if(stepPrefix=="exercise")when {
mode in listOf("stop","pause") && waits.isEmpty()->throw UnknownHostException()
mode=="dns" || ((mode=="mixed"||mode=="dnsRecovered")&&waits.size<3)->throw UnknownHostException()
mode=="socket" || mode=="mixed"->throw SocketException("Socket closed")
else->"x".repeat(90)
} else "x".repeat(90)
@@919:975@@
saved.add(stepPrefix)
@@1045:1075@@
} catch(e:CancellationException){check(mode=="dns"||mode=="stop")}
println("$mode calls=$calls saved=$saved waits=$waits pending=$otherFailures")
when(mode){
"ok","dnsRecovered"->check(completed==4)
"dns"->check(saved==listOf("lesson")&&waits.last()==60000L)
"socket"->check(completed==3&&otherFailures==1&&waits.size==3)
"stop"->check(saved==listOf("lesson")&&calls.size==2)
"pause"->check(completed==4&&waits==listOf(10000L,1000L,1000L))
"mixed"->check(completed==3&&otherFailures==1&&waits==listOf(10000L,10000L,10000L,2000L,5000L,10000L))
}
}
}'''
kt = re.sub(r"@@(\d+):(\d+)@@", lambda m: "\n".join(src[int(m[1]):int(m[2])]), fixture)
with tempfile.TemporaryDirectory() as d:
    code = Path(d) / 'Queue.kt'
    code.write_text(kt)
    subprocess.run(['kotlinc', str(code), '-include-runtime', '-d', d+'/queue.jar'], check=True)
    subprocess.run(['java', '-jar', d+'/queue.jar'], check=True)
