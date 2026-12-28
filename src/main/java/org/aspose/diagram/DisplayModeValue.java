package org.aspose.diagram;

/**
 * When it is contained in a Group element, the DisplayMode element specifies how a group shape and its members are displayed.
 * When it is contained in a SmartTagDef element, the DisplayMode element determines whether the smart tag appears when the user pauses the mouse over the tag, when the shape is selected, or all the time.
 */
public final class DisplayModeValue {
    // Prevent instantiation
    private DisplayModeValue() {
    }

    public static final int HIDES_SHAPE_TEXT = 0; // Hides the group shape and text.
    public static final int DISPLAYS_SHAPE_BEHIND_MEMBER_SHAPES = 1; // Displays the group shape behind member shapes.
    public static final int DISPLAYS_SHAPE_FRONT_MEMBER_SHAPES = 2; // Displays the group shape in front of member shapes.
    public static final int UNDEFINED = ShareConst.INT_DEFAULT; // Undefined.
}
