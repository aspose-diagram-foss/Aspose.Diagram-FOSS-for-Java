package org.aspose.diagram;

/**
 * Specifies the objects that shapes glue to when glue is enabled in the document.
 * This class was originally a C# enum with the [Flags] attribute.
 */
public final class GlueSettingsValue {
    // Prevent instantiation
    private GlueSettingsValue() {
    }

    public static final int GLUE_IS_ENABLED = 0;
    public static final int GLUE_TO_GUIDES = 1;
    public static final int GLUE_TO_HANDLES = 2;
    public static final int GLUE_TO_VERTICES = 4;
    public static final int GLUE_TO_CONNECTION_POINTS = 8;
    public static final int GLUE_TO_GEOMETRY = 32;
    public static final int GLUE_IS_DISABLED = 32768;
    public static final int UNDEFINED = ShareConst.INT_DEFAULT;
}
