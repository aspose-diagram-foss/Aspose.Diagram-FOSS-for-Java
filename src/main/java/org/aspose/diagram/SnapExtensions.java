package org.aspose.diagram;

/**
 * Specifies whether a specific snap extension setting is enabled or disabled for the active window. The value can be a sum of the values.
 */
public final class SnapExtensions {
    private SnapExtensions() {
        // Prevent instantiation
    }

    public static final int NONE = 0; // Snap to nothing.
    public static final int ALIGNMENT_BOX_EXTENSION = 1; // Snap to alignment box extension.
    public static final int CENTER_AXES = 2; // Snap to center axis extension.
    public static final int CURVE_TANGENT = 4; // Snap to curve tangent extension.
    public static final int ENDPOINT = 8; // Snap to end point extension.
    public static final int MIDPOINT = 16; // Snap to mid point extension.
    public static final int LINEAR_EXTENSION = 32; // Snap to linear extension.
    public static final int CURVE_EXTENSION = 64; // Snap to curve extension.
    public static final int ENDPOINT_PERPENDICULAR = 128; // Snap to end point perpendicular extension.
    public static final int MIDPOINT_PERPENDICULAR = 256; // Snap to mid point perpendicular extension.
    public static final int ENDPOINT_HORIZONTAL = 512; // Snap to end point horizontal extension.
    public static final int ENDPOINT_VERTICAL = 1024; // Snap to end point vertical extension.
    public static final int ELLIPSE_CENTER = 2048; // Snap to ellipse center extension.
    public static final int ISOMETRIC_ANGLES = 4096; // Snap to isometric angles extension.
    public static final int UNDEFINED = ShareConst.INT_DEFAULT; // Undefined.
}
