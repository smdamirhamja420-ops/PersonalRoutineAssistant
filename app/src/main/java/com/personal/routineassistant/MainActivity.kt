
package com.personal.routineassistant

import android.app.Activity
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.graphics.Color
import java.util.Locale

class MainActivity : Activity(), TextToSpeech.OnInitListener {

    private var tts: TextToSpeech? = null
    private var ttsReady = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        tts = TextToSpeech(this, this)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(28, 48, 28, 28)
            setBackgroundColor(Color.rgb(245, 250, 246))
        }

        val title = TextView(this).apply {
            text = "আমার রুটিন সহকারী"
            textSize = 26f
            setTextColor(Color.rgb(20, 105, 60))
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "আপনার দৈনন্দিন কাজের স্মরণ করিয়ে দেওয়ার অ্যাপ"
            textSize = 16f
            setTextColor(Color.DKGRAY)
            gravity = Gravity.CENTER
            setPadding(0, 18, 0, 30)
        }

        val status = TextView(this).apply {
            text = "প্রাথমিক সংস্করণ প্রস্তুত"
            textSize = 18f
            setTextColor(Color.rgb(35, 90, 55))
            gravity = Gravity.CENTER
            setPadding(0, 10, 0, 24)
        }

        val testButton = Button(this).apply {
            text = "বাংলা ভয়েস পরীক্ষা"
            setOnClickListener {
                if (ttsReady) {
                    tts?.speak(
                        "আসসালামু আলাইকুম। আপনার রুটিন সহকারী প্রস্তুত।",
                        TextToSpeech.QUEUE_FLUSH,
                        null,
                        "voice_test"
                    )
                } else {
                    status.text = "বাংলা ভয়েস এখনো প্রস্তুত নয়।"
                }
            }
        }

        val note = TextView(this).apply {
            text = "পরবর্তী ধাপে অ্যালার্ম, নামাজের সময়, GPS এবং রুটিন যোগ করা হবে।"
            textSize = 14f
            setTextColor(Color.GRAY)
            gravity = Gravity.CENTER
            setPadding(0, 30, 0, 0)
        }

        root.addView(title)
        root.addView(subtitle)
        root.addView(status)
        root.addView(testButton)
        root.addView(note)

        setContentView(root)
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            val result = tts?.setLanguage(Locale("bn", "BD"))
            ttsReady = result != TextToSpeech.LANG_MISSING_DATA &&
                    result != TextToSpeech.LANG_NOT_SUPPORTED
        }
    }

    override fun onDestroy() {
        tts?.stop()
        tts?.shutdown()
        super.onDestroy()
    }
}

