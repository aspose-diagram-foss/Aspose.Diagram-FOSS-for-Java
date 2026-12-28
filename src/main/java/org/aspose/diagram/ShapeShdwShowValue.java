package org.aspose.diagram;

/**
 * Specifies the type of shadow for a shape.
 */
public final class ShapeShdwShowValue {
    // Prevent instantiation
    private ShapeShdwShowValue() {
    }

    /** Specifies that the shadow effect set is displayed only if the shape has a Geometry Section_Type. */
    public static final int HAS_GEOM_SHOW = 0;

    /** Specifies that the shadow effect set is displayed only if the shape has a Geometry Section_Type
     * and the shape is a top-level shape. */
    public static final int TOP_LEVEL_SHOW = 1;

    /** Specifies that the shadow effect set is always displayed. */
    public static final int ALWAYS_SHOW = 2;

    /** Undefined. */
    public static final int UNDEFINED = ShareConst.INT_DEFAULT;
}
