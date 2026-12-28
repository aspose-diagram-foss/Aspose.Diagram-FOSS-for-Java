package org.aspose.diagram;

/**
 * Specifies the objects that shapes snap to when snap is active in the window
 */
public final class SnapSettingsValue {
    private SnapSettingsValue() {
        // Prevent instantiation
    }

    public static final int SNAP_TO_NOTHING = 0; // Snap to nothing.
    public static final int SNAP_TO_RULER_SUBDIVISIONS = 1; // Snap to ruler subdivisions.
    public static final int SNAP_TO_GRID = 2; // Snap to grid.
    public static final int SNAP_TO_GUIDES = 4; // Snap to guides.
    public static final int SNAP_TO_SELECTION_HANDLES = 8; // Snap to selection handles.
    public static final int SNAP_TO_VERTICES = 16; // Snap to vertices.
    public static final int SNAP_TO_CONNECTION_POINTS = 32; // Snap to connection points.
    public static final int SNAP_TO_THE_VISIBLE_EDGES_OF_SHAPES = 256; // Snap to the visible edges of shapes.
    public static final int SNAP_TO_ALIGNMENT_BOX = 512; // Snap to alignment box.
    public static final int SNAP_TO_SHAPE_EXTENSIONS_OPTIONS = 1024; // Snap to shape extensions options.
    public static final int SNAP_DISABLED = 32768; // Snap disabled.
    public static final int SNAP_TO_INTERSECTIONS = 65536; // Snap to intersections.
    public static final int UNDEFINED = ShareConst.INT_DEFAULT; // Undefined.
}
