package org.aspose.diagram;

/**
 * This element specifies a gs (GradientStop) in the gradFill.
 */
class Gs {

    // Private fields
    private int m_IX;
    private Node m_Node;
    private SchemeColor m_schemeClr;
    private Color m_rgbClr;
    private int m_pos;

    /**
     * Constructor.
     *
     * @param parent parent node
     */
    Gs(Node parent) {
        this.m_Node = new GsNode(this, parent);
        this.m_schemeClr = new SchemeColor(getNode());
    }

    // Public properties

    /**
     * Gets the SchemeColor.
     *
     * @return the scheme color
     */
    SchemeColor getSchemeColor() {
        return m_schemeClr;
    }

    /**
     * Gets the RGB color.
     *
     * @return the RGB color
     */
    Color getRgbClr() {
        return m_rgbClr;
    }

    /**
     * Sets the RGB color.
     *
     * @param value the RGB color
     */
    void setRgbClr(Color value) {
        this.m_rgbClr = value;
    }

    /**
     * Gets the position.
     *
     * @return the position
     */
    int getPos() {
        return m_pos;
    }

    /**
     * Sets the position.
     *
     * @param value the position
     */
    void setPos(int value) {
        this.m_pos = value;
    }

    /** Is default state of object */
    boolean isDefault() {
        return false;
    }

    /**
     * Gets the IX value.
     *
     * @return the IX value
     */
    int getIX() {
        return m_IX;
    }

    /**
     * Sets the IX value.
     *
     * @param value the IX value
     */
    void setIX(int value) {
        this.m_IX = value;
    }

    /**
     * Gets the associated Node.
     *
     * @return the node
     */
    Node getNode() {
        return m_Node;
    }

    /**
     * Gets the node name constant.
     *
     * @return the node name
     */
    String getNodeName() {
        return VsdxConst.Themes.GS;
    }

    /**
     * Nested class representing a Gs node.
     */
    static class GsNode extends Node {

        // Private fields
        private Gs m_obj;

        /**
         * Constructor with parent node.
         *
         * @param obj    the owning Gs instance
         * @param parent parent node
         */
        GsNode(Gs obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        /**
         * Constructor without parent node.
         *
         * @param obj the owning Gs instance
         */
        GsNode(Gs obj) {
            this(obj, null);
        }

        /**
         * Indicates whether this node is in its default state.
         *
         * @return the default state of the owning Gs object
         */
        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }

        /**
         * Gets the internal path for this node.
         *
         * @return the internal path string
         */
        @Override
        protected String getInternalPath() {
            return super.getInternalPath() + String.format(ShareConst.Index, m_obj.getIX());
        }
    }
}
