package com.example.wirelessdebugauto

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log

class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_BOOT_COMPLETED) {
            val ok = WirelessDebugHelper.enable(context)
            Log.d("WirelessDebugAuto", "auto-enable on boot: $ok")
        }
    }
}
