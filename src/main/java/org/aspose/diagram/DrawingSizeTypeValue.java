package org.aspose.diagram;

/**
 * Specifies the drawing size of a page.
 */
public final class DrawingSizeTypeValue {
    private DrawingSizeTypeValue() {
        // Prevent instantiation
    }

    /** Same as printer. */
    public static final int SAME_AS_PRINTER = 0;
    /** Fit page to drawing contents. */
    public static final int FIT_PAGE_DRAW_CONTENTS = 1;
    /** Standard. */
    public static final int STANDARD = 2;
    /** Custom page size. */
    public static final int CUSTOM_PAGE_SIZE = 3;
    /** Custom scaled drawing size. */
    public static final int CUSTOM_SCALED_DRAW_SIZE = 4;
    /** Metric (ISO). */
    public static final int METRIC_ISO = 5;
    /** ANSI engineering. */
    public static final int ANSI_ENGINEERING = 6;
    /** ANSI architectural. */
    public static final int ANSI_ARCHITECTURAL = 7;
    /** Undefined. */
    public static final int UNDEFINED = ShareConst.INT_DEFAULT;
}
