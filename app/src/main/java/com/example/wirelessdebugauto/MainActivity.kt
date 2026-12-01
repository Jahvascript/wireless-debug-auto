package com.example.wirelessdebugauto

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val pad = (24 * resources.displayMetrics.density).toInt()
        status = TextView(this).apply { textSize = 16f }

        val enableNow = Button(this).apply {
            text = "Turn on Wireless debugging now"
            setOnClickListener {
                val ok = WirelessDebugHelper.enable(this@MainActivity)
                refreshStatus(ok)
            }
        }

        val openDevSettings = Button(this).apply {
            text = "Open Developer options"
            setOnClickListener {
                startActivity(Intent("android.settings.APPLICATION_DEVELOPMENT_SETTINGS"))
            }
        }

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(pad, pad * 3, pad, pad)
            addView(status)
            addView(enableNow)
            addView(openDevSettings)
        }
        setContentView(layout)
    }

    override fun onResume() {
        super.onResume()
        refreshStatus(null)
    }

    private fun refreshStatus(lastActionOk: Boolean?) {
        val enabled = WirelessDebugHelper.isEnabled(this)
        status.text = buildString {
            append(if (enabled) "Wireless debugging: ON\n" else "Wireless debugging: OFF\n")
            if (lastActionOk == false) {
                append("Couldn't change it - the one-time adb permission grant (see setup) is probably still needed.")
            }
        }
    }
}
