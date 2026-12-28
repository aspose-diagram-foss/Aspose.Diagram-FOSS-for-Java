package org.aspose.diagram;

/**
 * Port this class manually to Java.
 */
class PalCharacter {

    // No public constructor.
    private PalCharacter() {
    }

    /**
     * Converts the given character to upper case using culture‑invariant rules.
     *
     * @param c the character to convert
     * @return the upper‑case equivalent of {@code c}
     */
    static char toUpperInvariant(char c) {
        return Character.toUpperCase(c);
    }

    /**
     * Converts the given character to lower case using culture‑invariant rules.
     *
     * @param c the character to convert
     * @return the lower‑case equivalent of {@code c}
     */
    static char toLowerInvariant(char c) {
        return Character.toLowerCase(c);
    }
}
