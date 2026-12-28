package org.aspose.diagram;

/**
 * Contains elements that specify the settings of the page's rulers and grid.
 */
public class RulerGrid {

    // Private fields
    private int m_Del = ShareConst.BOOL_DEFAULT;
    private Node m_Node;
    private RulerDensity m_XRulerDensity = new RulerDensity(RulerDensityValue.UNDEFINED);
    private RulerDensity m_YRulerDensity = new RulerDensity(RulerDensityValue.UNDEFINED);
    private DoubleValue m_XRulerOrigin = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_YRulerOrigin = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private GridDensity m_XGridDensity = new GridDensity(GridDensityValue.UNDEFINED);
    private GridDensity m_YGridDensity = new GridDensity(GridDensityValue.UNDEFINED);
    private DoubleValue m_XGridSpacing = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_YGridSpacing = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_XGridOrigin = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_YGridOrigin = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);

    RulerGrid(Node parent) {
        m_Node = new RulerGridNode(this, parent);
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return DGConst.RulerGridConst.RULER_GRID;
    }

    /** Is default state of object */
    boolean isDefault() {
        return m_Del == ShareConst.BOOL_DEFAULT &&
               m_XRulerDensity.isDefault() &&
               m_YRulerDensity.isDefault() &&
               m_XRulerOrigin.isDefault() &&
               m_YRulerOrigin.isDefault() &&
               m_XGridDensity.isDefault() &&
               m_YGridDensity.isDefault() &&
               m_XGridSpacing.isDefault() &&
               m_YGridSpacing.isDefault() &&
               m_XGridOrigin.isDefault() &&
               m_YGridOrigin.isDefault();
    }

    /**
     * A flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     *
     * @return a flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     */
    public int getDel() {
        return m_Del;
    }

    /**
     * Sets the flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     *
     * @param value the new flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     */
    public void setDel(int value) {
        m_Del = value;
    }


    /**
     * Specifies the horizontal subdivisions on the ruler for the page.
     *
     * @return the horizontal subdivisions on the ruler for the page.
     */
    public RulerDensity getXRulerDensity() {
        return m_XRulerDensity;
    }

    /**
     * Specifies the vertical subdivisions on the ruler for the page.
     *
     * @return the vertical subdivisions on the ruler for the page.
     */
    public RulerDensity getYRulerDensity() {
        return m_YRulerDensity;
    }

    /**
     * Specifies the zero point on the x-axis (horizontal) ruler for the page.
     *
     * @return the zero point on the x-axis (horizontal) ruler for the page.
     */
    public DoubleValue getXRulerOrigin() {
        return m_XRulerOrigin;
    }

    /**
     * Specifies the zero point on the y-axis (vertical) ruler for the page.
     *
     * @return the zero point on the y-axis (vertical) ruler for the page.
     */
    public GridDensity getXGridDensity() {
        return m_XGridDensity;
    }

    /**
     * Specifies the type of vertical grid to use for a page.
     *
     * @return the type of vertical grid to use for a page.
     */
    public GridDensity getYGridDensity() {
        return m_YGridDensity;
    }

    /**
     * Specifies the distance between horizontal lines in a fixed grid (that is, a RulerGrid element where the XGridDensity element is set to 0).
     *
     * @return the distance between horizontal lines in a fixed grid (that is, a RulerGrid element where the XGridDensity element is set to 0).
     */
    public DoubleValue getXGridSpacing() {
        return m_XGridSpacing;
    }

    /**
     * Specifies the distance between vertical lines in a fixed grid (that is, a RulerGrid element where the YGridDensity element is set to 0).
     *
     * @return the distance between vertical lines in a fixed grid (that is, a RulerGrid element where the YGridDensity element is set to 0).
     */
    public DoubleValue getYGridSpacing() {
        return m_YGridSpacing;
    }

    /**
     * Specifies the horizontal coordinate of the grid origin for a page.
     *
     * @return the horizontal coordinate of the grid origin for a page.
     */
    public DoubleValue getXGridOrigin() {
        return m_XGridOrigin;
    }

    /**
     * Specifies the vertical origin of the grid on the page.
     *
     * @return the vertical origin of the grid on the page.
     */
    public DoubleValue getYGridOrigin() {
        return m_YGridOrigin;
    }

    /**
     * Specifies the zero point on the y-axis (vertical) ruler for the page.
     *
     * @return the zero point on the y-axis (vertical) ruler for the page.
     */
    public DoubleValue getYRulerOrigin() {
        return m_YRulerOrigin;
    }

    
    /**
     * Nested class RulerGridNode.
     */
    static class RulerGridNode extends Node {
        private RulerGrid m_obj;

        RulerGridNode(RulerGrid obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        RulerGridNode(RulerGrid obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }
    }
}
