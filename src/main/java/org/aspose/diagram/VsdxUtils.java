package org.aspose.diagram;

import java.util.regex.Pattern;

/**
 */
class VsdxUtils {

    static int cultureNameToLangID(String cultureName) {
        CultureInfo culture = CultureInfo.InvariantCulture;
        try {
            culture = new CultureInfo(cultureName);
        } catch (IllegalArgumentException e) {
            return ShareConst.INT_DEFAULT;
        }
        return culture.LCID;
    }

    static String cultureNameFromLangID(int id) {
        CultureInfo culture = CultureInfo.InvariantCulture;
        try {
            culture = new CultureInfo(id);
        } catch (IllegalArgumentException e) {
        }
        return culture.Name;
    }

    static boolean tryParseStringBoolValue(String value) {
        if (value.toLowerCase().equals(VsdxConst.STRING_TRUE)) {
            return true;
        } else if (value.toLowerCase().equals(VsdxConst.STRING_FALSE)) {
            return false;
        } else {
            double v = MiscUtils.parseDouble(value);
            return v != 0.0;
        }
    }

    static boolean isNull(String value) {
        return (value == null);
    }

    static boolean isInd(String value) {
        return (value.indexOf("-1.#") != -1);
    }

    static boolean isNullOrThemed(String value) {
        return (value == null || value.equals(VsdxConst.THEMED));
    }

    static boolean isInt(String value) {
        Pattern regex = Pattern.compile("^[0-9]+$");
        return regex.matcher(value).matches();
    }
}
