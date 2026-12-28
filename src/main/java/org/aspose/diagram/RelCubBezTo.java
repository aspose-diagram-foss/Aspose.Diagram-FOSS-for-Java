package org.aspose.diagram;

/**
 * Contains x- and y-coordinates for a RelCubBezTo's points.
 */
public class RelCubBezTo extends Coordinate {
    // Private fields
    private int m_Del = ShareConst.BOOL_DEFAULT;
    private int m_IX = ShareConst.INT_DEFAULT;
    private Node m_Node;
    private DoubleValue m_X = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_Y = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_A = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_B = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_C = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_D = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);

    /**
     * Creates an instance of RelCubBezTo class.
     */
    public RelCubBezTo() {
        this.m_Node = new RelCubBezToNode(this);
    }

    /**
     * Internal constructor used by the library.
     */
    RelCubBezTo(Node parent) {
        this.m_Node = new RelCubBezToNode(this, parent);
    }



    @Override
    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return DGConst.GeomConst.REL_CUB_BEZ_TO;
    }

    /** Is default state of object. */
    boolean isDefault() {
        return m_Del == ShareConst.BOOL_DEFAULT &&
               m_IX == ShareConst.INT_DEFAULT &&
               m_X.isDefault() &&
               m_Y.isDefault() &&
               m_A.isDefault() &&
               m_B.isDefault() &&
               m_C.isDefault() &&
               m_D.isDefault();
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
     * The x-coordinate of the endpoint in relative coordinates.
     *
     * @return the x-coordinate of the endpoint in relative coordinates.
     */
    public DoubleValue getX() {
        return m_X;
    }

    /**
     * Sets the x-coordinate of the endpoint in relative coordinates.
     *
     * @param value the new x-coordinate of the endpoint in relative coordinates.
     */
    public void setX(DoubleValue value) {
        m_X = value;
    }

    /**
     * The y-coordinate of the endpoint in relative coordinates.
     *
     * @return the y-coordinate of the endpoint in relative coordinates.
     */
    public DoubleValue getY() {
        return m_Y;
    }

    /**
     * Sets the y-coordinate of the endpoint in relative coordinates.
     *
     * @param value the new y-coordinate of the endpoint in relative coordinates.
     */
    public void setY(DoubleValue value) {
        m_Y = value;
    }

    /**
     * The x-coordinate of the control point at the beginning of the curve in relative coordinates.
     *
     * @return the x-coordinate of the control point at the beginning of the curve in relative coordinates.
     */
    public DoubleValue getA() {
        return m_A;
    }

    /**
     * Sets the x-coordinate of the control point at the beginning of the curve in relative coordinates.
     *
     * @param value the new x-coordinate of the control point at the beginning of the curve in relative coordinates.
     */
    public void setA(DoubleValue value) {
        m_A = value;
    }

    /**
     * The y-coordinate of the control point at the beginning of the curve in relative coordinates.
     *
     * @return the y-coordinate of the control point at the beginning of the curve in relative coordinates.
     */
    public DoubleValue getB() {
        return m_B;
    }

    /**
     * Sets the y-coordinate of the control point at the beginning of the curve in relative coordinates.
     *
     * @param value the new y-coordinate of the control point at the beginning of the curve in relative coordinates.
     */
    public void setB(DoubleValue value) {
        m_B = value;
    }

    /**
     * The x-coordinate of the control point at the end of the curve in relative coordinates.
     *
     * @return the x-coordinate of the control point at the end of the curve in relative coordinates.
     */
    public DoubleValue getC() {
        return m_C;
    }

    /**
     * Sets the x-coordinate of the control point at the end of the curve in relative coordinates.
     *
     * @param value the new x-coordinate of the control point at the end of the curve in relative coordinates.
     */
    public void setC(DoubleValue value) {
        m_C = value;
    }

    /**
     * The y-coordinate of the control point at the end of the curve in relative coordinates.
     *
     * @return the y-coordinate of the control point at the end of the curve in relative coordinates.
     */
    public DoubleValue getD() {
        return m_D;
    }

    /**
     * Sets the y-coordinate of the control point at the end of the curve in relative coordinates.
     *
     * @param value the new y-coordinate of the control point at the end of the curve in relative coordinates.
     */
    public void setD(DoubleValue value) {
        m_D = value;
    }

    /** Is have formula of object. */
    boolean isHaveFormula() {
        return (m_X.getUfe().getF().length() > 0 && !m_X.getUfe().getF().equals(BinConst.INH)) ||
               (m_Y.getUfe().getF().length() > 0 && !m_Y.getUfe().getF().equals(BinConst.INH)) ||
               (m_A.getUfe().getF().length() > 0 && !m_A.getUfe().getF().equals(BinConst.INH)) ||
               (m_B.getUfe().getF().length() > 0 && !m_B.getUfe().getF().equals(BinConst.INH)) ||
               (m_C.getUfe().getF().length() > 0 && !m_C.getUfe().getF().equals(BinConst.INH)) ||
               (m_D.getUfe().getF().length() > 0 && !m_D.getUfe().getF().equals(BinConst.INH));
    }


    static class RelCubBezToNode extends Node {
        private RelCubBezTo m_obj;

        RelCubBezToNode(RelCubBezTo obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        RelCubBezToNode(RelCubBezTo obj) {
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
