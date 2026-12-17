
package com.gamebooster.app

import java.io.File

object CpuMonitor {

    data class CpuInfo(
        val cores: Int,
        val frequencyMHz: Long
    )

    fun getCpuInfo(): CpuInfo {

        val cores = Runtime.getRuntime()
            .availableProcessors()

        var frequency = 0L

        try {
            val file = File(
                "/sys/devices/system/cpu/cpu0/cpufreq/scaling_cur_freq"
            )

            if (file.canRead()) {
                frequency = file.readText()
                    .trim()
                    .toLongOrNull()?.div(1000) ?: 0L
            }
        } catch (_: Exception) {
            frequency = 0L
        }

        return CpuInfo(
            cores = cores,
            frequencyMHz = frequency
        )
    }
}
