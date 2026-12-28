package org.aspose.diagram;

/**
 * Stores the relationships between shapes.
 */
public final class RelationFlag {
    private RelationFlag() {
        // Prevent instantiation
    }

    /** Shapes that are members of this container. */
    public static final int MEMBERS_OF_CONTAINER_SHAPES = 1;
    /** Shapes that are members of this list. */
    public static final int MEMBERS_OF_LIST_SHAPES = 2;
    /** Callouts that are associated with this shape. */
    public static final int ASSOCIATED_WITH_CALLOUTS = 3;
    /** Containers that this shape is a member of. */
    public static final int MEMBER_OF_CONTAINERS = 4;
    /** List that this list item is a member of */
    public static final int MEMBER_OF_LIST = 5;
    /** Shape associated with this callout */
    public static final int SHAPE_ASSOCIATED_WITH_CALLOUT = 6;
    /** Container on the left boundary edge of which this shape sits */
    public static final int LEFT_BOUNDARY_EDGE = 7;
    /** Container on the right boundary edge of which this shape sits */
    public static final int RIGHT_BOUNDARY_EDGE = 8;
    /** Container on the top boundary edge of which this shape sits */
    public static final int TOP_BOUNDARY_EDGE = 9;
    /** Container on the bottom boundary edge of which this shape sits */
    public static final int BOTTOM_BOUNDARY_EDGE = 10;
    /** List that this list overlaps */
    public static final int LIST_OVERLAPS = 11;
    /** Undefined. */
    public static final int UNDEFINED = ShareConst.INT_DEFAULT;
}
