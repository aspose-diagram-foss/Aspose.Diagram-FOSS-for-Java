package org.aspose.diagram;

import java.util.Map;
import java.util.TreeMap;

/**
 * Compatibility class for System.Collections.Specialized.CollectionsUtil.
 * String.CASE_INSENSITIVE_ORDER provides the same lookup semantics.
 */
class CollectionsUtil {

    // No public constructor.
    private CollectionsUtil() {
    }

    public static Map<String, String> createCaseInsensitiveHashtable() {
        return new TreeMap<String, String>(String.CASE_INSENSITIVE_ORDER);
    }
}
