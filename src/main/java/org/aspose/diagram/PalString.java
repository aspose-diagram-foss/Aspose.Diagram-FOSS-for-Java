package org.aspose.diagram;

import java.text.Collator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.regex.Pattern;

/**
 * Port this class manually to Java.
 */
class PalString {

    // No public ctor.
    private PalString() {
    }

    

    /**
     * Compares strings using case‑insensitive compare and returns true if they are same.
     */
    static boolean equalsIgnoreCase(String a, String b) {
        if (a == null) {
            return b == null;
        }
        return a.equalsIgnoreCase(b);
    }

}
