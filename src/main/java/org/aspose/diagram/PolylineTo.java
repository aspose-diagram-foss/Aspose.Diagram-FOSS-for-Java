package org.aspose.diagram;

/**
 * Contains x- and y-coordinates of the last point of a polyline and a polyline formula.
 * The coordinates are specified in the X and Y elements, and the formula is specified in the A element.
 */
public class PolylineTo extends Coordinate {
    // Private fields
    private int m_Del = ShareConst.BOOL_DEFAULT;
    private int m_IX = ShareConst.INT_DEFAULT;
    private Node m_Node;
    private DoubleValue m_X = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_Y = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private StrValue m_A = new StrValue(ShareConst.EMPTY);

    /**
     * Creates an instance of the PolylineTo class.
     */
    public PolylineTo() {
        this.m_Node = new PolylineToNode(this);
    }

    PolylineTo(Node parent) {
        this.m_Node = new PolylineToNode(this, parent);
    }

    /**
     * Is have formula of object
     */
    boolean isHaveFormula() {
        return (m_X.getUfe().getF().length() > 0 && !m_X.getUfe().getF().equals(BinConst.INH))
                || (m_Y.getUfe().getF().length() > 0 && !m_Y.getUfe().getF().equals(BinConst.INH))
                || (m_A.getUfe().getF().length() > 0 && !m_A.getUfe().getF().equals(BinConst.INH));
    }

    @Override
    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return DGConst.GeomConst.POLYLINE_TO;
    }

    /**
     * Is default state of object
     */
    boolean isDefault() {
        return m_Del == ShareConst.BOOL_DEFAULT &&
               m_IX == ShareConst.INT_DEFAULT &&
               m_X.isDefault() &&
               m_Y.isDefault() &&
               m_A.isDefault();
    }

    /**
     * The zero-based index of the element within its parent element.
     *
     * @return the zero-based index of the element within its parent element.
     */
    @Override
    public int getIX() {
        return m_IX;
    }

    /**
     * Sets the zero-based index of the element within its parent element.
     *
     * @param value the new zero-based index of the element within its parent element.
     */
    @Override
    public void setIX(int value) {
        m_IX = value;
    }

    /**
     * A flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     *
     * @return a flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     */
    @Override
    public int getDel() {
        return m_Del;
    }

    /**
     * Sets the flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     *
     * @param value the new flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     */
    @Override
    public void setDel(int value) {
        m_Del = value;
    }

    /**
     * The x-coordinate of the ending vertex of a polyline.
     *
     * @return the x-coordinate of the ending vertex of a polyline.
     */
    public DoubleValue getX() {
        return m_X;
    }

    /**
     * Sets the x-coordinate of the ending vertex of a polyline.
     *
     * @param value the new x-coordinate of the ending vertex of a polyline.
     */
    public void setX(DoubleValue value) {
        m_X = value;
    }

    /**
     * The y-coordinate of the ending vertex of a polyline.
     *
     * @return the y-coordinate of the ending vertex of a polyline.
     */
    public DoubleValue getY() {
        return m_Y;
    }

    /**
     * Sets the y-coordinate of the ending vertex of a polyline.
     *
     * @param value the new y-coordinate of the ending vertex of a polyline.
     */
    public void setY(DoubleValue value) {
        m_Y = value;
    }

    /**
     * The polyline formula.
     *
     * @return the polyline formula.
     */
    public StrValue getA() {
        return m_A;
    }

    /**
     * Sets the polyline formula.
     *
     * @param value the new polyline formula.
     */
    public void setA(StrValue value) {
        m_A = value;
    }

    // ------------------------------------------------------------------------
    // Nested class
    // ------------------------------------------------------------------------
    static class PolylineToNode extends Node {
        private PolylineTo m_obj;

        PolylineToNode(PolylineTo obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        PolylineToNode(PolylineTo obj) {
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
