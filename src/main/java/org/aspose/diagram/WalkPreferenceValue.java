package org.aspose.diagram;

/**
 * Specifies whether an endpoint of a 1-D shape moves to a horizontal or vertical connection point
 * on the shape it is glued to, using dynamic glue, when the shape is moved to an ambiguous position.
 * <p>
 * NOTE: This class was originally a C# enum. It has been converted to a Java int constant class,
 * </p>
 */
public final class WalkPreferenceValue {
    // Prevent instantiation
    private WalkPreferenceValue() {
    }

    /** The default. Both endpoints of the 1-D shape move to horizontal connection points (side-to-side connections). */
    public static final int SIDE_TO_SIDE_CONNECTIONS = 0;

    /** The begin point of the 1-D shape moves to a vertical connection point, and the end point moves to a horizontal connection point (top-to-side or bottom-to-side connections). */
    public static final int TOP_TO_SIDE_OR_BOTTOM_TO_SIDE_CONNECTIONS = 1;

    /** The begin point of the 1-D shape moves to a horizontal connection point, and the end point moves to a vertical connection point (side-to-top or side-to-bottom connections). */
    public static final int SIDE_TO_TOP_OR_SIDE_TO_BOTTOM_CONNECTIONS = 2;

    /** Both endpoints of the 1-D shape move to vertical connection points (top-to-bottom connections). */
    public static final int TOP_TO_BOTTOM_CONNECTIONS = 3;

    /** Undefined. */
    public static final int UNDEFINED = ShareConst.INT_DEFAULT;
}
