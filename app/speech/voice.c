// SPDX-License-Identifier: GPL-3.0-or-later
#include <jni.h>
#include <stdlib.h>
#include <string.h>
#include <espeak-ng/speak_lib.h>

// eSpeak has global state. Kotlin serializes every synchronous invocation.
static int rate, failed;
static size_t used, capacity;
static unsigned char *pcm;
static int collect(short *audio, int n, espeak_EVENT *events) {
    if (!audio || n <= 0) return 0;
    size_t bytes = (size_t)n * sizeof(short);
    if (bytes > 16*1024*1024 - used) return failed = 1;
    if (used + bytes > capacity) {
        size_t next = 2 * (used + bytes);
        void *larger = realloc(pcm, next);
        if (!larger) return failed = 1;
        pcm = larger;
        capacity = next;
    }
    memcpy(pcm+used, audio, bytes);
    used += bytes;
    return 0;
}
JNIEXPORT jbyteArray JNICALL
Java_com_blasllavero_lectav_BuiltinSpeech_render(JNIEnv *env, jobject self,
    jstring root, jstring voice, jbyteArray utf8) {
    if (rate <= 0) {
        const char *path = (*env)->GetStringUTFChars(env,root,NULL);
        if (!path) return NULL;
        rate = espeak_Initialize(AUDIO_OUTPUT_SYNCHRONOUS, 60, path, espeakINITIALIZE_DONT_EXIT);
        (*env)->ReleaseStringUTFChars(env,root,path);
        if (rate <= 0) return NULL;
        espeak_SetSynthCallback(collect);
    }
    if (rate != 22050) return NULL;
    const char *name = (*env)->GetStringUTFChars(env,voice,NULL);
    if (!name) return NULL;
    int status = espeak_SetVoiceByName(name);
    (*env)->ReleaseStringUTFChars(env,voice,name);
    if (status != EE_OK) return NULL;
    jsize n = (*env)->GetArrayLength(env,utf8);
    jbyte *data = (*env)->GetByteArrayElements(env,utf8,NULL);
    if (!data) return NULL;
    failed = used = 0;
    status = espeak_Synth(data,n,0,POS_CHARACTER,0,espeakCHARS_UTF8|espeakENDPAUSE,NULL,NULL);
    (*env)->ReleaseByteArrayElements(env,utf8,data,JNI_ABORT);
    jbyteArray result = NULL;
    if (status == EE_OK && !failed && used) {
        result = (*env)->NewByteArray(env,used);
        if (result) (*env)->SetByteArrayRegion(env,result,0,used,(jbyte *)pcm);
    }
    free(pcm);
    pcm = NULL;
    capacity = 0;
    return result;
}
