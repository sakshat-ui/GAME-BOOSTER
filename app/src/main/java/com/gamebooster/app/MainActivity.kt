
package com.gamebooster.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.view.View
import android.widget.*

class MainActivity : Activity() {

    private val bg = Color.rgb(12, 14, 18)
    private val card = Color.rgb(25, 29, 36)
    private val green = Color.rgb(75, 220, 155)
    private lateinit var info: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = bg
        window.navigationBarColor = bg

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(bg)
            setPadding(20.dp(), 24.dp(), 20.dp(), 20.dp())
        }

        val scroll = ScrollView(this)
        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }

        content.addView(text(
            "GAME BOOSTER",
            28f, Color.WHITE, true
        ))

        content.addView(text(
            "SMART GAMING PERFORMANCE",
            12f, green, true
        ))

        content.addView(space(28))

        content.addView(text(
            "Welcome Gamer",
            22f, Color.WHITE, true
        ))

        content.addView(text(
            "Your device performance dashboard",
            14f, Color.LTGRAY
        ))

        content.addView(space(20))

        content.addView(cardView(
            "⚡  PERFORMANCE",
            "Monitor your device performance"
        ))

        content.addView(space(12))

        content.addView(cardView(
            "🎮  GAME LAUNCHER",
            "Free Fire • BGMI • All Games"
        ))

        content.addView(space(12))

        content.addView(cardView(
            "📱  DISPLAY",
            "Checking supported refresh rate..."
        ).also {
            info = it.getChildAt(2) as TextView
        })

        content.addView(space(12))

        content.addView(cardView(
            "🌐  NETWORK",
            "Network monitoring coming soon"
        ))

        content.addView(space(12))

        content.addView(cardView(
            "🌡️  TEMPERATURE",
            "Device temperature monitoring"
        ))

        content.addView(space(24))

        val checkButton = Button(this).apply {
            text = "CHECK DEVICE"
            setTextColor(Color.BLACK)
            setBackgroundColor(green)
            textSize = 15f
            setOnClickListener {
                checkDisplay()
            }
        }

        content.addView(checkButton)

        content.addView(space(18))

        content.addView(text(
            "Lightweight • Native Android • Smooth UI",
            12f, Color.GRAY
        ))

        scroll.addView(content)
        root.addView(scroll)
        setContentView(root)

        checkDisplay()
    }

    private fun cardView(
        heading: String,
        description: String
    ): LinearLayout {

        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(18.dp(), 18.dp(), 18.dp(), 18.dp())
            setBackgroundColor(card)
        }

        box.addView(text(
            heading, 17f, green, true
        ))

        box.addView(space(8))

        box.addView(text(
            description, 13f, Color.LTGRAY
        ))

        return box
    }

    private fun text(
        value: String,
        size: Float,
        color: Int,
        bold: Boolean = false
    ): TextView {
        return TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            if (bold) {
                setTypeface(null, Typeface.BOLD)
            }
        }
    }

    private fun space(height: Int): View {
        return View(this).apply {
            layoutParams = LinearLayout.LayoutParams(
                1, height.dp()
            )
        }
    }

    private fun checkDisplay() {
        val hz = windowManager.defaultDisplay.refreshRate
        info.text = "Current display refresh rate: %.0f Hz".format(hz)
    }

    private fun Int.dp(): Int =
        (this * resources.displayMetrics.density).toInt()
}
