// SPDX-License-Identifier: GPL-3.0-or-later
package com.blasllavero.lectav

import android.content.Context
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

// Keep internal symbols stable for existing screens. No OAuth, account or remote service.
internal data class ChatGPTAuthState(
    val connected: Boolean = false,
    val email: String = "",
    val inferenceAllowed: Boolean = false,
    val busy: Boolean = false,
    val message: String = ""
)

internal data class ChatGPTModel(val slug: String, val name: String)

internal object ChatGPTAuth {
    private val current=MutableStateFlow(ChatGPTAuthState())
    val state=current.asStateFlow()
    private lateinit var context: Context
    fun initialize(ctx:Context) {
        if(::context.isInitialized) return
        context=ctx.applicationContext
        val local=context.getSharedPreferences("lectav_local_ai",Context.MODE_PRIVATE)
        val address=local.getString("server","").orEmpty()
        if(address.isNotEmpty()) current.value=ChatGPTAuthState(true,address,true)
    }
    fun connect(address:String) {
        val url=OnDemandGenerator.localEndpoint(address)
        val base="http://${url.host}:${url.port}"
        context.getSharedPreferences("lectav_local_ai",Context.MODE_PRIVATE)
            .edit().putString("server",base).apply()
        current.value=ChatGPTAuthState(true,base,true)
    }
    fun signOut() {
        if(current.value.connected) AutoGenerationConfig.setChatGPTAuthorized(context,current.value.email,false)
        context.getSharedPreferences("lectav_local_ai",Context.MODE_PRIVATE).edit().remove("server").apply()
        current.value=ChatGPTAuthState()
    }
    fun requireConsent(address:String) {
        check(address==current.value.email)
        AutoGenerationConfig.requireChatGPTAuthorized(context,address)
    }
    fun address():String=state.value.email.also { check(it.isNotBlank()) { "Configura Ollama" } }
}
