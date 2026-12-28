package org.aspose.diagram;

/**
 * Structured storage elements must be sorted.
 * It is very important to sort "correctly" according to the structured storage
 * rules, otherwise the produced file will not be valid.
 *
 */
class MemoryStorageNameComparer implements IComparer {

    /**
     * Implements IComparer.Compare.
     * becomes a normal public method.
     */
    @Override
    public int compare(Object x, Object y) {
        String s1 = (x instanceof String) ? (String) x : null;
        String s2 = (y instanceof String) ? (String) y : null;

        // First compare the length, the shorter string is considered smaller.
        int result = Integer.compare(s1.length(), s2.length());
        if (result == 0) {
            // Now compare the name itself, but take care.
            // First of all, the compare is case insensitive, but I cannot use
            // string.Compare because it incorrectly compares some special
            // characters like 0x01, 0x03 and 0x05 that occur in stream names.
            // Also, the underscore character is considered greater than all alpha chars.
            // The simplest solution is to convert all to upper case (not lowercase)
            // and compare ordinal values of the characters.
            // Converting to upper case is important because it ensures that the underscore
            // character is treated as greater than all alpha chars.
            return s1.toUpperCase().compareTo(s2.toUpperCase());
        }
        return result;
    }
}
