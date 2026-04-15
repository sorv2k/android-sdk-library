package com.sorv2k.utilsdk.string

/**
 * Utility object for common string validation and transformation operations.
 *
 * All methods are pure functions with no side effects and no Android framework dependencies,
 * making them easily unit-testable on the JVM.
 */
object StringUtils {

    // RFC 5321-compliant email regex — handles most real-world addresses without false positives.
    private val EMAIL_REGEX = Regex(
        "^[a-zA-Z0-9.!#\$%&'*+/=?^_`{|}~-]+" +
                "@[a-zA-Z0-9](?:[a-zA-Z0-9-]{0,61}[a-zA-Z0-9])?" +
                "(?:\\.[a-zA-Z0-9](?:[a-zA-Z0-9-]{0,61}[a-zA-Z0-9])?)*" +
                "\\.[a-zA-Z]{2,}$"
    )

    // Matches international phone numbers: +1 555 123 4567, (555) 123-4567, etc.
    private val PHONE_REGEX = Regex(
        "^[+]?[(]?[0-9]{1,4}[)]?[-\\s.]?" +
                "[(]?[0-9]{1,3}[)]?[-\\s.]?" +
                "[0-9]{3,5}[-\\s.]?[0-9]{3,5}$"
    )

    /**
     * Returns `true` if [email] is a syntactically valid email address.
     *
     * @param email The string to validate.
     */
    fun isValidEmail(email: String): Boolean = EMAIL_REGEX.matches(email.trim())

    /**
     * Returns `true` if [phone] is a syntactically valid phone number.
     * Supports common international formats (e.g. `+1 555 123 4567`, `(555) 123-4567`).
     *
     * @param phone The string to validate.
     */
    fun isValidPhone(phone: String): Boolean = PHONE_REGEX.matches(phone.trim())

    /**
     * Truncates [text] to at most [maxLength] characters, appending [suffix] when truncated.
     * The total length of the returned string never exceeds [maxLength].
     *
     * Examples:
     * - `truncate("Hello World", 8)` → `"Hello..."`
     * - `truncate("Hi", 8)` → `"Hi"` (no truncation needed)
     *
     * @param text      The input string.
     * @param maxLength Maximum allowed length of the returned string (including suffix).
     * @param suffix    String appended to indicate truncation. Defaults to `"..."`.
     */
    fun truncate(text: String, maxLength: Int, suffix: String = "..."): String {
        if (text.length <= maxLength) return text
        val cutAt = (maxLength - suffix.length).coerceAtLeast(0)
        return text.take(cutAt).trimEnd() + suffix
    }

    /**
     * Converts [text] to title case: each word's first character is uppercased,
     * remaining characters are lowercased.
     *
     * Example: `toTitleCase("hello world")` → `"Hello World"`
     *
     * @param text The input string.
     */
    fun toTitleCase(text: String): String {
        return text.lowercase().split(" ").joinToString(" ") { word ->
            word.replaceFirstChar { it.uppercaseChar() }
        }
    }

    /**
     * Masks an email address to protect user privacy, keeping only the first 2 characters
     * of the local part visible.
     *
     * Example: `maskEmail("hello@example.com")` → `"he***@example.com"`
     *
     * If the local part is 2 characters or fewer, the original string is returned unchanged.
     *
     * @param email A valid email address string.
     */
    fun maskEmail(email: String): String {
        val atIndex = email.indexOf('@')
        if (atIndex <= 2) return email
        val local = email.substring(0, atIndex)
        val domain = email.substring(atIndex)
        val visible = local.take(2)
        val masked = "*".repeat(local.length - 2)
        return "$visible$masked$domain"
    }
}
