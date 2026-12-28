package org.aspose.diagram;

/**
 * You need to use this comparer when all of the following is true:
 * 1. You need to create a {@link java.util.SortedMap} with case-sensitive string keys.
 * 2. You will export this list to document formats that have text golds.
 *
 * This comparer implements string compare using Unicode character values exactly the way strings
 * are sorted in Java. If you don't use this comparer, then golds in .NET and Java could be different
 * because .NET default string sorting algorithm is different (it looks more like case-insensitive).
 *
 * @see StringOrdinalIgnoreCaseComparer
 *
 * assembly‑level visibility modifiers.
 */
class StringOrdinalComparer implements IComparer {

    // Use the singleton instance instead.
    private StringOrdinalComparer() {
    }

    @Override
    public int compare(Object a, Object b) {
        return ((String) a).compareTo((String) b);
    }

    /**
     * Do not create instances of this class. Use this instance instead.
     */
    static final IComparer DEFAULT = new StringOrdinalComparer();
}
