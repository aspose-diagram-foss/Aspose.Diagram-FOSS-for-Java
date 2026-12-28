package org.aspose.diagram;

import org.aspose.diagram.Color;

/**
 * Specifies properties used to format a text run.
 */
class FontProps {
    private Node m_Node;
    private int m_Style;
    private SchemeColor m_schemeClr;
    private Color m_rgbClr;
    private int m_IX;

    /**
     * Constructs a FontProps instance.
     */
    FontProps(Node parent) {
        this.m_Node = new FontPropsNode(this, parent);
        this.m_schemeClr = new SchemeColor(getNode());
    }

    SchemeColor getSchemeColor() {
        return m_schemeClr;
    }

    Color getRgbClr() {
        return m_rgbClr;
    }

    void setRgbClr(Color value) {
        this.m_rgbClr = value;
    }

    int getStyle() {
        return m_Style;
    }

    void setStyle(int value) {
        this.m_Style = value;
    }

    int getIX() {
        return m_IX;
    }

    void setIX(int value) {
        this.m_IX = value;
    }

    /** Is default state of object */
    boolean isDefault() {
        return false;
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return VsdxConst.Themes.FONT_PROPS;
    }

    /**
     * Nested class FontPropsNode.
     */
    static class FontPropsNode extends Node {
        private FontProps m_obj;

        FontPropsNode(FontProps obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        FontPropsNode(FontProps obj) {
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
