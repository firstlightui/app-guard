package dev.firstlightui.plugins.app_guard

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class ShieldedScreensTest {
    private class Screen(val name: String)

    @Test
    fun releaseReturnsTheScreensOpenedOverTheReleasingOne() {
        val main = Screen("main")
        val pdf = Screen("pdf")
        val screens = ShieldedScreens<Screen>()

        // The return landed on the PDF viewer; the lock screen released from the main activity.
        screens.add(pdf)
        screens.add(main)

        assertEquals(listOf(pdf), screens.release(main))
    }

    @Test
    fun releaseFromAnUnshieldedScreenStillReachesTheShieldedOne() {
        val main = Screen("main")
        val scanner = Screen("scanner")
        val screens = ShieldedScreens<Screen>()

        screens.add(scanner)

        assertEquals(listOf(scanner), screens.release(main))
    }

    @Test
    fun aReleaseForgetsEveryScreen() {
        val main = Screen("main")
        val pdf = Screen("pdf")
        val screens = ShieldedScreens<Screen>()

        screens.add(pdf)
        screens.release(main)

        assertTrue(screens.release(main).isEmpty())
    }

    @Test
    fun aScreenShieldedTwiceIsReturnedOnce() {
        val main = Screen("main")
        val pdf = Screen("pdf")
        val screens = ShieldedScreens<Screen>()

        screens.add(pdf)
        screens.add(pdf)

        assertEquals(listOf(pdf), screens.release(main))
    }
}
