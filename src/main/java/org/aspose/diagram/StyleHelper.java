package org.aspose.diagram;

/**
 * Class that provides getting drawing objects.
 */
class StyleHelper {

    private static ColorEntryCollection defaultColors;

    static {
        defaultColors = new ColorEntryCollection(null);
        DiagramMaker.setColors(defaultColors);
    }

    /**
     * Get hex color from rgb color.
     *
     * @param rgbcolor the RGB color string, e.g., "RGB(255,0,0)"
     * @return the hexadecimal color string, e.g., "#FF0000"
     */
    static String getHexColorFromRGB(String rgbcolor) {
        String[] splitRGB = rgbcolor.replace("(", "")
                                    .replace(")", "")
                                    .replace("RGB", "")
                                    .split(",");
        if (splitRGB.length == 3) {
            Color myColor = Color.fromArgb(
                    Integer.parseInt(splitRGB[0]),
                    Integer.parseInt(splitRGB[1]),
                    Integer.parseInt(splitRGB[2]));
            String hex = PalFormatter.intToStrX2(myColor.getR())
                    + PalFormatter.intToStrX2(myColor.getG())
                    + PalFormatter.intToStrX2(myColor.getB());
            return String.format("#%s", hex);
        }
        return "";
    }
}
