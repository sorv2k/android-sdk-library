package com.sorv2k.utilsdk

/**
 * # UtilSDK — API Surface Reference
 *
 * A lightweight Android utility library providing common helper functions
 * as Kotlin `object` singletons. No initialization or setup required — just call any method directly.
 *
 * **Minimum SDK:** API 24 (Android 7.0 Nougat)
 *
 * ---
 *
 * ## Quick Start
 *
 * ```kotlin
 * // Network
 * val online = NetworkUtils.isNetworkAvailable(context)   // Boolean
 * val onWifi = NetworkUtils.isWifiConnected(context)      // Boolean
 * val metered = NetworkUtils.isMeteredConnection(context) // Boolean
 *
 * // Permissions
 * val hasCamera   = PermissionUtils.hasCameraPermission(context)
 * val hasLocation = PermissionUtils.hasLocationPermission(context)
 * val hasStorage  = PermissionUtils.hasStoragePermission(context)
 * val custom      = PermissionUtils.hasPermission(context, Manifest.permission.RECORD_AUDIO)
 *
 * // Date & Time  (timestamps are Unix millis — System.currentTimeMillis())
 * val formatted = DateTimeUtils.formatDate(timestamp, "dd MMM yyyy")  // "15 Apr 2026"
 * val relative  = DateTimeUtils.getRelativeTime(timestamp)            // "5m ago"
 * val today     = DateTimeUtils.isToday(timestamp)                    // Boolean
 * val sameDay   = DateTimeUtils.isSameDay(t1, t2)                    // Boolean
 *
 * // Strings
 * val emailOk  = StringUtils.isValidEmail("user@example.com")         // true
 * val phoneOk  = StringUtils.isValidPhone("+1 555 123 4567")          // true
 * val short    = StringUtils.truncate("Hello World", 8)               // "Hello..."
 * val title    = StringUtils.toTitleCase("hello world")               // "Hello World"
 * val masked   = StringUtils.maskEmail("hello@example.com")           // "he***@example.com"
 *
 * // Device
 * val model    = DeviceUtils.getDeviceModel()         // "Google Pixel 7"
 * val version  = DeviceUtils.getAndroidVersion()      // "Android 14 (API 34)"
 * val appVer   = DeviceUtils.getAppVersionName(ctx)   // "1.0.0"
 * val tablet   = DeviceUtils.isTablet(context)        // Boolean
 * val density  = DeviceUtils.getScreenDensity(context)// "xxhdpi (480 dpi)"
 *
 * // Storage
 * val free  = StorageUtils.getAvailableInternalStorage()  // Long (bytes)
 * val total = StorageUtils.getTotalInternalStorage()       // Long (bytes)
 * val label = StorageUtils.formatBytes(free)               // "12.3 GB"
 *
 * // UI
 * ToastUtils.showShort(context, "Hello!")
 * ToastUtils.showLong(context, "Hello!")
 * ToastUtils.showCustom(context, "Hello!", Toast.LENGTH_SHORT)
 * ```
 *
 * ---
 *
 * ## Module Imports
 *
 * ```kotlin
 * import com.sorv2k.utilsdk.network.NetworkUtils
 * import com.sorv2k.utilsdk.permission.PermissionUtils
 * import com.sorv2k.utilsdk.datetime.DateTimeUtils
 * import com.sorv2k.utilsdk.string.StringUtils
 * import com.sorv2k.utilsdk.device.DeviceUtils
 * import com.sorv2k.utilsdk.storage.StorageUtils
 * import com.sorv2k.utilsdk.ui.ToastUtils
 * ```
 *
 * ---
 *
 * ## Permissions
 *
 * The following permissions are automatically merged into your app's manifest
 * from the SDK's AAR (no manual declaration needed):
 * - `android.permission.ACCESS_NETWORK_STATE`
 * - `android.permission.ACCESS_WIFI_STATE`
 *
 * The following dangerous permissions must be declared and requested by your app:
 * - `android.permission.CAMERA` — for [com.sorv2k.utilsdk.permission.PermissionUtils.hasCameraPermission]
 * - `android.permission.ACCESS_FINE_LOCATION` / `ACCESS_COARSE_LOCATION` — for [com.sorv2k.utilsdk.permission.PermissionUtils.hasLocationPermission]
 * - `android.permission.READ_EXTERNAL_STORAGE` (API ≤ 32) or `READ_MEDIA_IMAGES` (API 33+) — for [com.sorv2k.utilsdk.permission.PermissionUtils.hasStoragePermission]
 */
// This file is intentionally left without executable code.
// It serves as a single-point API reference for the UtilSDK library.
