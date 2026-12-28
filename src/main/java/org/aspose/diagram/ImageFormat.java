package org.aspose.diagram;

/**
 * Compatibility class for System.Drawing.Imaging.ImageFormat (subset).
 */
class ImageFormat {

    private final String mName;

    private ImageFormat(String name) {
        mName = name;
    }

    public static final ImageFormat Jpeg = new ImageFormat("Jpeg");
    public static final ImageFormat Png = new ImageFormat("Png");
    public static final ImageFormat Emf = new ImageFormat("Emf");
    public static final ImageFormat Wmf = new ImageFormat("Wmf");
    public static final ImageFormat Bmp = new ImageFormat("Bmp");
    public static final ImageFormat Gif = new ImageFormat("Gif");

    @Override
    public boolean equals(Object obj) {
        return obj instanceof ImageFormat && ((ImageFormat) obj).mName.equals(mName);
    }

    @Override
    public int hashCode() {
        return mName.hashCode();
    }

    @Override
    public String toString() {
        return mName;
    }
}
