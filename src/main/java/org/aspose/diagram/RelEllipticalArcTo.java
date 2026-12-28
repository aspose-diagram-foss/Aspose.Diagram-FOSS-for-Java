package org.aspose.diagram;

/**
 * Contains elements that specify information about an elliptical arc.
 * Coordinates are specified as relative coordinates.
 */
public class RelEllipticalArcTo extends Coordinate {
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
     * Creates an instance of the RelEllipticalArcTo class.
     */
    public RelEllipticalArcTo() {
        this.m_Node = new RelEllipticalArcToNode(this);
    }

    /**
     * Contains elements that specify information about an elliptical arc.
     * Coordinates are specified as relative coordinates.
     */
    RelEllipticalArcTo(Node parent) {
        this.m_Node = new RelEllipticalArcToNode(this, parent);
    }



    @Override
    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return DGConst.GeomConst.REL_ELLIPTICAL_ARC_TO;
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
     * The x-coordinate of the ending vertex of an elliptical arc.
     *
     * @return the x-coordinate of the ending vertex of an elliptical arc.
     */
    public DoubleValue getX() {
        return m_X;
    }

    /**
     * Sets the x-coordinate of the ending vertex of an elliptical arc.
     *
     * @param value the new x-coordinate of the ending vertex of an elliptical arc.
     */
    public void setX(DoubleValue value) {
        m_X = value;
    }

    /**
     * The y-coordinate of the ending vertex of an elliptical arc.
     *
     * @return the y-coordinate of the ending vertex of an elliptical arc.
     */
    public DoubleValue getY() {
        return m_Y;
    }

    /**
     * Sets the y-coordinate of the ending vertex of an elliptical arc.
     *
     * @param value the new y-coordinate of the ending vertex of an elliptical arc.
     */
    public void setY(DoubleValue value) {
        m_Y = value;
    }

    /**
     * The x-coordinate of the arc's control point. The control point is best located about halfway between the beginning and ending vertices of the arc. Otherwise, the arc may grow to an extreme size in order to pass through the control point, with unpredictable results.
     *
     * @return the x-coordinate of the arc's control point. The control point is best located about halfway between the beginning and ending vertices of the arc. Otherwise, the arc may grow to an extreme size in order to pass through the control point, with unpredictable results.
     */
    public DoubleValue getA() {
        return m_A;
    }

    /**
     * Sets the x-coordinate of the arc's control point. The control point is best located about halfway between the beginning and ending vertices of the arc. Otherwise, the arc may grow to an extreme size in order to pass through the control point, with unpredictable results.
     *
     * @param value the new x-coordinate of the arc's control point. The control point is best located about halfway between the beginning and ending vertices of the arc. Otherwise, the arc may grow to an extreme size in order to pass through the control point, with unpredictable results.
     */
    public void setA(DoubleValue value) {
        m_A = value;
    }

    /**
     * The y-coordinate of an arc's control point.
     *
     * @return the y-coordinate of an arc's control point.
     */
    public DoubleValue getB() {
        return m_B;
    }

    /**
     * Sets the y-coordinate of an arc's control point.
     *
     * @param value the new y-coordinate of an arc's control point.
     */
    public void setB(DoubleValue value) {
        m_B = value;
    }

    /**
     * The angle of an arc's major axis relative to the x-axis of its parent.
     *
     * @return the angle of an arc's major axis relative to the x-axis of its parent.
     */
    public DoubleValue getC() {
        return m_C;
    }

    /**
     * Sets the angle of an arc's major axis relative to the x-axis of its parent.
     *
     * @param value the new angle of an arc's major axis relative to the x-axis of its parent.
     */
    public void setC(DoubleValue value) {
        m_C = value;
    }

    /**
     * The ratio of an arc's major axis to its minor axis. Despite the usual meaning of these words, the major axis does not have to be greater than the minor axis, so this ratio does not have to be greater than 1. Setting this element to a value less than or equal to 0 or greater than 1000 can lead to unpredictable results.
     *
     * @return the ratio of an arc's major axis to its minor axis. Despite the usual meaning of these words, the major axis does not have to be greater than the minor axis, so this ratio does not have to be greater than 1. Setting this element to a value less than or equal to 0 or greater than 1000 can lead to unpredictable results.
     */
    public DoubleValue getD() {
        return m_D;
    }

    /**
     * Sets the ratio of an arc's major axis to its minor axis. Despite the usual meaning of these words, the major axis does not have to be greater than the minor axis, so this ratio does not have to be greater than 1. Setting this element to a value less than or equal to 0 or greater than 1000 can lead to unpredictable results.
     *
     * @param value the new ratio of an arc's major axis to its minor axis. Despite the usual meaning of these words, the major axis does not have to be greater than the minor axis, so this ratio does not have to be greater than 1. Setting this element to a value less than or equal to 0 or greater than 1000 can lead to unpredictable results.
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



    /** Node class for RelEllipticalArcTo. */
    static class RelEllipticalArcToNode extends Node {
        private RelEllipticalArcTo m_obj;

        /**
         * Constructor with parent node.
         */
        RelEllipticalArcToNode(RelEllipticalArcTo obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        /**
         * Constructor without parent node.
         */
        RelEllipticalArcToNode(RelEllipticalArcTo obj) {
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
