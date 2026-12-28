package org.aspose.diagram;

/**
 * Specifies how the user selects a group shape and its members.
 */
public final class SelectModeValue {
    private SelectModeValue() {
        // Prevent instantiation
    }

    /** Select the group shape only. */
    public static final int GROUP_SHAPE_ONLY = 0;
    /** Select the group shape first. */
    public static final int GROUP_SHAPE_FIRST = 1;
    /** Select the members of the group first. */
    public static final int MEMBERS_GROUP_FIRST = 2;
    /** Undefined. */
    public static final int UNDEFINED = ShareConst.INT_DEFAULT;
}
