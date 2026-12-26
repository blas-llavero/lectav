/*
 * LECTAV — persistent unit/session checkboxes shared by manual and automatic modes.
 * Copyright (C) 2026 Blas Llavero
 * SPDX-License-Identifier: GPL-3.0-or-later
 */
package com.blasllavero.lectav

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.setValue
import java.security.MessageDigest

/** Pure queue selection rule, shared by manual and automatic generation. */
internal object GenerationSelectionPolicy {
    fun chosenSessions(unit:TopicPlan, selected:(Int)->Boolean):List<Int> =
        (1..unit.sessions).filter(selected)
    fun pendingTypes(unit:TopicPlan, types:List<String>,
        selected:(Int)->Boolean, exists:(Int,String)->Boolean
    ):List<Pair<Int,String>> = chosenSessions(unit,selected).flatMap { session ->
        types.filter { kind -> !exists(session,kind) }.map { kind -> session to kind }
    }
}

internal object GenerationSelectionStore {
    private const val PREFS="lectav_generation_selection"
    /** Revision is Compose-observable, so an imported/new index updates the queue UI. */
    var revision by mutableIntStateOf(0)
        private set

    fun resetUserSelections(context:Context) {
        check(context.applicationContext.getSharedPreferences(
            PREFS,Context.MODE_PRIVATE).edit().clear().commit())
        revision++
    }

    private fun prefs(context:Context)=context.applicationContext.getSharedPreferences(
        PREFS,Context.MODE_PRIVATE)

    private fun key(course:String,unit:String,session:Int):String {
        require(course.length in 1..220 && unit.length in 1..200 && session in 1..60)
        val hash=MessageDigest.getInstance("SHA-256")
            .digest(("$course|$unit|$session").toByteArray(Charsets.UTF_8))
            .take(16).joinToString("") { "%02x".format(it) }
        return "session_$hash"
    }
    fun isSelected(context:Context,course:String,unit:String,session:Int):Boolean {
        // Old courses remain fully selected until the user deselects something.
        return prefs(context).getBoolean(key(course,unit,session),true)
    }
    fun setSession(context:Context,course:String,unit:String,session:Int,
        selected:Boolean) {
        check(prefs(context).edit().putBoolean(
            key(course,unit,session),selected).commit())
        revision++
    }
    fun setUnit(context:Context,course:String,unit:TopicPlan,selected:Boolean) {
        val edit=prefs(context).edit()
        for(n in 1..unit.sessions) edit.putBoolean(key(course,unit.id,n),selected)
        check(edit.commit())
        revision++
    }
    fun setAll(context:Context,course:String,plan:CoursePlan,selected:Boolean) {
        val edit=prefs(context).edit()
        for(unit in plan.topics)for(n in 1..unit.sessions)
            edit.putBoolean(key(course,unit.id,n),selected)
        check(edit.commit())
        revision++
    }
    fun selectedCount(context:Context,course:String,unit:TopicPlan):Int =
        (1..unit.sessions).count { isSelected(context,course,unit.id,it) }

    fun selectedCount(context:Context,course:String,plan:CoursePlan):Int =
        plan.topics.sumOf { selectedCount(context,course,it) }

    fun reviewSelectionAfterIndex(context:Context):Boolean =
        prefs(context).getBoolean("review_selection_after_index",false)

    fun setReviewSelectionAfterIndex(context:Context,enabled:Boolean) {
        check(prefs(context).edit()
            .putBoolean("review_selection_after_index",enabled).commit())
        revision++
    }
    private fun pendingKey(course:String,term:Int):String {
        require(term in 1..12)
        return "review_"+key(course,"term-review",term)
    }
    fun reviewPending(context:Context,course:String,term:Int):Boolean =
        prefs(context).getBoolean(pendingKey(course,term),false)
    fun setReviewPending(context:Context,course:String,term:Int,pending:Boolean) {
        check(prefs(context).edit().putBoolean(pendingKey(course,term),pending).commit())
        revision++
    }
}