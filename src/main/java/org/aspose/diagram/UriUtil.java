package org.aspose.diagram;

import java.lang.StringBuilder;

/**
 * Internal class originally from Aspose.Diagram.Internal.Rendering.
 */
final class UriUtil {

    // No public constructor.
    private UriUtil() {
        // private to prevent instantiation
    }

    /**
     * Makes full uri path from base uri and given uri. Leaves escaped characters 'as is'.
     */
    static String constructAbsoluteUri(String baseUri, String originalUri) {
        return isAbsoluteHref(originalUri) ? originalUri : combineHref(baseUri, originalUri);
    }

    /**
     * Makes full uri path from base uri and given uri. Unescapes the result.
     */
    static String constructUnescapedAbsoluteUri(String baseUri, String originalUri) {
        originalUri = unescapeHref(originalUri);
        return isAbsoluteHref(originalUri) ? originalUri : combineHref(baseUri, originalUri);
    }

    /**
     * Returns true if the URI, UNC path or file path is absolute (rooted).
     */
    static boolean isAbsoluteHref(String href) {
        return isHrefWithScheme(href) || isAbsoluteLocalFilePath(href) || isUncPath(href);
    }

    /**
     * Returns true if the string seems to be a URI with a scheme.
     */
    static boolean isHrefWithScheme(String href) {
        // Example: http://myserver/myfolder/myfile.doc returns true,
        // but X:\test\test.txt returns false;
        return href.indexOf(':') > 1;
    }

    /**
     * Returns true if the string seems to be a an absolute local file path or UNC path.
     */
    static boolean isFilePath(String href) {
        return isAbsoluteLocalFilePath(href) || isUncPath(href);
    }

    /**
     * Returns true if the string seems to be an absolute local file path.
     */
    static boolean isAbsoluteLocalFilePath(String href) {
        // Example: X:\MyFolder\MyFile.doc
        return (href.length() > 2) && isDriveLetter(href.charAt(0)) && (href.charAt(1) == ':')
                && ((href.charAt(2) == '\\') || (href.charAt(2) == '/'));
    }

    /**
     * Returns true if the string seems to be a UNC path.
     */
    static boolean isUncPath(String href) {
        // Example: \\myserver\myfolder\myfile.doc
        return href.startsWith("\\\\");
    }

    private static boolean isDriveLetter(char c) {
        return ((c >= 'a') && (c <= 'z')) || ((c >= 'A') && (c <= 'Z'));
    }

    /**
     * The base uri can be a local or remote uri.
     * I'm not using the Uri class because if baseUri does not end with a slash,
     * its ctor will treat the last subfolder as the file name.
     */
    static String combineHref(String basePart, String relativePart) {
        if (!MiscUtils.hasChars(basePart))
            return relativePart;

        // This is our best guess at using the correct path separator.
        // If there are forward slashes already, use one of them, otherwise use backward slash,
        String separator;
        if (basePart.indexOf("\\") != -1)
            separator = "\\";
        else
            separator = "/";

        if (basePart.endsWith(separator))
            return basePart + relativePart;
        else
            return basePart + separator + relativePart;
    }

    /**
     * Returns true if the string starts with the "#" sign.
     */
    static boolean isSubAddressOnly(String href) {
        return href.startsWith("#");
    }

    /**
     * Escapes the specified string if it needs escaping and is not already escaped.
     */
    static String escapeHref(String href) {
        return isHrefThatNeedsEscaping(href) ? escapeHrefAnyway(href) : href;
    }

    /**
     * Escapes the specified string.
     */
    static String escapeHrefAnyway(String href) {
        StringBuilder builder = new StringBuilder();
        int index = 0;

        while (index < href.length()) {
            char ch = href.charAt(index);

            if (isCharThatNeedsEscaping(ch)) {
                builder.append(escapeChar(ch));
            } else {
                builder.append(ch);
            }

            index++;
        }

        return builder.toString();
    }

    /**
     * Unescapes provided string if it needs unescaping.
     */
    static String unescapeHref(String href) {
        if (!MiscUtils.hasChars(href))
            return href;

        StringBuilder builder = new StringBuilder();

        int index = 0;

        while (index < href.length()) {
            char ch = href.charAt(index);

            if ((ch == '%') && (index + 2 < href.length())) {
                String escapeString = href.substring(index, index + 3);

                if (isEscapedCharString(escapeString)) {
                    builder.append(unescapeCharString(escapeString));
                    index += 3;
                    continue;
                }
            }

            builder.append(ch);
            index++;
        }

        return builder.toString();
    }

    private static boolean isCharThatNeedsEscaping(char ch) {
        return G_CHARS_THAT_ARE_ESCAPED_IN_URI.indexOf(ch) >= 0;
    }

    /**
     * Checks if the provided path string is escaped or does not need escaping.
     */
    private static boolean isHrefThatNeedsEscaping(String href) {
        // Check if path string is empty or null.
        if (!MiscUtils.hasChars(href))
            return false;

        // Local file and UNC paths do not need escaping.
        if (isAbsoluteLocalFilePath(href) || isUncPath(href))
            return false;

        // Check if path string contains characters invalid for escaped URI.
        for (char c : gCharsNotValidInEscapedUri) {
            if (href.indexOf(c) >= 0)
                return true;
        }

        // Check if all '%' characters correspond to valid URI escapes.
        for (int i = 0; i < href.length(); i++) {
            if ((href.charAt(i) == '%') && (i + 2 < href.length())) {
                if (!isEscapedCharString(href.substring(i, i + 3)))
                    return true;
            }
        }

        return false;
    }

    /**
     * Checks if the provided string is an escaped char.
     */
    private static boolean isEscapedCharString(String s) {
        return (s.length() == 3) && (s.charAt(0) == '%')
                && MiscUtils.isHexDigit(s.charAt(1)) && MiscUtils.isHexDigit(s.charAt(2));
    }

    private static char unescapeCharString(String s) {
        return (char) (MiscUtils.hexCharToDigit(s.charAt(1)) * 0x10
                + MiscUtils.hexCharToDigit(s.charAt(2)));
    }

    static String replaceEscapeChars(String value) {
        if (value == null) {
            return "";
        }
        value = value.replace("&amp;", "&");
        value = value.replace("&lt;", "<");
        value = value.replace("&gt;", ">");
        return value;
    }

    private static String escapeChar(char ch) {
        StringBuilder builder = new StringBuilder(3);
        builder.append('%');
        builder.append(gHexUpperChars[(ch & 0xf0) >> 4]);
        builder.append(gHexUpperChars[ch & 0x0f]);
        return builder.toString();
    }

    private static final char[] gHexUpperChars = {
            '0', '1', '2', '3', '4', '5', '6', '7',
            '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'
    };
    static final String G_CHARS_THAT_ARE_ESCAPED_IN_URI = " <>{}|^[]`\"%";
    private static final char[] gCharsNotValidInEscapedUri = {
            ' ', '<', '>', '{', '}', '|', '^', '[', ']', '`', '\"'
    };
}
