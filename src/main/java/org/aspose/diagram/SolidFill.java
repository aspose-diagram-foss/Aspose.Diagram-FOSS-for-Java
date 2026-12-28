package org.aspose.diagram;

import org.aspose.diagram.Color;

/**
 * This element specifies a solid color fill. The shape is filled entirely with the specified color.
 */
class SolidFill extends FillStyle {
    // Private fields
    private Node m_Node;
    private SchemeColor m_schemeClr;
    private Color m_rgbClr;

    // Public constructor
    SolidFill(Node parent) {
        this.m_Node = new SolidFillNode(this, parent);
        this.m_schemeClr = new SchemeColor(getNode());
    }

    SchemeColor getSchemeColor() {
        return this.m_schemeClr;
    }

    Color getRgbClr() {
        return this.m_rgbClr;
    }

    void setRgbClr(Color value) {
        this.m_rgbClr = value;
    }

    /**
     * Is default state of object
     */
    boolean isDefault() {
        return false;
    }

    @Override
    Node getNode() {
        return this.m_Node;
    }

    @Override
    String getNodeName() {
        return VsdxConst.Themes.SOLID_FILL;
    }

    /**
     * Nested class representing the node for SolidFill.
     */
    static class SolidFillNode extends Node {
        private SolidFill m_obj;

        // Public constructors
        SolidFillNode(SolidFill obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        SolidFillNode(SolidFill obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }

        @Override
        protected String getInternalPath() {
            return super.getInternalPath() + String.format(ShareConst.Index, m_obj.getIX());
        }
    }
}
