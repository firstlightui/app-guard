package dev.firstlightui.plugins.app_guard

import java.lang.ref.WeakReference

/**
 * The activities a return shield was put on. Pure Kotlin so it can be unit tested on the JVM.
 *
 * A return lands on whichever of the app's activities is on top, such as a PDF viewer or scanner
 * a plugin opened over the app, while the lock screen opens in the activity that runs the app's
 * screens. A release must therefore reach every shielded activity, not only the one it came from.
 * Held weakly so a destroyed activity is never kept alive.
 */
class ShieldedScreens<T : Any> {
    private val screens = mutableListOf<WeakReference<T>>()

    fun add(screen: T) {
        if (screens.none { it.get() === screen }) {
            screens.add(WeakReference(screen))
        }
    }

    /**
     * Forgets every shielded screen and returns those other than [releasing]. They were opened
     * over the screen that released the shield and still show what was there before the lock.
     */
    fun release(releasing: T): List<T> {
        val others = screens.mapNotNull { it.get() }.filter { it !== releasing }
        screens.clear()

        return others
    }
}
