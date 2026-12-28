package org.aspose.diagram;

/**
 * Specifies placement behavior for a placeable shape.
 */
public final class ShapeFixedCodeValue {
    private ShapeFixedCodeValue() {
        // Prevent instantiation
    }

    /** Don't move this shape when using the Lay Out Shapes command in Microsoft Visio. */
    public static final int NO_MOVE_USING_LAY_OUT_SHAPES = 1;
    /** Don't move this shape and do not allow other placeable shapes to be placed on it. */
    public static final int NO_MOVE_AND_NO_ALLOW_SHAPES_PLACED = 2;
    /** Don't move this shape but do allow other placeable shapes to be placed on it. */
    public static final int NO_MOVE_ALLOW_SHAPES_PLACED = 4;
    /** Ignore connection point locations when being routed to. */
    public static final int IGNORE_CONNECTION_POINT = 32;
    /** Only allow routing to sides with connection points. */
    public static final int ALLOW_ROUTING_TO_SIDES_WITH_CONNECTION_POINTS = 64;
    /** Don't glue to the perimeter of this shape. Glue to the shape's alignment box instead. */
    public static final int NO_GLUE_TO_PERIMETER = 128;
    /** Undefined. */
    public static final int UNDEFINED = ShareConst.INT_DEFAULT;
}
