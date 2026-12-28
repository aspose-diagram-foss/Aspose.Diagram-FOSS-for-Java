package org.aspose.diagram;

import java.util.ArrayList;

/**
 * Array related utility functions.
 */
class ArrayUtil {

    /** No ctor. */
    private ArrayUtil() {
        // private constructor to prevent instantiation
    }

    /**
     * This code was copied and modified from Rotor.
     * Performs a binary search without boxing elements of the array.
     *
     * @param array  Array to search in
     * @param index  Start index
     * @param length Length of search area
     * @param value  Value to search for
     * @return Index of the found value or negated index of possible insertion
     */
    static int binarySearch(int[] array, int index, int length, int value) {

        int lo = index;
        int hi = index + length - 1;

        while (lo <= hi) {
            int median = (lo + hi) >> 1;
            int v = array[median];

            if (v == value) {
                return median;
            }

            if (v < value) {
                lo = median + 1;
            } else {
                hi = median - 1;
            }
        }

        return ~lo;
    }

    /**
     * Use this instead of ArrayList.toArray for autoporting to work.
     *
     * @param src source ArrayList
     * @return long array containing the elements of src
     */
    static long[] arrayListToLongArray(ArrayList src) {
        long[] result = new long[src.size()];
        for (int i = 0; i < result.length; i++) {
            // Assuming the list contains Number objects (e.g., Long, Integer)
            result[i] = ((Number) src.get(i)).longValue();
        }
        return result;
    }
}
