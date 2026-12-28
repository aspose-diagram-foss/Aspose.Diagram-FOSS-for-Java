package org.aspose.diagram;

/**
 * Specifies whether dynamic (shape-to-shape) glue is allowed when connecting to a shape.
 */
public final class GlueTypeValue {
    // Prevent instantiation
    private GlueTypeValue() {
    }

    /**
     * Default. Allow dynamic glue for the dynamic connector only; otherwise, use static glue.
     */
    public static final int ALLOW_DYNAMIC_GLUE_FOR_DYNAMIC_CONNECTOR = 0;

    /**
     * Allow dynamic glue (obsolete in Microsoft Visio 2002).
     */
    public static final int ALLOW_DYNAMIC_GLUE2002 = 1;

    /**
     * Allow dynamic glue.
     */
    public static final int ALLOW_DYNAMIC_GLUE = 2;

    /**
     * Do not allow dynamic glue.
     */
    public static final int NO_ALLOW_DYNAMIC_GLUE = 4;

    /**
     * Do not allow this 2-D shape to be connected to using dynamic glue.
     */
    public static final int NO_ALLOW_2_D_SHAPE = 8;

    /**
     * Undefined.
     */
    public static final int UNDEFINED = ShareConst.IntDefault;
}
