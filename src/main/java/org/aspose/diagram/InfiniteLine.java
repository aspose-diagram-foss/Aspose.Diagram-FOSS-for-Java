package org.aspose.diagram;

/**
 * Contains elements specifying the x- and y-coordinates of two points on an infinite line.
 * The X and Y elements specify the x- and y-coordinates of the first point,
 * and the A and B elements specify the x- and y-coordinates of the second point.
 */
public class InfiniteLine extends Coordinate {
    // Private fields
    private int m_Del = ShareConst.BOOL_DEFAULT;
    private int m_IX = ShareConst.INT_DEFAULT;
    private Node m_Node;
    private DoubleValue m_X = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_Y = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_A = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_B = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);

    /**
     * Creates an instance of the {@code InfiniteLine} class.
     */
    public InfiniteLine() {
        this.m_Node = new InfiniteLineNode(this);
    }

    /**
     */
    InfiniteLine(Node parent) {
        this.m_Node = new InfiniteLineNode(this, parent);
    }


    @Override
    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return DGConst.GeomConst.INFINITE_LINE;
    }

    boolean isDefault() {
        return m_Del == ShareConst.BOOL_DEFAULT &&
               m_IX == ShareConst.INT_DEFAULT &&
               m_X.isDefault() &&
               m_Y.isDefault() &&
               m_A.isDefault() &&
               m_B.isDefault();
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
        this.m_IX = value;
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
        this.m_Del = value;
    }

    /**
     * An x-coordinate of a point on the infinite line.
     *
     * @return an x-coordinate of a point on the infinite line.
     */
    public DoubleValue getX() {
        return m_X;
    }

    /**
     * Sets the x-coordinate of a point on the infinite line.
     *
     * @param value the new x-coordinate of a point on the infinite line.
     */
    public void setX(DoubleValue value) {
        this.m_X = value;
    }

    /**
     * A y-coordinate of a point on the infinite line.
     *
     * @return a y-coordinate of a point on the infinite line.
     */
    public DoubleValue getY() {
        return m_Y;
    }

    /**
     * Sets the y-coordinate of a point on the infinite line.
     *
     * @param value the new y-coordinate of a point on the infinite line.
     */
    public void setY(DoubleValue value) {
        this.m_Y = value;
    }

    /**
     * An x-coordinate of a point on the infinite line paired with the y-coordinate represented by the B element.
     *
     * @return an x-coordinate of a point on the infinite line paired with the y-coordinate represented by the B element.
     */
    public DoubleValue getA() {
        return m_A;
    }

    /**
     * Sets the x-coordinate of a point on the infinite line paired with the y-coordinate represented by the B element.
     *
     * @param value the new x-coordinate of a point on the infinite line paired with the y-coordinate represented by the B element.
     */
    public void setA(DoubleValue value) {
        this.m_A = value;
    }

    /**
     * A y-coordinate of a point on an infinite line paired with an x-coordinate represented by the A element.
     *
     * @return a y-coordinate of a point on an infinite line paired with an x-coordinate represented by the A element.
     */
    public DoubleValue getB() {
        return m_B;
    }

    /**
     * Sets the y-coordinate of a point on an infinite line paired with an x-coordinate represented by the A element.
     *
     * @param value the new y-coordinate of a point on an infinite line paired with an x-coordinate represented by the A element.
     */
    public void setB(DoubleValue value) {
        this.m_B = value;
    }

    boolean isHaveFormula() {
        return (m_X.getUfe().getF().length() > 0 && !m_X.getUfe().getF().equals(BinConst.INH)) ||
               (m_Y.getUfe().getF().length() > 0 && !m_Y.getUfe().getF().equals(BinConst.INH)) ||
               (m_A.getUfe().getF().length() > 0 && !m_A.getUfe().getF().equals(BinConst.INH)) ||
               (m_B.getUfe().getF().length() > 0 && !m_B.getUfe().getF().equals(BinConst.INH));
    }

    // -------------------------------------------------------------------------
    static class InfiniteLineNode extends Node {
        private InfiniteLine m_obj;

        /**
         */
        InfiniteLineNode(InfiniteLine obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        /**
         */
        InfiniteLineNode(InfiniteLine obj) {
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
