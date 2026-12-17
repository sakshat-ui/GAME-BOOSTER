
package com.gamebooster.app

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities

object NetworkMonitor {

    data class NetworkInfo(
        val connected: Boolean,
        val connectionType: String,
        val internetAvailable: Boolean,
        val metered: Boolean
    )

    fun getNetworkInfo(context: Context): NetworkInfo {

        val manager = context.getSystemService(
            Context.CONNECTIVITY_SERVICE
        ) as ConnectivityManager

        val network = manager.activeNetwork

        if (network == null) {
            return NetworkInfo(
                false, "Disconnected", false, false
            )
        }

        val capabilities =
            manager.getNetworkCapabilities(network)

        if (capabilities == null) {
            return NetworkInfo(
                false, "Unknown", false, false
            )
        }

        val type = when {
            capabilities.hasTransport(
                NetworkCapabilities.TRANSPORT_WIFI
            ) -> "Wi-Fi"

            capabilities.hasTransport(
                NetworkCapabilities.TRANSPORT_CELLULAR
            ) -> "Mobile Data"

            capabilities.hasTransport(
                NetworkCapabilities.TRANSPORT_ETHERNET
            ) -> "Ethernet"

            else -> "Other"
        }

        return NetworkInfo(
            connected = true,
            connectionType = type,
            internetAvailable = capabilities.hasCapability(
                NetworkCapabilities.NET_CAPABILITY_VALIDATED
            ),
            metered = manager.isActiveNetworkMetered
        )
    }
}
