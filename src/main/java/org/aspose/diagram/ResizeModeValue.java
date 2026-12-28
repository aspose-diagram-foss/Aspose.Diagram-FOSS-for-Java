package org.aspose.diagram;

/**
 * Specifies the current resize behavior setting for the shape when contained in a group.
 */
public final class ResizeModeValue {
    private ResizeModeValue() {
        // Prevent instantiation
    }

    /** Use group's setting */
    public static final int USE_GROUP_SETTING = 0;
    /** Reposition only. */
    public static final int REPOSITION_ONLY = 1;
    /** Scale with group. */
    public static final int SCALE_WITH_GROUP = 2;
    /** Undefined. */
    public static final int UNDEFINED = ShareConst.INT_DEFAULT;
}
