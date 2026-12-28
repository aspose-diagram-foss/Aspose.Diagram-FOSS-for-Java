package org.aspose.diagram;

/**
 * Contains x- and y-coordinates for a RelQuadBezTo's points.
 */
public class RelQuadBezTo extends Coordinate {
    // Private fields
    private int m_Del = ShareConst.BOOL_DEFAULT;
    private int m_IX = ShareConst.INT_DEFAULT;
    private Node m_Node;
    private DoubleValue m_X = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_Y = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_A = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_B = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);

    /**
     * Creates an instance of {@link RelQuadBezTo} class.
     */
    public RelQuadBezTo() {
        this.m_Node = new RelQuadBezToNode(this);
    }

    /** Contains x- and y-coordinates for a RelQuadBezTo's points. */
    RelQuadBezTo(Node parent) {
        this.m_Node = new RelQuadBezToNode(this, parent);
    }


    /**
     * Gets the associated {@link Node}.
     */
    @Override
    Node getNode() {
        return m_Node;
    }

    /**
     * Gets the node name constant.
     */
    String getNodeName() {
        return DGConst.GeomConst.REL_QUAD_BEZ_TO;
    }

    /** Is default state of object. */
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
        this.m_X = value;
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
        this.m_Y = value;
    }

    /**
     * The x-coordinate of the control point in relative coordinates.
     *
     * @return the x-coordinate of the control point in relative coordinates.
     */
    public DoubleValue getA() {
        return m_A;
    }

    /**
     * Sets the x-coordinate of the control point in relative coordinates.
     *
     * @param value the new x-coordinate of the control point in relative coordinates.
     */
    public void setA(DoubleValue value) {
        this.m_A = value;
    }

    /**
     * The y-coordinate of the control point in relative coordinates.
     *
     * @return the y-coordinate of the control point in relative coordinates.
     */
    public DoubleValue getB() {
        return m_B;
    }

    /**
     * Sets the y-coordinate of the control point in relative coordinates.
     *
     * @param value the new y-coordinate of the control point in relative coordinates.
     */
    public void setB(DoubleValue value) {
        this.m_B = value;
    }

    /** Is have formula of object. */
    boolean isHaveFormula() {
        return (m_X.getUfe().getF().length() > 0 && !m_X.getUfe().getF().equals(BinConst.INH)) ||
               (m_Y.getUfe().getF().length() > 0 && !m_Y.getUfe().getF().equals(BinConst.INH)) ||
               (m_A.getUfe().getF().length() > 0 && !m_A.getUfe().getF().equals(BinConst.INH)) ||
               (m_B.getUfe().getF().length() > 0 && !m_B.getUfe().getF().equals(BinConst.INH));
    }


    /** Node class for {@link RelQuadBezTo}. */
    static class RelQuadBezToNode extends Node {
        private RelQuadBezTo m_obj;

        /**
         * Constructor with parent node.
         */
        RelQuadBezToNode(RelQuadBezTo obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        /**
         * Constructor without parent node.
         */
        RelQuadBezToNode(RelQuadBezTo obj) {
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
