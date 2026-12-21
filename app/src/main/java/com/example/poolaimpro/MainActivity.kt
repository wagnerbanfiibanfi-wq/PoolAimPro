package com.example.poolaimpro

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(36, 48, 36, 36)

        val title = TextView(this)
        title.text = "POOL AIM PRO 🎱"
        title.textSize = 25f
        layout.addView(title)

        val button = Button(this)
        button.text = "ATIVAR BOLINHA FLUTUANTE"

        button.setOnClickListener {
            if (!Settings.canDrawOverlays(this)) {
                val intent = Intent(
                    Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                    Uri.parse("package:$packageName")
                )
                startActivity(intent)
            } else {
                startService(Intent(this, OverlayService::class.java))
                Toast.makeText(this, "Mira ativada!", Toast.LENGTH_SHORT).show()
            }
        }

        layout.addView(button)
        setContentView(layout)
    }
}