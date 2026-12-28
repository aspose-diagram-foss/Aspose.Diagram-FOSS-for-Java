package org.aspose.diagram;

/**
 * Contains the x- and y-coordinates and bow of a circular arc represented respectively by the X, Y, and A elements.
 */
public class ArcTo extends Coordinate {

    // Private fields
    private int m_Del = ShareConst.BOOL_DEFAULT;
    private int m_IX = ShareConst.INT_DEFAULT;
    private Node m_Node;
    private DoubleValue m_X = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_Y = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_A = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);

    // Public constructors
    /**
     * Creates an instance of the ArcTo class.
     */
    public ArcTo() {
        this.m_Node = new ArcToNode(this);
    }

    /**
     * Contains the x- and y-coordinates and bow of a circular arc represented respectively by the X, Y, and A elements.
     */
    ArcTo(Node parent) {
        this.m_Node = new ArcToNode(this, parent);
    }

    @Override
    Node getNode() {
        return this.m_Node;
    }

    String getNodeName() {
        return DGConst.GeomConst.ARC_TO;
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
        return this.m_IX;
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
        return this.m_Del;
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
     * The x-coordinate of the ending vertex of an arc.
     *
     * @return the x-coordinate of the ending vertex of an arc.
     */
    public DoubleValue getX() {
        return this.m_X;
    }

    /**
     * Sets the x-coordinate of the ending vertex of an arc.
     *
     * @param value the new x-coordinate of the ending vertex of an arc.
     */
    public void setX(DoubleValue value) {
        this.m_X = value;
    }

    /**
     * The y-coordinate of the ending vertex of an arc.
     *
     * @return the y-coordinate of the ending vertex of an arc.
     */
    public DoubleValue getY() {
        return this.m_Y;
    }

    /**
     * Sets the y-coordinate of the ending vertex of an arc.
     *
     * @param value the new y-coordinate of the ending vertex of an arc.
     */
    public void setY(DoubleValue value) {
        this.m_Y = value;
    }

    /**
     * The distance from the arc's midpoint to the midpoint of its chord.
     *
     * @return the distance from the arc's midpoint to the midpoint of its chord.
     */
    public DoubleValue getA() {
        return this.m_A;
    }

    /**
     * Sets the distance from the arc's midpoint to the midpoint of its chord.
     *
     * @param value the new distance from the arc's midpoint to the midpoint of its chord.
     */
    public void setA(DoubleValue value) {
        this.m_A = value;
    }

    /**
     * Is have formula of object.
     */
    boolean isHaveFormula() {
        return (m_X.getUfe().getF().length() > 0 && !m_X.getUfe().getF().equals(BinConst.INH))
                || (m_Y.getUfe().getF().length() > 0 && !m_Y.getUfe().getF().equals(BinConst.INH))
                || (m_A.getUfe().getF().length() > 0 && !m_A.getUfe().getF().equals(BinConst.INH));
    }

    static class ArcToNode extends Node {

        // Private field
        private ArcTo m_obj;

        ArcToNode(ArcTo obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        ArcToNode(ArcTo obj) {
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
