package org.aspose.diagram;

/**
 * Compatibility class for Aspose.Drawing.PointF (a struct in .NET).
 */
public class PointF {
    public float x;
    public float y;

    public PointF() {
        this(0.0f, 0.0f);
    }

    public PointF(float x, float y) {
        this.x = x;
        this.y = y;
    }

    /**
     * The X coordinate.
     *
     * @return the X coordinate.
     */
    public float getX() {
        return x;
    }

    /**
     * The Y coordinate.
     *
     * @return the Y coordinate.
     */
    public float getY() {
        return y;
    }

    /**
     * Sets the X coordinate.
     *
     * @param x the new X coordinate.
     */
    public void setX(float x) {
        this.x = x;
    }

    /**
     * Sets the Y coordinate.
     *
     * @param y the new Y coordinate.
     */
    public void setY(float y) {
        this.y = y;
    }
}
