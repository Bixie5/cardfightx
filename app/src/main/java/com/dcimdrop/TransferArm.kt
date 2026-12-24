package com.dcimdrop

/**
 * Whether file transfer is allowed to run. It is ON from the moment the app opens, so the
 * transfer starts by itself as soon as the phones are connected, as in the first version.
 * (The star gesture in StarGesture.kt still calls arm(), which now changes nothing.)
 */
object TransferArm {
    @Volatile var armed: Boolean = true
        private set

    fun arm() {
        armed = true
    }
}
