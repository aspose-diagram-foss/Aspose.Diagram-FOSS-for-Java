package org.aspose.diagram;

/**
 * This attribute is only meaningful if the foreign data is a raster-based foreign object, such as a DIB, JPG, PNG, TIFF, or GIF file. The value indicates the type of compression applied to the file.
 */
public final class CompressionType {
    private CompressionType() {
        // Prevent instantiation
    }

    // No compression (the default).
    public static final int NO = 0;
    // JPEG compression.
    public static final int JPEG = 1;
    // GIF compression.
    public static final int GIF = 2;
    // TIFF compression.
    public static final int TIFF = 3;
    // PNG compression.
    public static final int PNG = 4;
    // Undefined.
    public static final int UNDEFINED = ShareConst.INT_DEFAULT;
}
