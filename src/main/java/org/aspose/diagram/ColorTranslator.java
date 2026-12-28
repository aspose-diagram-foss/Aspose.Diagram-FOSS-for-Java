package org.aspose.diagram;

/**
 * Compatibility class for System.Drawing.ColorTranslator.
 */
final class ColorTranslator {

    private ColorTranslator() {
        // static utility class - prevent instantiation
    }

    /**
     * Converts an HTML color string ("#RRGGBB", "#AARRGGBB", "#RGB" or a basic color name)
     * to a Color. Returns Color.EMPTY when the string cannot be parsed.
     */
    public static Color fromHtml(String html) {
        if (html == null || html.length() == 0) {
            return Color.EMPTY;
        }
        String s = html.trim();
        if (s.charAt(0) == '#') {
            String hex = s.substring(1);
            if (hex.length() == 3) {
                // Expand the #RGB shorthand.
                StringBuilder sb = new StringBuilder(6);
                for (int i = 0; i < 3; i++) {
                    sb.append(hex.charAt(i)).append(hex.charAt(i));
                }
                hex = sb.toString();
            }
            try {
                int v = (int) Long.parseLong(hex, 16);
                if (hex.length() == 8) {
                    return Color.fromArgb(v);
                }
                return new Color((v >> 16) & 0xFF, (v >> 8) & 0xFF, v & 0xFF);
            } catch (NumberFormatException e) {
                return Color.EMPTY;
            }
        }
        String l = s.toLowerCase();
        switch (l) {
            case "black": return Color.Black;
            case "white": return Color.White;
            case "transparent": return Color.Transparent;
            case "red": return new Color(255, 0, 0);
            case "green": return new Color(0, 128, 0);
            case "blue": return new Color(0, 0, 255);
            case "yellow": return new Color(255, 255, 0);
            case "gray":
            case "grey": return new Color(128, 128, 128);
            case "silver": return new Color(192, 192, 192);
            default: return Color.EMPTY;
        }
    }
}
