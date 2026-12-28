package org.aspose.diagram;

/**
 * DisplayMode element determines whether the smart tag appears when the user pauses the mouse over the tag, when the shape is selected, or all the time.
 */
public final class DisplayModeSmartTagDefValue {
    private DisplayModeSmartTagDefValue() {
        // Prevent instantiation
    }

    public static final int MOUSE_IS_PAUSED = 0; // Hides the group shape and text.
    public static final int SHAPE_IS_SELECTED = 1; // Displays the group shape behind member shapes.
    public static final int ALL_TIME = 2; // Displays the group shape in front of member shapes.
    public static final int UNDEFINED = ShareConst.INT_DEFAULT; // Undefined.
}
