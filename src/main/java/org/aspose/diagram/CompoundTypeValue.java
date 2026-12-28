package org.aspose.diagram;

/**
 * Represents style of drawing lines.
 */
public final class CompoundTypeValue {
    // Prevent instantiation
    private CompoundTypeValue() {
    }

    // Single line (of width lineWidth)
    public static final int SINGLE = 0;
    // Three lines, thin, thick, thin
    public static final int THICK_BETWEEN_THIN = 1;
    // Double lines, one thin, one thick
    public static final int THIN_THICK = 2;
    // Double lines, one thick, one thin
    public static final int THICK_THIN = 3;
    // Double lines of equal width
    public static final int THIN_THIN = 4;
    // Undefined.
    public static final int UNDEFINED = ShareConst.INT_DEFAULT;
}
