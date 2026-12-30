
package com.personal.routineassistant

import android.app.Activity
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.view.Gravity
import android.view.View
import android.widget.*
import android.graphics.Color
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : Activity(), TextToSpeech.OnInitListener {

    private var tts: TextToSpeech? = null
    private var ttsReady = false
    private var remindersEnabled = true
    private lateinit var status: TextView

    private val green = Color.rgb(20, 105, 60)

    private val routines = listOf(
        "৭:২৫ AM — ওষুধ",
        "৭:৩০ AM — ঘুমানোর সময়",
        "৮:৩০ AM — ঘুম থেকে ওঠা ও খাবার",
        "৮:৪৫ AM — আরবি ক্লাস",
        "৯:০০ AM — ওষুধ",
        "৯:৪৫ AM — ইংরেজি ক্লাস",
        "১০:১৫ AM — গণিত ক্লাস",
        "১০:৪৫ AM — বিরতি",
        "১১:১৫ AM — বাংলা ক্লাস",
        "১১:৪৫ AM — মাসআলা ক্লাস",
        "১২:১৫ PM — হাদিস ক্লাস",
        "১২:৪৫ PM — ছুটি",
        "১:২০ PM — যোহরের সুন্নত",
        "১:৩০ PM — যোহরের ফরজ",
        "৯:২০ PM — ওষুধ",
        "৯:৩০ PM — রাতের খাবার",
        "৯:৫০ PM — ওষুধ",
        "১০:০০ PM — ঘুম"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        tts = TextToSpeech(this, this)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 28, 24, 24)
            setBackgroundColor(Color.rgb(245, 250, 246))
        }

        val scroll = ScrollView(this)
        scroll.addView(root)

        val title = TextView(this).apply {
            text = "আমার রুটিন সহকারী"
            textSize = 25f
            setTextColor(green)
            gravity = Gravity.CENTER
            setPadding(0, 12, 0, 12)
        }
        root.addView(title)

        val today = TextView(this).apply {
            text = SimpleDateFormat(
                "EEEE, dd MMMM yyyy",
                Locale("bn", "BD")
            ).format(Date())
            textSize = 17f
            gravity = Gravity.CENTER
            setTextColor(Color.DKGRAY)
            setPadding(0, 8, 0, 20)
        }
        root.addView(today)

        val card = TextView(this).apply {
            text = "আজকের রুটিন\n\nআপনার দৈনন্দিন কাজগুলো এখানে দেখুন।"
            textSize = 19f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(20, 24, 20, 24)
            setBackgroundColor(green)
        }
        root.addView(card)

        status = TextView(this).apply {
            text = "রিমাইন্ডার চালু আছে"
            textSize = 17f
            gravity = Gravity.CENTER
            setTextColor(green)
            setPadding(0, 20, 0, 12)
        }
        root.addView(status)

        val toggle = Button(this).apply {
            text = "রিমাইন্ডার বন্ধ করুন"
            setOnClickListener {
                remindersEnabled = !remindersEnabled
                text = if (remindersEnabled) {
                    "রিমাইন্ডার বন্ধ করুন"
                } else {
                    "রিমাইন্ডার চালু করুন"
                }
                status.text = if (remindersEnabled) {
                    "রিমাইন্ডার চালু আছে"
                } else {
                    "রিমাইন্ডার বন্ধ আছে"
                }
            }
        }
        root.addView(toggle)

        val voice = Button(this).apply {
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
                    status.text = "বাংলা ভয়েস প্রস্তুত নয়"
                }
            }
        }
        root.addView(voice)

        val stop = Button(this).apply {
            text = "STOP — কথা বন্ধ করুন"
            setTextColor(Color.WHITE)
            setBackgroundColor(Color.RED)
            setOnClickListener {
                tts?.stop()
                status.text = "ভয়েস বন্ধ করা হয়েছে"
            }
        }
        root.addView(stop)

        val heading = TextView(this).apply {
            text = "\nআজকের কাজের তালিকা"
            textSize = 21f
            setTextColor(green)
            setPadding(0, 20, 0, 10)
        }
        root.addView(heading)

        routines.forEach { item ->
            val row = TextView(this).apply {
                text = "• $item"
                textSize = 16f
                setTextColor(Color.DKGRAY)
                setPadding(12, 12, 12, 12)
                setBackgroundColor(Color.WHITE)
            }
            root.addView(row)
        }

        val settings = Button(this).apply {
            text = "সেটিংস"
            setOnClickListener {
                status.text = "সেটিংস পরবর্তী ধাপে যোগ করা হবে"
            }
        }
        root.addView(settings)

        setContentView(scroll)
    }

    override fun onInit(result: Int) {
        if (result == TextToSpeech.SUCCESS) {
            val language = tts?.setLanguage(Locale("bn", "BD"))
            ttsReady = language != TextToSpeech.LANG_MISSING_DATA &&
                    language != TextToSpeech.LANG_NOT_SUPPORTED
        }
    }

    override fun onDestroy() {
        tts?.stop()
        tts?.shutdown()
        super.onDestroy()
    }
}
