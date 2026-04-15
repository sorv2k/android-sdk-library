package com.sorv2k.utilsdk.sample

/**
 * Sealed class representing a single row in the demo RecyclerView.
 *
 * - [Header] — a full-width category label (e.g. "NETWORK UTILS")
 * - [Result] — a two-line row showing a function name and its return value
 */
sealed class DemoItem {

    /** A section header row displaying the utility category name. */
    data class Header(val title: String) : DemoItem()

    /**
     * A result row showing one utility function call and its output.
     *
     * @param label    The function signature or short description (displayed in monospace).
     * @param value    The return value or result string.
     * @param isError  When `true`, the value is displayed in red to indicate an error state.
     */
    data class Result(
        val label: String,
        val value: String,
        val isError: Boolean = false
    ) : DemoItem()
}
