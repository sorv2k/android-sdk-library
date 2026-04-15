package com.sorv2k.utilsdk.sample

import android.Manifest
import android.os.Build
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity

/**
 * Wraps the modern [ActivityResultContracts.RequestMultiplePermissions] API to request
 * all dangerous permissions demonstrated by the sample app in a single dialog flow.
 *
 * **Important:** This must be instantiated as a property of the Activity (not inside
 * `onCreate`) so that [androidx.activity.result.ActivityResultLauncher] is registered
 * before the Activity's `onStart` lifecycle event.
 *
 * @param activity  The host [AppCompatActivity].
 * @param onResult  Callback invoked with a map of `permission → granted` after the user
 *                  responds to the permission dialog(s).
 */
class PermissionHandler(
    activity: AppCompatActivity,
    private val onResult: (Map<String, Boolean>) -> Unit
) {

    private val permissionsToRequest: Array<String> = buildList {
        add(Manifest.permission.CAMERA)
        add(Manifest.permission.ACCESS_FINE_LOCATION)
        add(Manifest.permission.ACCESS_COARSE_LOCATION)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            add(Manifest.permission.READ_MEDIA_IMAGES)
        } else {
            add(Manifest.permission.READ_EXTERNAL_STORAGE)
        }
    }.toTypedArray()

    private val launcher: ActivityResultLauncher<Array<String>> =
        activity.registerForActivityResult(
            ActivityResultContracts.RequestMultiplePermissions()
        ) { results ->
            onResult(results)
        }

    /** Launches the system permission request dialog for all required permissions. */
    fun requestAll() {
        launcher.launch(permissionsToRequest)
    }
}
