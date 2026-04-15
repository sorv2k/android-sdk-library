package com.sorv2k.utilsdk.network

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities

/**
 * Utility object for querying the device's network connectivity state.
 *
 * Requires `ACCESS_NETWORK_STATE` and `ACCESS_WIFI_STATE` permissions, which are
 * automatically merged into the consuming app's manifest from the SDK's AAR.
 *
 * All methods use the modern [NetworkCapabilities] API (available since API 21)
 * and avoid the deprecated [android.net.NetworkInfo] class.
 */
object NetworkUtils {

    /**
     * Returns `true` if the device has an active internet connection that has been
     * validated (i.e., not just connected to a network, but actually has internet access —
     * avoids false positives from captive portals).
     *
     * @param context Any [Context]; the application context is used internally.
     */
    fun isNetworkAvailable(context: Context): Boolean {
        val cm = context.applicationContext
            .getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        val network = cm.activeNetwork ?: return false
        val caps = cm.getNetworkCapabilities(network) ?: return false
        return caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET) &&
                caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED)
    }

    /**
     * Returns `true` if the device is currently connected via Wi-Fi.
     *
     * @param context Any [Context]; the application context is used internally.
     */
    fun isWifiConnected(context: Context): Boolean {
        val cm = context.applicationContext
            .getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        val network = cm.activeNetwork ?: return false
        val caps = cm.getNetworkCapabilities(network) ?: return false
        return caps.hasTransport(NetworkCapabilities.TRANSPORT_WIFI)
    }

    /**
     * Returns `true` if the active network connection is metered (e.g., mobile data).
     * Useful for deferring large downloads or syncs when the user is on a limited data plan.
     *
     * @param context Any [Context]; the application context is used internally.
     */
    fun isMeteredConnection(context: Context): Boolean {
        val cm = context.applicationContext
            .getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        return cm.isActiveNetworkMetered
    }
}
