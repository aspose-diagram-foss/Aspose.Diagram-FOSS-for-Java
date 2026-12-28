package org.aspose.diagram;

/**
 * A complementary class to {@link StringOrdinalComparer}.
 * Use this class when you need to create a {@link java.util.SortedMap} with case‑insensitive
 * string keys and you will export this list to document formats that have text glyphs.
 */
class StringOrdinalIgnoreCaseComparer implements IComparer {

    /**
     * Use the singleton instance instead.
     */
    private StringOrdinalIgnoreCaseComparer() {
        // private to prevent external instantiation
    }

    /**
     * Compares two objects as case‑insensitive strings.
     *
     * @param a first object
     * @param b second object
     * @return negative if a &lt; b, zero if equal, positive if a &gt; b
     */
    @Override
    public int compare(Object a, Object b) {
        // Object equality and null string comparison used only in .NET.
        // Our (.NET) paradigm is that null sorts less than any other string and
        // that two nulls sort as equal. (sk plus: two equal constant strings always stored in a single object).
        if (a == b) {
            return 0;
        }
        if (a == null) {
            return -1; // null < non‑null
        }
        if (b == null) {
            return 1; // non‑null > null
        }

        String s1 = (String) a;
        String s2 = (String) b;
        int n1 = s1.length();
        int n2 = s2.length();

        for (int i1 = 0, i2 = 0; i1 < n1 && i2 < n2; i1++, i2++) {
            int c1 = s1.charAt(i1);
            int c2 = s2.charAt(i2);

            // Case insensitive comparison of ASCII chars taken from Rotor COMString::CaseInsensitiveCompHelper.
            if ((c1 | c2) <= 0x7F) {
                // uppercase both chars.
                if (c1 >= 'a' && c1 <= 'z') {
                    c1 ^= 0x20;
                }
                if (c2 >= 'a' && c2 <= 'z') {
                    c2 ^= 0x20;
                }

                // Return the (case‑insensitive) difference between them.
                if (c1 != c2) {
                    return c1 - c2;
                }
            } else {
                // Non ASCII chars comparison. Added for compatibility.
                // Code taken from java.lang.String.CaseInsensitiveComparator.
                if (c1 != c2) {
                    c1 = PalCharacter.toUpperInvariant((char) c1);
                    c2 = PalCharacter.toUpperInvariant((char) c2);
                    if (c1 != c2) {
                        c1 = PalCharacter.toLowerInvariant((char) c1);
                        c2 = PalCharacter.toLowerInvariant((char) c2);
                        if (c1 != c2) {
                            return c1 - c2;
                        }
                    }
                }
            }
        }

        return n1 - n2;
    }

    /**
     * Do not create instances of this class. Use this instance instead.
     */
    static final IComparer DEFAULT = new StringOrdinalIgnoreCaseComparer();
}
