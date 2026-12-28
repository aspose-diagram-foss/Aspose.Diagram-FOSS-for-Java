package org.aspose.diagram;

/**
 * Specifies whether a specific snap extension setting is enabled or disabled for the active window. The value can be a sum of the values in the following table.
 */
public final class SnapExtensionsValue {
    private SnapExtensionsValue() {
        // Prevent instantiation
    }

    public static final int SNAP_TO_NOTHING = 0; // Snap to nothing.
    public static final int SNAP_TO_ALIGNMENT_BOX_EXTENSION = 1; // Snap to alignment box extension.
    public static final int SNAP_TO_CENTER_AXIS_EXTENSION = 2; // Snap to center axis extension.
    public static final int SNAP_TO_CURVE_TANGENT_EXTENSION = 4; // Snap to curve tangent extension.
    public static final int SNAP_TO_END_POINT_EXTENSION = 8; // Snap to end point extension.
    public static final int SNAP_TO_MID_POINT_EXTENSION = 16; // Snap to mid point extension.
    public static final int SNAP_TO_LINEAR_EXTENSION = 32; // Snap to linear extension.
    public static final int SNAP_TO_CURVE_EXTENSION = 64; // Snap to curve extension.
    public static final int SNAP_TO_END_POINT_PERPENDICULAR_EXTENSION = 128; // Snap to end point perpendicular extension.
    public static final int SNAP_TO_MID_POINT_PERPENDICULAR_EXTENSION = 256; // Snap to mid point perpendicular extension.
    public static final int SNAP_TO_END_POINT_HORIZONTAL_EXTENSION = 512; // Snap to end point horizontal extension.
    public static final int SNAP_TO_END_POINT_VERTICAL_EXTENSION = 1024; // Snap to end point vertical extension.
    public static final int SNAP_TO_ELLIPSE_CENTER_EXTENSION = 2048; // Snap to ellipse center extension.
    public static final int SNAP_TO_ISOMETRIC_ANGLES_EXTENSION = 4096; // Snap to isometric angles extension.
    public static final int UNDEFINED = ShareConst.INT_DEFAULT; // Undefined.
}
