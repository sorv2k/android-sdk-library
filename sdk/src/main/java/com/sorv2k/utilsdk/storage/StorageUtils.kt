package com.sorv2k.utilsdk.storage

import android.os.Environment
import android.os.StatFs
import kotlin.math.ln
import kotlin.math.pow

/**
 * Utility object for querying internal storage capacity.
 *
 * Measures the `/data` partition (internal storage) using [StatFs].
 * No permissions are required — [StatFs] on [Environment.getDataDirectory] is
 * accessible to all apps without any `READ_EXTERNAL_STORAGE` grant.
 */
object StorageUtils {

    /**
     * Returns the number of bytes currently available (free) on internal storage.
     *
     * Use [formatBytes] to convert this to a human-readable string.
     */
    fun getAvailableInternalStorage(): Long {
        val stat = StatFs(Environment.getDataDirectory().path)
        return stat.availableBlocksLong * stat.blockSizeLong
    }

    /**
     * Returns the total capacity of internal storage in bytes.
     *
     * Use [formatBytes] to convert this to a human-readable string.
     */
    fun getTotalInternalStorage(): Long {
        val stat = StatFs(Environment.getDataDirectory().path)
        return stat.blockCountLong * stat.blockSizeLong
    }

    /**
     * Formats a byte count into a human-readable string using binary prefixes
     * (1 KB = 1024 bytes).
     *
     * Examples:
     * - `formatBytes(0)`          → `"0 B"`
     * - `formatBytes(1500)`       → `"1.5 KB"`
     * - `formatBytes(1_073_741_824)` → `"1.0 GB"`
     *
     * @param bytes Number of bytes (non-negative).
     */
    fun formatBytes(bytes: Long): String {
        if (bytes <= 0L) return "0 B"
        val units = arrayOf("B", "KB", "MB", "GB", "TB")
        val index = (ln(bytes.toDouble()) / ln(1024.0))
            .toInt()
            .coerceIn(0, units.lastIndex)
        val value = bytes / 1024.0.pow(index.toDouble())
        return "%.1f %s".format(value, units[index])
    }
}
