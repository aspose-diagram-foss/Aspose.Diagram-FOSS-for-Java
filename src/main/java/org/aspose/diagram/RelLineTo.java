package org.aspose.diagram;

/**
 * Contains x- and y-coordinates of the ending vertex of a straight line segment.
 * These coordinates are contained in the X and Y elements, respectively.
 * Coordinates are specified as relative coordinates.
 */
public class RelLineTo extends Coordinate {

    // Private fields
    private int m_Del = ShareConst.BOOL_DEFAULT;
    private int m_IX = ShareConst.INT_DEFAULT;
    private Node m_Node;
    private DoubleValue m_X = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_Y = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);

    // Public constructors

    /**
     * Creates an instance of the RelLineTo class.
     */
    public RelLineTo() {
        this.m_Node = new RelLineToNode(this);
    }


    /**
     * Internal constructor with parent node.
     */
    RelLineTo(Node parent) {
        this.m_Node = new RelLineToNode(this, parent);
    }


    /**
     * Gets the associated Node.
     */
    @Override
    Node getNode() {
        return m_Node;
    }

    /**
     * Gets the node name.
     */
    String getNodeName() {
        return DGConst.GeomConst.REL_LINE_TO;
    }

    /** Is default state of object. */
    boolean isDefault() {
        return m_Del == ShareConst.BOOL_DEFAULT &&
               m_IX == ShareConst.INT_DEFAULT &&
               m_X.isDefault() &&
               m_Y.isDefault();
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
        this.m_Del = value;
    }

    /**
     * The x-coordinate of the ending vertex of a straight line segment.
     *
     * @return the x-coordinate of the ending vertex of a straight line segment.
     */
    public DoubleValue getX() {
        return m_X;
    }

    /**
     * Sets the x-coordinate of the ending vertex of a straight line segment.
     *
     * @param value the new x-coordinate of the ending vertex of a straight line segment.
     */
    public void setX(DoubleValue value) {
        this.m_X = value;
    }

    /**
     * The y-coordinate of the ending vertex of a straight line segment.
     *
     * @return the y-coordinate of the ending vertex of a straight line segment.
     */
    public DoubleValue getY() {
        return m_Y;
    }

    /**
     * Sets the y-coordinate of the ending vertex of a straight line segment.
     *
     * @param value the new y-coordinate of the ending vertex of a straight line segment.
     */
    public void setY(DoubleValue value) {
        this.m_Y = value;
    }

    /** Is have formula of object. */
    boolean isHaveFormula() {
        return (m_X.getUfe().getF().length() > 0 && !m_X.getUfe().getF().equals(BinConst.INH))
                || (m_Y.getUfe().getF().length() > 0 && !m_Y.getUfe().getF().equals(BinConst.INH));
    }


    /**
     * Node implementation for RelLineTo.
     */
    static class RelLineToNode extends Node {
        private RelLineTo m_obj;

        /**
         * Constructor with parent node.
         */
        RelLineToNode(RelLineTo obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        /**
         * Constructor without parent node.
         */
        RelLineToNode(RelLineTo obj) {
            this(obj, null);
        }

        /**
         * Determines whether the node is in its default state.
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
