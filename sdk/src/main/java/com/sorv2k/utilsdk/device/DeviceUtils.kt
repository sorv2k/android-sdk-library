package com.sorv2k.utilsdk.device

import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import android.util.DisplayMetrics

/**
 * Utility object for querying device hardware and software information.
 *
 * Methods that require a [Context] accept any context; the application context is not
 * strictly needed here since only static resources and package info are accessed.
 */
object DeviceUtils {

    /**
     * Returns the device's manufacturer and model name as a single string.
     *
     * Example: `"Google Pixel 7"`
     */
    fun getDeviceModel(): String =
        "${Build.MANUFACTURER} ${Build.MODEL}".trim()

    /**
     * Returns the Android OS version name and API level.
     *
     * Example: `"Android 14 (API 34)"`
     */
    fun getAndroidVersion(): String =
        "Android ${Build.VERSION.RELEASE} (API ${Build.VERSION.SDK_INT})"

    /**
     * Returns the app's version name as declared in the module's `build.gradle.kts`
     * (the `versionName` field). Returns `"unknown"` if the package is not found.
     *
     * Example: `"1.0.0"`
     *
     * @param context Any [Context].
     */
    fun getAppVersionName(context: Context): String {
        return try {
            context.packageManager
                .getPackageInfo(context.packageName, 0)
                .versionName ?: "unknown"
        } catch (e: PackageManager.NameNotFoundException) {
            "unknown"
        }
    }

    /**
     * Returns `true` if the device is a tablet, determined by whether the smallest
     * screen dimension is at least 600dp (the standard Android `sw600dp` qualifier).
     *
     * @param context Any [Context].
     */
    fun isTablet(context: Context): Boolean {
        val metrics = context.resources.displayMetrics
        val smallestDp = minOf(
            metrics.widthPixels / metrics.density,
            metrics.heightPixels / metrics.density
        )
        return smallestDp >= 600f
    }

    /**
     * Returns the screen density bucket and DPI value as a human-readable string.
     *
     * Example: `"xxhdpi (480 dpi)"`
     *
     * @param context Any [Context].
     */
    fun getScreenDensity(context: Context): String {
        return when (context.resources.displayMetrics.densityDpi) {
            DisplayMetrics.DENSITY_LOW     -> "ldpi (${DisplayMetrics.DENSITY_LOW} dpi)"
            DisplayMetrics.DENSITY_MEDIUM  -> "mdpi (${DisplayMetrics.DENSITY_MEDIUM} dpi)"
            DisplayMetrics.DENSITY_HIGH    -> "hdpi (${DisplayMetrics.DENSITY_HIGH} dpi)"
            DisplayMetrics.DENSITY_XHIGH   -> "xhdpi (${DisplayMetrics.DENSITY_XHIGH} dpi)"
            DisplayMetrics.DENSITY_XXHIGH  -> "xxhdpi (${DisplayMetrics.DENSITY_XXHIGH} dpi)"
            DisplayMetrics.DENSITY_XXXHIGH -> "xxxhdpi (${DisplayMetrics.DENSITY_XXXHIGH} dpi)"
            else -> "${context.resources.displayMetrics.densityDpi} dpi"
        }
    }
}
