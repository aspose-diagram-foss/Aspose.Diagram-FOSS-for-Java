package org.aspose.diagram;

/**
 * Specifies how a placeable shape flips and/or rotates on the page when a user selects Lay Out Shapes (Shapes menu).
 */
public final class ShapePlaceFlipValue {
    private ShapePlaceFlipValue() {
        // Prevent instantiation
    }

    /** Use page default. */
    public static final int USE_PAGE_DEFAULT = 0;

    /** Flip horizontal. */
    public static final int FLIP_HORIZONTAL = 1;

    /** Flip vertical. */
    public static final int FLIP_VERTICAL = 2;

    /** Flip in 90 degree increments between 0 and 270. */
    public static final int FLIP90_DEGREE_INCREMENT_BETWEEN0_AND270 = 4;

    /** No flip. */
    public static final int NO_FLIP = 8;

    /** Undefined */
    public static final int UNDEFINED = ShareConst.INT_DEFAULT;
}
