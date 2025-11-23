package com.example.pitbixsolutions.utility

class Util {
    companion object{
        object ClickDebounce {
            private var lastClickTime = 0L
            private const val defaultDelay = 1000L // 1 second

            fun isAllowed(delayMillis: Long = defaultDelay): Boolean {
                val currentTime = System.currentTimeMillis()
                return if (currentTime - lastClickTime >= delayMillis) {
                    lastClickTime = currentTime
                    true
                } else {
                    false
                }
            }
        }
    }
}