package org.aspose.diagram;

/**
 * Determines the dynamic connectors to which you want to add jumps.
 */
public final class LineJumpCodeValue {
    // Prevent instantiation
    private LineJumpCodeValue() {
    }

    public static final int NONE = 0;
    public static final int HORIZONTAL_LINES = 1;
    public static final int VERTICAL_LINES = 2;
    public static final int LAST_ROUTED_LINE = 3;
    public static final int LAST_DISPLAYED_LINE = 4;
    public static final int FIRST_DISPLAYED_LINE = 5;
    public static final int UNDEFINED = ShareConst.INT_DEFAULT;
}
