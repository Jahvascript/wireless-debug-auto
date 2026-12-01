package com.example.wirelessdebugauto

import android.content.Context
import android.provider.Settings

object WirelessDebugHelper {
    // Internal Android setting name for the Wireless debugging toggle.
    // This is undocumented, so it's possible (not guaranteed) it differs
    // slightly on some phones/OS versions - we'll confirm it works by testing.
    private const val KEY = "adb_wifi_enabled"

    fun enable(context: Context): Boolean {
        return try {
            Settings.Global.putInt(context.contentResolver, KEY, 1)
            true
        } catch (e: SecurityException) {
            false
        }
    }

    fun isEnabled(context: Context): Boolean {
        return try {
            Settings.Global.getInt(context.contentResolver, KEY, 0) == 1
        } catch (e: Exception) {
            false
        }
    }
}
