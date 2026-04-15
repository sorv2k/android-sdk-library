package com.sorv2k.utilsdk.ui

import android.content.Context
import android.widget.Toast

/**
 * Utility object for displaying [Toast] messages.
 *
 * All methods use `context.applicationContext` internally to avoid holding a reference
 * to an Activity context, preventing potential memory leaks if the toast outlives the Activity.
 */
object ToastUtils {

    /**
     * Shows a short-duration toast message ([Toast.LENGTH_SHORT] ≈ 2 seconds).
     *
     * @param context Any [Context].
     * @param message The text to display.
     */
    fun showShort(context: Context, message: String) {
        Toast.makeText(context.applicationContext, message, Toast.LENGTH_SHORT).show()
    }

    /**
     * Shows a long-duration toast message ([Toast.LENGTH_LONG] ≈ 3.5 seconds).
     *
     * @param context Any [Context].
     * @param message The text to display.
     */
    fun showLong(context: Context, message: String) {
        Toast.makeText(context.applicationContext, message, Toast.LENGTH_LONG).show()
    }

    /**
     * Shows a toast message with a caller-specified duration.
     *
     * Pass [Toast.LENGTH_SHORT] or [Toast.LENGTH_LONG] as the [duration] parameter.
     *
     * @param context  Any [Context].
     * @param message  The text to display.
     * @param duration [Toast.LENGTH_SHORT] or [Toast.LENGTH_LONG].
     */
    fun showCustom(context: Context, message: String, duration: Int) {
        Toast.makeText(context.applicationContext, message, duration).show()
    }
}
