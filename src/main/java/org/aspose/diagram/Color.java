package org.aspose.diagram;

/**
 * Compatibility class for Aspose.Drawing.Color (System.Drawing.Color compatible).
 * Extends java.awt.Color so it can be used anywhere a java.awt.Color is expected.
 * The single-int constructor and fromArgb(int) use the .NET ARGB layout.
 */
public class Color extends java.awt.Color {

    public static final Color EMPTY = new Color(0, 0, 0, 0);
    public static final Color Empty = EMPTY;
    public static final Color Transparent = new Color(0, 0, 0, 0);
    public static final Color Black = new Color(0, 0, 0, 255);
    public static final Color White = new Color(255, 255, 255, 255);

    public Color() {
        super(0, 0, 0, 0);
    }

    public Color(int r, int g, int b) {
        super(r, g, b);
    }

    public Color(int r, int g, int b, int a) {
        super(r, g, b, a);
    }

    /**
     * Constructs from a .NET ARGB value (0xAARRGGBB).
     *
     * @param argb the .NET ARGB value (0xAARRGGBB)
     */
    public Color(int argb) {
        super((argb >> 16) & 0xFF, (argb >> 8) & 0xFF, argb & 0xFF, (argb >>> 24) & 0xFF);
    }

    /**
     * The red component of the color.
     *
     * @return the red component of the color.
     */
    public int getR() {
        return getRed();
    }

    /**
     * The green component of the color.
     *
     * @return the green component of the color.
     */
    public int getG() {
        return getGreen();
    }

    /**
     * The blue component of the color.
     *
     * @return the blue component of the color.
     */
    public int getB() {
        return getBlue();
    }

    /**
     * The alpha component of the color.
     *
     * @return the alpha component of the color.
     */
    public int getA() {
        return getAlpha();
    }

    /**
     * Returns the .NET ARGB value (0xAARRGGBB).
     *
     * @return the .NET ARGB value (0xAARRGGBB).
     */
    public int toArgb() {
        return (getAlpha() << 24) | (getRed() << 16) | (getGreen() << 8) | getBlue();
    }

    public static Color fromArgb(int argb) {
        return new Color(argb);
    }

    public static Color fromArgb(int alpha, int rgb) {
        return new Color((rgb >> 16) & 0xFF, (rgb >> 8) & 0xFF, rgb & 0xFF, alpha);
    }

    public static Color fromArgb(int alpha, int red, int green, int blue) {
        return new Color(red, green, blue, alpha);
    }

    /**
     * Creates a color from a base color with a new alpha value.
     *
     * @param alpha the alpha component
     * @param baseColor the base color
     * @return the new color.
     */
    public static Color fromArgb(int alpha, java.awt.Color baseColor) {
        return new Color(baseColor.getRed(), baseColor.getGreen(), baseColor.getBlue(), alpha);
    }

    public static Color fromArgb(int red, int green, int blue) {
        return new Color(red, green, blue);
    }
}
