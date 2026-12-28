package org.aspose.diagram;

/**
 * Contains the x- and y-coordinates, position of the second to last knot, position of the last weight,
 * position of the first knot, position of the first weight, and the formula for a nonuniform rational B-spline (NURBS).
 * This information is specified in the X, Y, A, B, C, D, and E elements, respectively.
 */
public class NURBSTo extends Coordinate {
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
    private StrValue m_E = new StrValue(ShareConst.EMPTY, MeasureConst.UNDEFINED);

    /**
     * Creates an instance of the NURBSTo class.
     */
    public NURBSTo() {
        this.m_Node = new NURBSToNode(this);
    }

    /**
     * Internal constructor used when a parent node is supplied.
     * (C# internal; package-private in Java)
     */
    NURBSTo(Node parent) {
        this.m_Node = new NURBSToNode(this, parent);
    }

    /**
     * Gets the associated Node.
     */
    @Override
    Node getNode() {
        return m_Node;
    }

    /**
     * Gets the name of the node.
     */
    String getNodeName() {
        return DGConst.GeomConst.NURBS_TO;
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
     * A flag indicating whether the element has been deleted locally.
     * A value of 1 indicates that the element was deleted locally.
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
     * The x-coordinate of the last control point of a nonuniform rational B-spline (NURBS).
     *
     * @return the x-coordinate of the last control point of a nonuniform rational B-spline (NURBS).
     */
    public DoubleValue getX() {
        return m_X;
    }

    /**
     * Sets the x-coordinate of the last control point of a nonuniform rational B-spline (NURBS).
     *
     * @param value the new x-coordinate of the last control point of a nonuniform rational B-spline (NURBS).
     */
    public void setX(DoubleValue value) {
        m_X = value;
    }

    /**
     * The y-coordinate of the last control point of a nonuniform rational B-spline (NURBS).
     *
     * @return the y-coordinate of the last control point of a nonuniform rational B-spline (NURBS).
     */
    public DoubleValue getY() {
        return m_Y;
    }

    /**
     * Sets the y-coordinate of the last control point of a nonuniform rational B-spline (NURBS).
     *
     * @param value the new y-coordinate of the last control point of a nonuniform rational B-spline (NURBS).
     */
    public void setY(DoubleValue value) {
        m_Y = value;
    }

    /**
     * The second-to-last knot of the nonuniform rational B-spline (NURBS).
     *
     * @return the second-to-last knot of the nonuniform rational B-spline (NURBS).
     */
    public DoubleValue getA() {
        return m_A;
    }

    /**
     * Sets the second-to-last knot of the nonuniform rational B-spline (NURBS).
     *
     * @param value the new second-to-last knot of the nonuniform rational B-spline (NURBS).
     */
    public void setA(DoubleValue value) {
        m_A = value;
    }

    /**
     * The last weight of the nonuniform rational B-spline (NURBS).
     *
     * @return the last weight of the nonuniform rational B-spline (NURBS).
     */
    public DoubleValue getB() {
        return m_B;
    }

    /**
     * Sets the last weight of the nonuniform rational B-spline (NURBS).
     *
     * @param value the new last weight of the nonuniform rational B-spline (NURBS).
     */
    public void setB(DoubleValue value) {
        m_B = value;
    }

    /**
     * The first knot of the nonuniform rational B-spline (NURBS).
     *
     * @return the first knot of the nonuniform rational B-spline (NURBS).
     */
    public DoubleValue getC() {
        return m_C;
    }

    /**
     * Sets the first knot of the nonuniform rational B-spline (NURBS).
     *
     * @param value the new first knot of the nonuniform rational B-spline (NURBS).
     */
    public void setC(DoubleValue value) {
        m_C = value;
    }

    /**
     * The first weight of the nonuniform rational B-spline (NURBS).
     *
     * @return the first weight of the nonuniform rational B-spline (NURBS).
     */
    public DoubleValue getD() {
        return m_D;
    }

    /**
     * Sets the first weight of the nonuniform rational B-spline (NURBS).
     *
     * @param value the new first weight of the nonuniform rational B-spline (NURBS).
     */
    public void setD(DoubleValue value) {
        m_D = value;
    }

    /**
     * Contains a nonuniform rational B-spline (NURBS) formula.
     *
     * @return a nonuniform rational B-spline (NURBS) formula.
     */
    public StrValue getE() {
        return m_E;
    }

    /**
     * Sets a nonuniform rational B-spline (NURBS) formula.
     *
     * @param value the new nonuniform rational B-spline (NURBS) formula.
     */
    public void setE(StrValue value) {
        m_E = value;
    }

    /**
     * Indicates whether the object has a formula.
     */
    boolean isHaveFormula() {
        return (m_X.getUfe().getF().length() > 0 && !m_X.getUfe().getF().equals(BinConst.INH)) ||
               (m_Y.getUfe().getF().length() > 0 && !m_Y.getUfe().getF().equals(BinConst.INH)) ||
               (m_A.getUfe().getF().length() > 0 && !m_A.getUfe().getF().equals(BinConst.INH)) ||
               (m_B.getUfe().getF().length() > 0 && !m_B.getUfe().getF().equals(BinConst.INH)) ||
               (m_C.getUfe().getF().length() > 0 && !m_C.getUfe().getF().equals(BinConst.INH)) ||
               (m_D.getUfe().getF().length() > 0 && !m_D.getUfe().getF().equals(BinConst.INH)) ||
               (m_E.getUfe().getF().length() > 0 && !m_E.getUfe().getF().equals(BinConst.INH));
    }

    /**
     * Internal class representing the node for NURBSTo.
     */
    static class NURBSToNode extends Node {
        private NURBSTo m_obj;

        /**
         * Constructs a NURBSToNode with a parent node.
         */
        NURBSToNode(NURBSTo obj, Node parent) {
            super(obj.getNodeName(), parent);
            m_obj = obj;
        }

        /**
         * Constructs a NURBSToNode without a parent.
         */
        NURBSToNode(NURBSTo obj) {
            this(obj, null);
        }

        /**
         * Indicates whether the node is in its default state.
         */
        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }

        /**
         * Gets the internal path for this node.
         */
        @Override
        protected String getInternalPath() {
            return super.getInternalPath() + String.format(ShareConst.INDEX, m_obj.getIX());
        }
    }
}
