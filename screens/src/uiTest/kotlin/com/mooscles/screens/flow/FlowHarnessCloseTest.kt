package com.mooscles.screens.flow

import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import kotlin.test.Test
import kotlin.test.assertTrue
import kotlinx.coroutines.runBlocking

/**
 * [FlowHarness.close] right after the view model starts a rest, at staggered moments. Closing on
 * the main thread hung here within a few dozen tries: DataStore had the rest's edit queued on the
 * main thread while the close blocked it, waiting for the store.
 */
class FlowHarnessCloseTest {
    @Test
    fun closeRightAfterTheViewModelStartsARestNeverHangs() {
        repeat(TRIES) { i ->
            val harness = FlowHarness()
            runBlocking {
                harness.repository.initialize()
                harness.repository.startEmpty("Push day")
            }
            lateinit var vm: FlowViewModel
            runOnMainSync { vm = harness.createViewModel() }
            Thread.sleep(SETTLE_MS)
            runOnMainSync { vm.startTimer("Bench press", 90) }
            Thread.sleep((i % STAGGER_MS).toLong())
            val closed = CountDownLatch(1)
            Thread { harness.close(); closed.countDown() }.start()
            assertTrue(closed.await(WAIT_SECONDS, TimeUnit.SECONDS), "close() hung on try $i")
        }
    }

    private companion object {
        const val TRIES = 60
        const val SETTLE_MS = 50L
        const val STAGGER_MS = 30
        const val WAIT_SECONDS = 40L
    }
}
