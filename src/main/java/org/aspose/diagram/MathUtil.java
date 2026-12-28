package org.aspose.diagram;

/**
 * Provides various mathematical functions missed from the System.Math class.
 */
class MathUtil {
    // Private constructor to prevent instantiation
    private MathUtil() {
    }

    static double degreesToRadians(double degrees) {
        return (Math.PI / 180.0) * degrees;
    }

    static double milimetersToInh(double milimeters) {
        return milimeters / 25.40;
    }
}
