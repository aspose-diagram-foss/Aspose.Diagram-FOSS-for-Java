package org.aspose.diagram;

/**
 * Represents the gradient stop.
 */
public class GradientStop implements Cloneable {
    private GradientStopCollection m_stops;
    private int m_IX = ShareConst.INT_DEFAULT;
    private Node m_Node;
    private DoubleValue m_Position = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private ColorValue m_color = new ColorValue(ShareConst.EMPTY, MeasureConst.UNDEFINED);
    private DoubleValue m_Trans = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);

    public GradientStop() {
        this(null);
    }

    GradientStop(Node parent) {
        m_Node = new GradientStopNode(this, parent);
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return DGConst.FillConst.FILL_GRADIENT;
    }

    /**
     * The position of the stop.
     *
     * @return the position of the stop.
     */
    public DoubleValue getPosition() {
        return m_Position;
    }

    /**
     * Sets the position of the stop.
     *
     * @param value the new position of the stop.
     */
    public void setPosition(DoubleValue value) {
        m_Position = value;
    }

    /** The zero-based index of the element within its parent element. */
    int getIX() {
        return m_IX;
    }

    void setIX(int value) {
        m_IX = value;
    }

    /** Is default state of object */
    boolean isDefault() {
        return m_IX == ShareConst.INT_DEFAULT &&
               m_Position.isDefault() &&
               m_color.isDefault() &&
               m_Trans.isDefault();
    }

    /**
     * Gets the color of this gradient stop.
     *
     * @return the color of this gradient stop.
     */
    public ColorValue getColor() {
        return this.m_color;
    }

    /**
     * Sets the color of this gradient stop.
     *
     * @param value the new color of this gradient stop.
     */
    public void setColor(ColorValue value) {
        m_color = value;
    }

    /**
     * Returns or sets the degree of transparency of the area as a value from 0.0 (opaque)
     * through 1.0 (clear).
     *
     * @return or sets the degree of transparency of the area as a value from 0.0 (opaque) through 1.0 (clear).
     */
    public DoubleValue getTransparency() {
        return m_Trans;
    }

    /**
     * Sets the or sets the degree of transparency of the area as a value from 0.0 (opaque) through 1.0 (clear).
     *
     * @param value the new transparency.
     */
    public void setTransparency(DoubleValue value) {
        m_Trans = value;
    }

    /**
     * Creates deep copy of this instance.
     */
    @Override
    public Object clone() {
        try {
            GradientStop copy = (GradientStop) super.clone();
            // Deep copy of referenced objects
            CloneHelper.createDeepCopy(copy);
            return copy;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    static class GradientStopNode extends Node {
        private GradientStop m_obj;

        GradientStopNode(GradientStop obj, Node parent) {
            super(obj.getNodeName(), parent);
            m_obj = obj;
        }

        GradientStopNode(GradientStop obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }

        @Override
        protected String getInternalPath() {
            return super.getInternalPath() + String.format(ShareConst.INDEX, m_obj.getIX());
        }
    }
}
