
package com.gamebooster.app

import android.app.ActivityManager
import android.content.Context

object DeviceMonitor {

    data class RamInfo(
        val totalRam: Long,
        val availableRam: Long,
        val usedRam: Long
    )

    fun getRamInfo(context: Context): RamInfo {

        val manager = context.getSystemService(
            Context.ACTIVITY_SERVICE
        ) as ActivityManager

        val memory = ActivityManager.MemoryInfo()
        manager.getMemoryInfo(memory)

        val total = memory.totalMem / (1024 * 1024)
        val available = memory.availMem / (1024 * 1024)
        val used = total - available

        return RamInfo(
            totalRam = total,
            availableRam = available,
            usedRam = used
        )
    }
}
