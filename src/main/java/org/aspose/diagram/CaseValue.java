package org.aspose.diagram;

/**
 * Determines the case of a shape's text. All capital (uppercase) letters (1) and initial capital letters (2) do not change the appearance of text that was entered in all capital letters. The text must be entered in lowercase letters for these options to show an effect.
 */
public final class CaseValue {
    // Normal case.
    public static final int NORMAL_CASE = 0;
    // All capital (uppercase) letters.
    public static final int ALL_CAPITAL_LETTERS = 1;
    // Initial capital letters only.
    public static final int INITIAL_CAPITAL_LETTERS_ONLY = 2;
    // Undefined.
    public static final int UNDEFINED = ShareConst.INT_DEFAULT;

    private CaseValue() {
        // Prevent instantiation
    }
}
