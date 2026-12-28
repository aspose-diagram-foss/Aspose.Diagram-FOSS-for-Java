package org.aspose.diagram;

/**
 * Type specifies a data type for the text field value.
 */
public final class TypeFieldValue {
    // Prevent instantiation
    private TypeFieldValue() {
    }

    /**
     * String.
     */
    public static final int STRING = 0;

    /**
     * Number. Includes date, time, duration, and currency values as well as scalars,
     * dimensions, and angles.
     */
    public static final int NUMBER = 2;

    /**
     * Date or time value. Displays days, months, and years, or seconds, minutes,
     * and hours, or a combined date and time value.
     */
    public static final int DATE_TIME = 5;

    /**
     * Duration value. Displays elapsed time.
     */
    public static final int DURATION = 6;

    /**
     * Currency value. Uses the system's current regional settings.
     */
    public static final int CURRENCY = 7;

    /**
     * Undefined.
     */
    public static final int UNDEFINED = ShareConst.INT_DEFAULT;
}
