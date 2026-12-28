package org.aspose.diagram;

/**
 * Contains elements specifying the x- and y-coordinates of the ellipse's center point and two points on the ellipse.
 */
public class Ellipse extends Coordinate {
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
     * Creates an instance of the {@code Ellipse} class.
     */
    public Ellipse() {
        this.m_Node = new EllipseNode(this);
    }

    Ellipse(Node parent) {
        this.m_Node = new EllipseNode(this, parent);
    }

    @Override
    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return DGConst.GeomConst.ELLIPSE;
    }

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
     * The x-coordinate of the center of the ellipse.
     *
     * @return the x-coordinate of the center of the ellipse.
     */
    public DoubleValue getX() {
        return m_X;
    }

    /**
     * Sets the x-coordinate of the center of the ellipse.
     *
     * @param value the new x-coordinate of the center of the ellipse.
     */
    public void setX(DoubleValue value) {
        m_X = value;
    }

    /**
     * The y-coordinate of the center of the ellipse.
     *
     * @return the y-coordinate of the center of the ellipse.
     */
    public DoubleValue getY() {
        return m_Y;
    }

    /**
     * Sets the y-coordinate of the center of the ellipse.
     *
     * @param value the new y-coordinate of the center of the ellipse.
     */
    public void setY(DoubleValue value) {
        m_Y = value;
    }

    /**
     * An x-coordinate of a point on the ellipse paired with the y-coordinate represented by the B element.
     *
     * @return an x-coordinate of a point on the ellipse paired with the y-coordinate represented by the B element.
     */
    public DoubleValue getA() {
        return m_A;
    }

    /**
     * Sets the x-coordinate of a point on the ellipse paired with the y-coordinate represented by the B element.
     *
     * @param value the new x-coordinate of a point on the ellipse paired with the y-coordinate represented by the B element.
     */
    public void setA(DoubleValue value) {
        m_A = value;
    }

    /**
     * A y-coordinate of a point on an ellipse paired with an x-coordinate represented by the A element.
     *
     * @return a y-coordinate of a point on an ellipse paired with an x-coordinate represented by the A element.
     */
    public DoubleValue getB() {
        return m_B;
    }

    /**
     * Sets the y-coordinate of a point on an ellipse paired with an x-coordinate represented by the A element.
     *
     * @param value the new y-coordinate of a point on an ellipse paired with an x-coordinate represented by the A element.
     */
    public void setB(DoubleValue value) {
        m_B = value;
    }

    /**
     * An x-coordinate of a point on the ellipse paired with y-coordinate represented by the D element.
     *
     * @return an x-coordinate of a point on the ellipse paired with y-coordinate represented by the D element.
     */
    public DoubleValue getC() {
        return m_C;
    }

    /**
     * Sets the x-coordinate of a point on the ellipse paired with y-coordinate represented by the D element.
     *
     * @param value the new x-coordinate of a point on the ellipse paired with y-coordinate represented by the D element.
     */
    public void setC(DoubleValue value) {
        m_C = value;
    }

    /**
     * A y-coordinate of a point on the ellipse paired with x-coordinate represented by the C element.
     *
     * @return a y-coordinate of a point on the ellipse paired with x-coordinate represented by the C element.
     */
    public DoubleValue getD() {
        return m_D;
    }

    /**
     * Sets the y-coordinate of a point on the ellipse paired with x-coordinate represented by the C element.
     *
     * @param value the new y-coordinate of a point on the ellipse paired with x-coordinate represented by the C element.
     */
    public void setD(DoubleValue value) {
        m_D = value;
    }

    boolean isHaveFormula() {
        return (m_X.getUfe().getF().length() > 0 && !m_X.getUfe().getF().equals(BinConst.INH)) ||
               (m_Y.getUfe().getF().length() > 0 && !m_Y.getUfe().getF().equals(BinConst.INH)) ||
               (m_A.getUfe().getF().length() > 0 && !m_A.getUfe().getF().equals(BinConst.INH)) ||
               (m_B.getUfe().getF().length() > 0 && !m_B.getUfe().getF().equals(BinConst.INH)) ||
               (m_C.getUfe().getF().length() > 0 && !m_C.getUfe().getF().equals(BinConst.INH)) ||
               (m_D.getUfe().getF().length() > 0 && !m_D.getUfe().getF().equals(BinConst.INH));
    }

    /**
     * Internal class representing the node for an ellipse.
     */
    static class EllipseNode extends Node {
        // Private fields
        private Ellipse m_obj;

        EllipseNode(Ellipse obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        EllipseNode(Ellipse obj) {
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
