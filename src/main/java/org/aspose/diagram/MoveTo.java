package org.aspose.diagram;

/**
 * Contains the x- and y-coordinates of the first vertex of a shape, or contains the x- and y-coordinates of the first vertex after a break in a path.
 */
public class MoveTo extends Coordinate {
    // Private fields
    private int m_Del = ShareConst.BOOL_DEFAULT;
    private int m_IX = ShareConst.INT_DEFAULT;
    private Node m_Node;
    private DoubleValue m_X = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_Y = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);

    // Public constructors

    /**
     * Creates an instance of the {@code MoveTo} class.
     */
    public MoveTo() {
        this.m_Node = new MoveToNode(this);
    }


    MoveTo(Node parent) {
        this.m_Node = new MoveToNode(this, parent);
    }


    /**
     * Indicates whether the object has a formula.
     */
    boolean isHaveFormula() {
        // Note: UnitFormulaErr is assumed to expose a getF() method returning a String.
        return (m_X.getUfe().getF().length() > 0 && !m_X.getUfe().getF().equals(BinConst.INH))
                || (m_Y.getUfe().getF().length() > 0 && !m_Y.getUfe().getF().equals(BinConst.INH));
    }


    @Override
    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return DGConst.GeomConst.MOVE_TO;
    }

    /**
     * Indicates whether the object is in its default state.
     */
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
     * X element represents the x-coordinate of the first vertex of a path. If the MoveTo element appears between two elements, the X element represents the x-coordinate of the first vertex after the break in the path.
     *
     * @return x element represents the x-coordinate of the first vertex of a path. If the MoveTo element appears between two elements, the X element represents the x-coordinate of the first vertex after the break in the path.
     */
    public DoubleValue getX() {
        return m_X;
    }

    /**
     * Sets the x.
     *
     * @param value the new x.
     */
    public void setX(DoubleValue value) {
        m_X = value;
    }

    /**
     * Y element represents the y-coordinate of the first vertex of a path. If the MoveTo element appears between two elements, the Y element represents the y-coordinate of the first vertex after the break in the path.
     *
     * @return y element represents the y-coordinate of the first vertex of a path. If the MoveTo element appears between two elements, the Y element represents the y-coordinate of the first vertex after the break in the path.
     */
    public DoubleValue getY() {
        return m_Y;
    }

    /**
     * Sets the y.
     *
     * @param value the new y.
     */
    public void setY(DoubleValue value) {
        m_Y = value;
    }


    static class MoveToNode extends Node {
        // Private fields
        private MoveTo m_obj;


        MoveToNode(MoveTo obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        MoveToNode(MoveTo obj) {
            this(obj, null);
        }

        // Public overridden property

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }

        // Protected overridden method

        @Override
        protected String getInternalPath() {
            return super.getInternalPath() + String.format(ShareConst.INDEX, m_obj.getIX());
        }
    }
}
