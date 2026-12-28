package org.aspose.diagram;

/**
 * Specifies the type of behavior the x or y-coordinate of the control handle exhibits after the handle is moved.
 */
public final class ConValue {
    // Prevent instantiation
    private ConValue() {
    }

    /**
     * Proportional. The control handle can be moved, and it also moves in proportion with the shape when it is stretched.
     */
    public static final int PROPORTIONAL = 0;

    /**
     * Proportional locked. The control handle moves in proportion with the shape, but the control handle itself cannot be moved.
     */
    public static final int PROPORTIONAL_LOCKED = 1;

    /**
     * Offset from left edge. The control handle is offset a constant distance from the left side of the shape.
     */
    public static final int OFFSET_FROM_LEFT_EDGE = 2;

    /**
     * Offset from center. The control handle is offset a constant distance from the center of the shape.
     */
    public static final int OFFSET_FROM_CENTER = 3;

    /**
     * Offset from right edge. The control handle is offset a constant distance from the right side of the shape.
     */
    public static final int OFFSET_FROM_RIGHT_EDGE = 4;

    /**
     * Proportional, hidden. Same as 0, but the control handle is not visible.
     */
    public static final int PROPORTIONAL_HIDDEN = 5;

    /**
     * Proportional locked, hidden. Same as 1, but the control handle is not visible.
     */
    public static final int PROPORTIONAL_LOCKED_HIDDEN = 6;

    /**
     * Offset from left edge, hidden. Same as 2, but the control handle is not visible.
     */
    public static final int OFFSET_FROM_LEFT_EDGE_HIDDEN = 7;

    /**
     * Offset from center, hidden. Same as 3, but the control handle is not visible.
     */
    public static final int OFFSET_FROM_CENTER_HIDDEN = 8;

    /**
     * Offset from right edge, hidden. Same as 4, but the control handle is not visible.
     */
    public static final int OFFSET_FROM_RIGHT_EDGE_HIDDEN = 9;

    /**
     * Undefined.
     */
    public static final int UNDEFINED = ShareConst.INT_DEFAULT;
}
