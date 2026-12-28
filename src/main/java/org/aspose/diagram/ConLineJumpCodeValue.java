package org.aspose.diagram;

/**
 * Determines whether a connector jumps when two connectors cross.
 */
public final class ConLineJumpCodeValue {
    private ConLineJumpCodeValue() {
        // Prevent instantiation
    }

    // Page default.
    public static final int PAGE_DEFAULT = 0;
    // Never.
    public static final int NEVER = 1;
    // Always
    public static final int ALWAYS = 2;
    // Other connector jumps.
    public static final int OTHER_CONNECTOR_JUMPS = 3;
    // Neither connector jumps.
    public static final int NEITHER_CONNECTOR_JUMPS = 4;
    // Undefined.
    public static final int UNDEFINED = ShareConst.INT_DEFAULT;
}
