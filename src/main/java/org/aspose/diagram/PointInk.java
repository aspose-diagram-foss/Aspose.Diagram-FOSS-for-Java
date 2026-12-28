package org.aspose.diagram;

/**
 * Represents a point in ink space.
 */
class PointInk {
    private double mX;
    private double mY;

    double getX() {
        return mX;
    }

    void setX(double value) {
        mX = value;
    }

    double getY() {
        return mY;
    }

    void setY(double value) {
        mY = value;
    }

    PointInk(double x, double y) {
        setX(x);
        setY(y);
    }
}
