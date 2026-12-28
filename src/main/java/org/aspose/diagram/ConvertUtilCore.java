package org.aspose.diagram;

/**
 * Provides helper functions to convert between various measurement units.
 */
class ConvertUtilCore {

    // No public ctor.
    private ConvertUtilCore() {
    }

    /**
     * Converts points to pixels at 96 dpi.
     *
     * @param points the value to convert.
     * @return pixels.
     */
    static double pointToPixel(double points) {
        return pointToPixel(points, ImageUtil.getCurrentResolution());
    }

    /**
     * Converts points to pixels at the specified pixel resolution.
     *
     * @param points     the value to convert.
     * @param resolution the dpi (dots per inch) resolution.
     * @return pixels.
     */
    static double pointToPixel(double points, double resolution) {
        return (points / POINTS_PER_INCH) * resolution;
    }

    

    /**
     * Converts points to inches.
     *
     * @param points the value to convert.
     * @return inches.
     */
    static double pointToInch(double points) {
        return points / POINTS_PER_INCH;
    }

    // Constants
   
    static final double MM_PER_INCH = 25.4;

    static final double POINTS_PER_INCH = 72.0;
    

    static final double FEET_PER_INCH = 12.0;
    
}
