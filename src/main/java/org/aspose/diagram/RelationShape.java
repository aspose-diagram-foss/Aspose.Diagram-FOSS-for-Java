package org.aspose.diagram;

/**
 * Contains elements that define a shape and relationflag.
 */
public class RelationShape {
    private Shape m_shape;
    private int m_flag;

    /**
     * Gets or sets the shape.
     *
     * @return the Shape instance
     */
    public Shape getShape() {
        return m_shape;
    }

    /**
     * Sets the shape.
     *
     * @param shape the new shape.
     */
    public void setShape(Shape shape) {
        this.m_shape = shape;
    }

    /**
     * Gets or sets flag.
     *
     * @return the flag value
     */
    public int getFlag() {
        return m_flag;
    }

    /**
     * Sets the flag.
     *
     * @param flag the new flag.
     */
    public void setFlag(int flag) {
        this.m_flag = flag;
    }
}
