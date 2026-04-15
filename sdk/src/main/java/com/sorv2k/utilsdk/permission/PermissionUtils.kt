package com.sorv2k.utilsdk.permission

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.content.ContextCompat

/**
 * Utility object for checking whether the app has been granted specific runtime permissions.
 *
 * This class only **checks** permission state — it does not request permissions.
 * Requesting permissions is the responsibility of the consuming app's Activity or Fragment
 * (use [androidx.activity.result.contract.ActivityResultContracts.RequestMultiplePermissions]).
 */
object PermissionUtils {

    /**
     * Returns `true` if the given [permission] has been granted to the app.
     *
     * @param context   Any [Context].
     * @param permission A permission string constant from [android.Manifest.permission].
     */
    fun hasPermission(context: Context, permission: String): Boolean {
        return ContextCompat.checkSelfPermission(context, permission) ==
                PackageManager.PERMISSION_GRANTED
    }

    /**
     * Returns `true` if the `CAMERA` permission has been granted.
     *
     * @param context Any [Context].
     */
    fun hasCameraPermission(context: Context): Boolean =
        hasPermission(context, Manifest.permission.CAMERA)

    /**
     * Returns `true` if either `ACCESS_FINE_LOCATION` or `ACCESS_COARSE_LOCATION`
     * has been granted. Fine location implies coarse, so either grant is sufficient
     * for most location use cases.
     *
     * @param context Any [Context].
     */
    fun hasLocationPermission(context: Context): Boolean =
        hasPermission(context, Manifest.permission.ACCESS_FINE_LOCATION) ||
                hasPermission(context, Manifest.permission.ACCESS_COARSE_LOCATION)

    /**
     * Returns `true` if storage read access has been granted.
     *
     * Handles the API 33 (Android 13) storage permission change:
     * - API 33+: checks [Manifest.permission.READ_MEDIA_IMAGES] (granular media permission)
     * - API 24–32: checks [Manifest.permission.READ_EXTERNAL_STORAGE]
     *
     * @param context Any [Context].
     */
    fun hasStoragePermission(context: Context): Boolean {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            hasPermission(context, Manifest.permission.READ_MEDIA_IMAGES)
        } else {
            hasPermission(context, Manifest.permission.READ_EXTERNAL_STORAGE)
        }
    }
}
