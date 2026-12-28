// SPDX-License-Identifier: GPL-3.0-or-later
package com.blasllavero.lectav

import androidx.annotation.StringRes

internal enum class SubjectKind(@StringRes val labelRes: Int) {
    COMMON(R.string.catalogue_kind_common),
    SCHOOL_SCHEDULE(R.string.catalogue_kind_variable),
    OPTIONAL(R.string.catalogue_kind_optional),
    MODALITY(R.string.catalogue_kind_modality)
}

internal data class SubjectOption(
    val id: String,
    val officialNameCa: String,
    val kind: SubjectKind,
    val sourceUrl: String
)

// Restricted starters are deliberately absent. Saved IDs still resolve through the library.
internal fun SubjectOption.displayName(context: android.content.Context) = officialNameCa
internal fun catalogueSubjectsFor(course: String): List<SubjectOption> = emptyList()
