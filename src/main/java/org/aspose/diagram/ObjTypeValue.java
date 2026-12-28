package org.aspose.diagram;

/**
 * Specifies whether objects are placeable or routable in diagrams when you use Microsoft Visio to lay out shapes on the drawing page.
 * <p>
 * constant holder class with {@code int} fields because Java enums are not used for this project’s enum mapping.
 * Type safety is therefore lost; use the integer constants directly.
 * </p>
 */
public final class ObjTypeValue {
    public static final int DRAWING_CONTEXT = 0;
    public static final int SHAPE_PLACEABLE = 1;
    public static final int SHAPE_ROUTABLE = 2;
    public static final int SHAPE_NOT_PLACEABLE_NOT_ROUTABLE = 4;
    public static final int SHAPE_PLACEABLE_ROUTABLE = 8;
    public static final int UNDEFINED = ShareConst.INT_DEFAULT;

    private ObjTypeValue() {
        // Prevent instantiation
    }
}
