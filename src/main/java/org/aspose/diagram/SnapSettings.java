package org.aspose.diagram;

/**
 * Specifies the objects that shapes snap to when snap is active in the window. The value may be a sum of the values.
 */
public final class SnapSettings {
    // Prevent instantiation
    private SnapSettings() {
    }

    /**
     * Snap to nothing.
     */
    public static final int NONE = 0;

    /**
     * Snap to ruler subdivisions.
     */
    public static final int RULER_SUBDIVISIONS = 1;

    /**
     * Snap to grid.
     */
    public static final int GRID = 2;

    /**
     * Snap to guides.
     */
    public static final int GUIDES = 4;

    /**
     * Snap to selection handles.
     */
    public static final int HANDLES = 8;

    /**
     * Snap to vertices.
     */
    public static final int VERTICES = 16;

    /**
     * Snap to connection points.
     */
    public static final int CONNECTION_POINTS = 32;

    /**
     * Snap to the visible edges of shapes.
     */
    public static final int GEOMETRY = 256;

    /**
     * Snap to alignment box.
     */
    public static final int ALIGNMENT_BOX = 512;

    /**
     * Snap to shape extensions options.
     */
    public static final int EXTENSIONS = 1024;

    /**
     * Snap disabled.
     */
    public static final int DISABLED = 32768;

    /**
     * Snap to intersections.
     */
    public static final int INTERSECTIONS = 65536;

    /**
     * Undefined.
     */
    public static final int UNDEFINED = ShareConst.INT_DEFAULT;
}
