package org.aspose.diagram;

/**
 * Contains x- and y-coordinates of the begin point and end point of a 1-D shape.
 * This element appears for 1-D shapes only.
 */
public class XForm1D implements Cloneable {

    // Private fields
    private int m_Del = ShareConst.BOOL_DEFAULT;
    private Node m_Node;
    private DoubleValue m_BeginX = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_BeginY = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_EndX = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_EndY = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);

    XForm1D(Node parent) {
        m_Node = new XForm1DNode(this, parent);
    }


    /** Gets the underlying Node. */
    Node getNode() {
        return m_Node;
    }

    /** Gets the node name constant for this element. */
    String getNodeName() {
        return DGConst.XForm1DConst.X_FORM1_D;
    }

    /** Indicates whether the object is in its default state. */
    boolean isDefault() {
        return m_Del == ShareConst.BOOL_DEFAULT &&
               m_BeginX.isDefault() &&
               m_BeginY.isDefault() &&
               m_EndX.isDefault() &&
               m_EndY.isDefault();
    }

    /**
     * A flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     *
     * @return a flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     */
    public int getDel() {
        return m_Del;
    }

    /**
     * Sets the flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     *
     * @param value the new flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     */
    public void setDel(int value) {
        m_Del = value;
    }

    /**
     * Gets or sets the X coordinate of the begin point.
     *
     * @return the X coordinate of the begin point.
     */
    public DoubleValue getBeginX() {
        return m_BeginX;
    }

    /**
     * Sets the X coordinate of the begin point.
     *
     * @param value the new X coordinate of the begin point.
     */
    public void setBeginX(DoubleValue value) {
        m_BeginX = value;
    }

    /**
     * Gets or sets the Y coordinate of the begin point.
     *
     * @return the Y coordinate of the begin point.
     */
    public DoubleValue getBeginY() {
        return m_BeginY;
    }

    /**
     * Sets the Y coordinate of the begin point.
     *
     * @param value the new Y coordinate of the begin point.
     */
    public void setBeginY(DoubleValue value) {
        m_BeginY = value;
    }

    /**
     * Gets or sets the X coordinate of the end point.
     *
     * @return the X coordinate of the end point.
     */
    public DoubleValue getEndX() {
        return m_EndX;
    }

    /**
     * Sets the X coordinate of the end point.
     *
     * @param value the new X coordinate of the end point.
     */
    public void setEndX(DoubleValue value) {
        m_EndX = value;
    }

    /**
     * Gets or sets the Y coordinate of the end point.
     *
     * @return the Y coordinate of the end point.
     */
    public DoubleValue getEndY() {
        return m_EndY;
    }

    /**
     * Sets the Y coordinate of the end point.
     *
     * @param value the new Y coordinate of the end point.
     */
    public void setEndY(DoubleValue value) {
        m_EndY = value;
    }



    /**
     * Creates a deep copy of this instance.
     */
    @Override
    public Object clone() {
        try {
            XForm1D copy = (XForm1D) super.clone(); // shallow copy
            CloneHelper.createDeepCopy(copy);        // deep copy of referenced objects
            return copy;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }


    /**
     * Internal node representation for XForm1D.
     */
    static class XForm1DNode extends Node {
        private XForm1D m_obj;

        /** Constructs a node with a parent. */
        XForm1DNode(XForm1D obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        /** Constructs a node without a parent. */
        XForm1DNode(XForm1D obj) {
            this(obj, null);
        }

        /** Indicates whether this node is in its default state. */
        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }
    }
}
