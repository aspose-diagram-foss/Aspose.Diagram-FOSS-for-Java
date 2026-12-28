package org.aspose.diagram;

/**
 *
 * This class provides method to format numbers and date time values into strings
 * and also to parse them back into values.
 *
 */
class PalFormatter {

    private PalFormatter() {
        // Prevent instantiation.
    }

    /**
     * Formats a DateTime value to XML string and adds the UTC "Z" suffix.
     */
    static String dateTimeToXml(java.util.Date value) {
        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'");
        sdf.setTimeZone(java.util.TimeZone.getTimeZone("UTC"));
        return sdf.format(value);
    }

    /**
     * Formats an integer value to XML string.
     */
    static String intToXml(int value) {
        return intToStr(value);
    }

    /**
     * Parses an XML string into an integer value.
     *
     * FIX 6000 A document has a value "320.0" in an integer property. This is not valid according to
     * the schema but MS Word reads it okay. We used to parse integer strictly and it threw.
     * Fixed by parsing doubles and casting to int. This is not best, but okay for now.
     * As a result of the fix returns 0 if cannot parse the string. This is not the best solution of course,
     * but okay for now.
     */
    static int xmlToInt(String val) {
        return MiscUtils.castDoubleToInt(parseDouble(val));
    }

    /**
     * Parses a string into a double value.
     *
     * Returns 0 if cannot parse the string. This is not the best solution of course, but okay for now.
     *
     * Allows leading sign.
     * Allows leading and trailing spaces.
     * Allows "." as a decimal point.
     * Allows exponent.
     *
     * Yes, we do get values with exponents, for example in custom document properties.
     */
    static double parseDouble(String val) {
        double result = tryParseDoubleInvariant(val);
        return Double.isNaN(result) ? 0 : result;
    }

    /**
     * Tries to parse a double with the invariant culture. Returns NaN if cannot parse.
     *
     * Allows leading sign
     * Allows leading and trailing spaces.
     * Allows "." as a decimal point.
     * Allows exponent.
     */
    static double tryParseDoubleInvariant(String s) {
        if (s == null) {
            return Double.NaN;
        }
        try {
            // Trim spaces to emulate NumberStyles.Float with invariant culture.
            return Double.parseDouble(s.trim());
        } catch (NumberFormatException e) {
            return Double.NaN;
        }
    }

    /**
     * Parses a string into an integer value.
     *
     * RK This throws when cannot parse. This is inconsistent with ParseDouble.
     *
     * Leading sign is allowed.
     * Leading space is allowed.
     * Trailing space is allowed.
     */
    static int parseInt(String val) {
        if (val == null) {
            throw new NumberFormatException("null");
        }
        return Integer.parseInt(val.trim());
    }

    /**
     * Parses a string into a boolean value.
     * Allows leading and trailing space.
     * Recognized only case‑insensitive "true" and "false".
     */
    static boolean parseBoolTrueFalse(String val) {
        if (val == null) {
            throw new IllegalArgumentException("null");
        }
        String v = val.trim();
        if (v.equalsIgnoreCase("true")) {
            return true;
        }
        if (v.equalsIgnoreCase("false")) {
            return false;
        }
        throw new IllegalArgumentException("Invalid boolean value: " + val);
    }

    static String intToStr(int val) {
        return Integer.toString(val);
    }

    /**
     * Returns a "1A" string.
     */
    static String intToStrX2(int val) {
        return String.format("%02X", val);
    }

    /**
     * Returns a "123A" string.
     */
    static String intToStrX4(int val) {
        return String.format("%04X", val);
    }
}
