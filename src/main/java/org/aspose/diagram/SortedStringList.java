package org.aspose.diagram;

import java.util.Collection;
import java.util.TreeMap;

/**
 * Uses this class instead of {@link TreeMap} whenever you need a sorted list with string keys.
 * This class simplifies creation and ensures that sort order is same as in Java.
 */
class SortedStringList<T> extends TreeMap<String, T> {

    /**
     * Creates a case-sensitive sorted list.
     */
    SortedStringList() {
        this(true);
    }

    /**
     * Creates a case-sensitive or case-insensitive string list.
     *
     * @param isCaseSensitive true for case‑sensitive sorting, false for case‑insensitive.
     */
    SortedStringList(boolean isCaseSensitive) {
        super(isCaseSensitive ? StringOrdinalComparer.DEFAULT : StringOrdinalIgnoreCaseComparer.DEFAULT);
    }

    int getCount() {
        return size();
    }

    T add(String key, T value) {
        return put(key, value);
    }

    boolean contains(String key) {
        return containsKey(key);
    }

    Collection<T> getValueList() {
        return values();
    }
}
