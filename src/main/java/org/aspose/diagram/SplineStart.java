package org.aspose.diagram;

/**
 * Contains x- and y-coordinates for a spline's second control point, its second knot,
 * its first knot, the last knot, and the degree of the spline. This information is
 * contained in the X, Y, A, B, C, and D elements, respectively.
 */
public class SplineStart extends Coordinate {

    // Private fields
    private int m_Del = ShareConst.BOOL_DEFAULT;
    private int m_IX = ShareConst.INT_DEFAULT;
    private Node m_Node;
    private DoubleValue m_X = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_Y = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_A = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_B = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_C = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private IntValue m_D = new IntValue(ShareConst.INT_DEFAULT, MeasureConst.UNDEFINED);

    /**
     * Creates an instance of {@link SplineStart} class.
     */
    public SplineStart() {
        this.m_Node = new SplineStartNode(this);
    }

    /**
     */
    SplineStart(Node parent) {
        this.m_Node = new SplineStartNode(this, parent);
    }


    /**
     * Gets the node associated with this spline start.
     */
    @Override
    Node getNode() {
        return m_Node;
    }

    /**
     * Gets the name of the node element.
     */
    String getNodeName() {
        return DGConst.GeomConst.SPLINE_START;
    }

    /**
     * Indicates whether the object has any formula defined.
     */
    boolean isHaveFormula() {
        return (m_X.getUfe().getF().length() > 0 && !m_X.getUfe().getF().equals(BinConst.INH))
                || (m_Y.getUfe().getF().length() > 0 && !m_Y.getUfe().getF().equals(BinConst.INH))
                || (m_A.getUfe().getF().length() > 0 && !m_A.getUfe().getF().equals(BinConst.INH))
                || (m_B.getUfe().getF().length() > 0 && !m_B.getUfe().getF().equals(BinConst.INH))
                || (m_C.getUfe().getF().length() > 0 && !m_C.getUfe().getF().equals(BinConst.INH))
                || (m_D.getUfe().getF().length() > 0 && !m_D.getUfe().getF().equals(BinConst.INH));
    }

    /**
     * Indicates whether the object is in its default state.
     */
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
     * Gets the zero‑based index of the element within its parent element.
     *
     * @return the zero‑based index of the element within its parent element.
     */
    @Override
    public int getIX() {
        return m_IX;
    }

    /**
     * Sets the zero‑based index of the element within its parent element.
     *
     * @param value the new zero‑based index of the element within its parent element.
     */
    @Override
    public void setIX(int value) {
        m_IX = value;
    }

    /**
     * Gets the deletion flag (1 indicates deleted locally).
     *
     * @return the deletion flag (1 indicates deleted locally).
     */
    @Override
    public int getDel() {
        return m_Del;
    }

    /**
     * Sets the deletion flag.
     *
     * @param value the new deletion flag (1 indicates deleted locally).
     */
    @Override
    public void setDel(int value) {
        m_Del = value;
    }


    /**
     * The x-coordinate of a spline's second control point.
     *
     * @return the x-coordinate of a spline's second control point.
     */
    public DoubleValue getX() {
        return m_X;
    }

    /**
     * Sets the x-coordinate of a spline's second control point.
     *
     * @param value the new x-coordinate of a spline's second control point.
     */
    public void setX(DoubleValue value) {
        m_X = value;
    }

    /**
     * The y-coordinate of a spline's second control point.
     *
     * @return the y-coordinate of a spline's second control point.
     */
    public DoubleValue getY() {
        return m_Y;
    }

    /**
     * Sets the y-coordinate of a spline's second control point.
     *
     * @param value the new y-coordinate of a spline's second control point.
     */
    public void setY(DoubleValue value) {
        m_Y = value;
    }

    /**
     * The second knot of the spline.
     *
     * @return the second knot of the spline.
     */
    public DoubleValue getA() {
        return m_A;
    }

    /**
     * Sets the second knot of the spline.
     *
     * @param value the new second knot of the spline.
     */
    public void setA(DoubleValue value) {
        m_A = value;
    }

    /**
     * The first knot of a spline.
     *
     * @return the first knot of a spline.
     */
    public DoubleValue getB() {
        return m_B;
    }

    /**
     * Sets the first knot of a spline.
     *
     * @param value the new first knot of a spline.
     */
    public void setB(DoubleValue value) {
        m_B = value;
    }

    /**
     * The last knot of the spline.
     *
     * @return the last knot of the spline.
     */
    public DoubleValue getC() {
        return m_C;
    }

    /**
     * Sets the last knot of the spline.
     *
     * @param value the new last knot of the spline.
     */
    public void setC(DoubleValue value) {
        m_C = value;
    }

    /**
     * The degree of the spline (an integer from 1 to 25).
     *
     * @return the degree of the spline (an integer from 1 to 25).
     */
    public IntValue getD() {
        return m_D;
    }

    /**
     * Sets the degree of the spline (an integer from 1 to 25).
     *
     * @param value the new degree of the spline (an integer from 1 to 25).
     */
    public void setD(IntValue value) {
        m_D = value;
    }


    /**
     * Internal node class for {@link SplineStart}.
     */
    static class SplineStartNode extends Node {
        private SplineStart m_obj;

        /**
         * Constructor with parent node.
         */
        SplineStartNode(SplineStart obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        /**
         * Constructor without parent node.
         */
        SplineStartNode(SplineStart obj) {
            this(obj, null);
        }

        /**
         * Indicates whether this node is in its default state.
         */
        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }

        /**
         * Builds the internal path for this node.
         */
        @Override
        protected String getInternalPath() {
            return super.getInternalPath() + String.format(ShareConst.INDEX, m_obj.getIX());
        }
    }
}
