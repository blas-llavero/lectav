/*
 * LECTAV — regression tests for full-length narration video.
 * Copyright (C) 2026 Blas Llavero
 * SPDX-License-Identifier: GPL-3.0-or-later
 */
package com.blasllavero.lectav

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AvatarVideoDurationTest {
    @Test fun permitsNormalTeachingNarrations() {
        assertTrue(AvatarVideoRenderer.supportsDuration(100_000L))
        assertTrue(AvatarVideoRenderer.supportsDuration(600_000_000L))
        assertTrue(AvatarVideoRenderer.supportsDuration(900_000_000L))
    }

    @Test fun doesNotRejectNarrationJustOverFifteenMinutes() {
        assertTrue(AvatarVideoRenderer.supportsDuration(900_000_001L))
        assertTrue(AvatarVideoRenderer.supportsDuration(1_800_000_000L))
        assertTrue(AvatarVideoRenderer.supportsDuration(3_600_000_000L))
    }

    @Test fun rejectsZeroOrUnreasonablyLongNarration() {
        assertFalse(AvatarVideoRenderer.supportsDuration(0L))
        assertFalse(AvatarVideoRenderer.supportsDuration(99_999L))
        assertFalse(AvatarVideoRenderer.supportsDuration(3_600_000_001L))
    }
}
