package org.aspose.diagram;

/**
 * Contains x- and y-coordinates for a spline's control point and a spline's knot,
 * represented by the X, Y, and A elements, respectively.
 */
public class SplineKnot extends Coordinate {
    // Private fields
    private int m_Del = ShareConst.BOOL_DEFAULT;
    private int m_IX = ShareConst.INT_DEFAULT;
    private Node m_Node;
    private DoubleValue m_X = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_Y = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_A = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);

    /**
     * Creates an instance of the SplineKnot class.
     */
    public SplineKnot() {
        this.m_Node = new SplineKnotNode(this);
    }

    /**
     * Contains x- and y-coordinates for a spline's control point and a spline's knot, represented by the X, Y, and A elements, respectively.
     */
    SplineKnot(Node parent) {
        this.m_Node = new SplineKnotNode(this, parent);
    }

    @Override
    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return DGConst.GeomConst.SPLINE_KNOT;
    }

    /**
     * Is default state of object.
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
     * The x-coordinate of a control point.
     *
     * @return the x-coordinate of a control point.
     */
    public DoubleValue getX() {
        return m_X;
    }

    /**
     * Sets the x-coordinate of a control point.
     *
     * @param value the new x-coordinate of a control point.
     */
    public void setX(DoubleValue value) {
        m_X = value;
    }

    /**
     * The y-coordinate of a control point.
     *
     * @return the y-coordinate of a control point.
     */
    public DoubleValue getY() {
        return m_Y;
    }

    /**
     * Sets the y-coordinate of a control point.
     *
     * @param value the new y-coordinate of a control point.
     */
    public void setY(DoubleValue value) {
        m_Y = value;
    }

    /**
     * One of the spline's knots (other than the last one or the first two).
     *
     * @return one of the spline's knots (other than the last one or the first two).
     */
    public DoubleValue getA() {
        return m_A;
    }

    /**
     * Sets the a.
     *
     * @param value the new a.
     */
    public void setA(DoubleValue value) {
        m_A = value;
    }

    /**
     * Is have formula of object
     */
    boolean isHaveFormula() {
        return (m_X.getUfe().getF().length() > 0 && !m_X.getUfe().getF().equals(BinConst.INH)) &&
               (m_Y.getUfe().getF().length() > 0 && !m_Y.getUfe().getF().equals(BinConst.INH)) &&
               (m_A.getUfe().getF().length() > 0 && !m_A.getUfe().getF().equals(BinConst.INH));
    }

    /**
     * Nested class representing the node for a spline knot.
     */
    static class SplineKnotNode extends Node {
        private SplineKnot m_obj;

        SplineKnotNode(SplineKnot obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        SplineKnotNode(SplineKnot obj) {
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
