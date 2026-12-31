package com.mooscles.screens

import android.os.Looper
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Modifier
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.unit.dp
import kotlin.test.Test
import kotlin.test.assertEquals

@OptIn(ExperimentalTestApi::class)
class ScreensTestScaffoldTest {
    /** A test that ends mid-animation, its clock stopped: the animation still ends on the main thread, not in the teardown. */
    @Test
    fun aStoppedClockLeavesNoAnimationToTheTeardown() {
        var endedOn: Looper? = null
        runComposeUiTest {
            var side by mutableIntStateOf(40)
            mainClock.autoAdvance = false
            setContent {
                LaunchedEffect(Unit) {
                    try {
                        repeat(30) { withFrameNanos { }; side++ }
                    } finally {
                        endedOn = Looper.myLooper()
                    }
                }
                Box(Modifier.size(side.dp))
            }
            repeat(3) { mainClock.advanceTimeByFrame() }
        }
        assertEquals(Looper.getMainLooper(), endedOn)
    }
}
