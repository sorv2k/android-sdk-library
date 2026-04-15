# UtilSDK

[![](https://jitpack.io/v/YOUR_GITHUB_USERNAME/android-sdk-library.svg)](https://jitpack.io/#YOUR_GITHUB_USERNAME/android-sdk-library)
![API](https://img.shields.io/badge/API-24%2B-brightgreen.svg)

A small Android utility library in Kotlin. No setup, just import and call.

## Setup

Add JitPack to your `settings.gradle.kts`:

```kotlin
repositories {
    maven { url = uri("https://jitpack.io") }
}
```

Add the dependency:

```kotlin
implementation("com.github.YOUR_GITHUB_USERNAME:android-sdk-library:TAG")
```

## What's included

| Utility | What it does |
|---|---|
| `NetworkUtils` | Check connectivity, Wi-Fi, metered connection |
| `PermissionUtils` | Check camera, location, storage grants |
| `DateTimeUtils` | Format timestamps, relative time, day comparisons |
| `StringUtils` | Email/phone validation, truncate, title case, mask email |
| `DeviceUtils` | Model, OS version, app version, tablet check, density |
| `StorageUtils` | Available/total internal storage, format bytes |
| `ToastUtils` | Short, long, and custom duration toasts |

## Usage

```kotlin
// Network
NetworkUtils.isNetworkAvailable(context)   // Boolean
NetworkUtils.isWifiConnected(context)
NetworkUtils.isMeteredConnection(context)

// Permissions
PermissionUtils.hasCameraPermission(context)
PermissionUtils.hasLocationPermission(context)
PermissionUtils.hasStoragePermission(context)   // handles API 33+ automatically

// Date/Time  — timestamps are millis (System.currentTimeMillis())
DateTimeUtils.formatDate(timestamp, "dd MMM yyyy")  // "15 Apr 2026"
DateTimeUtils.getRelativeTime(timestamp)            // "5m ago", "2d ago"
DateTimeUtils.isToday(timestamp)
DateTimeUtils.isSameDay(t1, t2)

// Strings
StringUtils.isValidEmail("user@example.com")        // true
StringUtils.isValidPhone("+1 555 123 4567")
StringUtils.truncate("Long text here", 10)          // "Long text..."
StringUtils.toTitleCase("hello world")              // "Hello World"
StringUtils.maskEmail("hello@example.com")          // "he***@example.com"

// Device
DeviceUtils.getDeviceModel()           // "Google Pixel 7"
DeviceUtils.getAndroidVersion()        // "Android 14 (API 34)"
DeviceUtils.getAppVersionName(context)
DeviceUtils.isTablet(context)
DeviceUtils.getScreenDensity(context)  // "xxhdpi (480 dpi)"

// Storage
StorageUtils.getAvailableInternalStorage()   // bytes
StorageUtils.getTotalInternalStorage()
StorageUtils.formatBytes(bytes)              // "12.3 GB"

// Toast
ToastUtils.showShort(context, "Done!")
ToastUtils.showLong(context, "Something happened")
ToastUtils.showCustom(context, "Hey", Toast.LENGTH_SHORT)
```

> `ACCESS_NETWORK_STATE` and `ACCESS_WIFI_STATE` are merged from the SDK manifest automatically.

## License

Apache 2.0 — see [LICENSE](LICENSE)
