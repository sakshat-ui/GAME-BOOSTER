
package com.gamebooster.app

import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.BatteryManager
import android.os.BatteryManager.EXTRA_TEMPERATURE

object TemperatureMonitor {

    data class TemperatureInfo(
        val batteryTemperature: Float,
        val isAvailable: Boolean
    )

    fun getTemperature(context: Context): TemperatureInfo {

        val intent = context.registerReceiver(
            null,
            IntentFilter(Intent.ACTION_BATTERY_CHANGED)
        )

        if (intent == null) {
            return TemperatureInfo(0f, false)
        }

        val value = intent.getIntExtra(
            EXTRA_TEMPERATURE, -1
        )

        if (value < 0) {
            return TemperatureInfo(0f, false)
        }

        return TemperatureInfo(
            batteryTemperature = value / 10f,
            isAvailable = true
        )
    }
}
