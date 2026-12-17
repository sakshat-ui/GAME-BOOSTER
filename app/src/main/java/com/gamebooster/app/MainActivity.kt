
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

    private lateinit var ramText: TextView
    private lateinit var cpuText: TextView
    private lateinit var networkText: TextView
    private lateinit var tempText: TextView
    private lateinit var displayText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = bg
        window.navigationBarColor = bg

        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(20.dp(), 24.dp(), 20.dp(), 24.dp())
            setBackgroundColor(bg)
        }

        val scroll = ScrollView(this)
        content.addView(label("GAME BOOSTER", 28f, Color.WHITE, true))
        content.addView(label("DEVICE PERFORMANCE CENTER", 12f, green, true))
        content.addView(space(24))

        content.addView(label("Your Device", 22f, Color.WHITE, true))
        content.addView(label(
            "Hardware and network monitoring",
            13f, Color.LTGRAY
        ))
        content.addView(space(18))

        ramText = addCard(content, "MEMORY (RAM)")
        cpuText = addCard(content, "PROCESSOR (CPU)")
        displayText = addCard(content, "DISPLAY")
        networkText = addCard(content, "NETWORK")
        tempText = addCard(content, "BATTERY TEMPERATURE")

        content.addView(space(20))

        val refresh = Button(this).apply {
            text = "REFRESH DEVICE STATUS"
            setTextColor(Color.BLACK)
            setBackgroundColor(green)
            setOnClickListener { updateDashboard() }
        }

        content.addView(refresh)
        content.addView(space(18))
        content.addView(label(
            "Lightweight • Native Android",
            12f, Color.GRAY
        ))

        scroll.addView(content)
        setContentView(scroll)

        updateDashboard()
    }

    private fun addCard(
        parent: LinearLayout,
        heading: String
    ): TextView {

        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(16.dp(), 16.dp(), 16.dp(), 16.dp())
            setBackgroundColor(card)
        }

        box.addView(label(heading, 15f, green, true))

        val value = label(
            "Reading...",
            14f, Color.WHITE
        )

        box.addView(space(8))
        box.addView(value)
        parent.addView(box)
        parent.addView(space(12))

        return value
    }

    private fun updateDashboard() {

        val ram = DeviceMonitor.getRamInfo(this)
        ramText.text = "Total: ${ram.totalRam} MB\n" +
            "Used: ${ram.usedRam} MB\n" +
            "Available: ${ram.availableRam} MB"

        val cpu = CpuMonitor.getCpuInfo()
        cpuText.text = "CPU cores: ${cpu.cores}\n" +
            "Frequency: ${
                if (cpu.frequencyMHz > 0)
                    "${cpu.frequencyMHz} MHz"
                else "Unavailable"
            }"

        val hz = windowManager.defaultDisplay.refreshRate
        displayText.text = "Display refresh rate: %.0f Hz".format(hz)

        val network = NetworkMonitor.getNetworkInfo(this)
        networkText.text =
            "Connection: ${network.connectionType}\n" +
            "Internet: ${
                if (network.internetAvailable) "Available"
                else "Not validated"
            }\n" +
            "Metered: ${network.metered}"

        val temp = TemperatureMonitor.getTemperature(this)
        tempText.text = if (temp.isAvailable) {
            "Battery temperature: ${temp.batteryTemperature} °C"
        } else {
            "Temperature unavailable"
        }
    }

    private fun label(
        value: String,
        size: Float,
        color: Int,
        bold: Boolean = false
    ): TextView {
        return TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            if (bold) setTypeface(null, Typeface.BOLD)
        }
    }

    private fun space(height: Int): View {
        return View(this).apply {
            layoutParams = LinearLayout.LayoutParams(
                1, height.dp()
            )
        }
    }

    private fun Int.dp(): Int =
        (this * resources.displayMetrics.density).toInt()
}
