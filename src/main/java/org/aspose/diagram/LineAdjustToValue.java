package org.aspose.diagram;

/**
 * Specifies which dynamic connectors to line up on top of one another if they route on top of each other.
 * <p>
 * integer constants defined below.
 * </p>
 */
public final class LineAdjustToValue {
    // Prevent instantiation
    private LineAdjustToValue() {
        // No instances allowed
    }

    /** Routing style default. */
    public static final int ROUTING_STYLE_DEFAULT = 0;
    /** All lines that are close to each other. */
    public static final int ALL_LINES_CLOSE = 1;
    /** No lines. */
    public static final int NO_LINES = 2;
    /** Related lines. */
    public static final int RELATEDLINES = 3;
    /** Undefined. */
    public static final int UNDEFINED = ShareConst.INT_DEFAULT;
}
