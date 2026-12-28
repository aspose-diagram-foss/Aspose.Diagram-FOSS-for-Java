package org.aspose.diagram;

/**
 * Specifies how placeable shapes flip and/or rotate on a page when shapes are laid out using the Lay Out Shapes command in Microsoft Visio. The following hexadecimal values are allowed.
 */
public final class PlaceFlipValue {
    /** Default. Do not flip. */
    public static final int DEFAULT_NO_FLIP = 0;
    /** Flip horizontal. */
    public static final int FLIP_HORIZONTAL = 1;
    /** Flip vertical. */
    public static final int FLIP_VERTICAL = 2;
    /** Flip in 90-degree increments. */
    public static final int FLIP90_INCREMENTS = 3;
    /** No flip. */
    public static final int NO_FLIP = 4;
    /** Undefined. */
    public static final int UNDEFINED = ShareConst.INT_DEFAULT;

    private PlaceFlipValue() {
        // Prevent instantiation
    }
}
