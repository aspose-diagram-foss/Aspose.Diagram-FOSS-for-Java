package org.aspose.diagram;

/**
 * This element specifies a solid color fill. The shape is filled entirely with the specified color.
 */
class PattFill extends FillStyle {
    // Private fields
    private Node m_Node;
    private SchemeColor m_fgClr_SchemeColor;
    private SchemeColor m_bgClr_SchemeColor;
    private Color m_fgClr_Color;
    private Color m_bgClr_Color;
    private int m_prst;

    // Public constructor
    PattFill(Node parent) {
        this.m_Node = new PattFillNode(this, parent);
        this.m_fgClr_SchemeColor = new SchemeColor(getNode());
        this.m_bgClr_SchemeColor = new SchemeColor(getNode());
    }

    // Public properties
    SchemeColor getFgClr_SchemeColor() {
        return m_fgClr_SchemeColor;
    }

    SchemeColor getBgClr_SchemeColor() {
        return m_bgClr_SchemeColor;
    }

    Color getFgClr_Color() {
        return m_fgClr_Color;
    }

    void setFgClr_Color(Color value) {
        this.m_fgClr_Color = value;
    }

    Color getBgClr_Color() {
        return m_bgClr_Color;
    }

    void setBgClr_Color(Color value) {
        this.m_bgClr_Color = value;
    }

    int getPrst() {
        return m_prst;
    }

    void setPrst(int value) {
        this.m_prst = value;
    }

    boolean isDefault() {
        return false;
    }

    @Override
    Node getNode() {
        return m_Node;
    }

    @Override
    String getNodeName() {
        return VsdxConst.Themes.PATT_FILL;
    }

    // Nested class
    static class PattFillNode extends Node {
        private PattFill m_obj;

        PattFillNode(PattFill obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        PattFillNode(PattFill obj) {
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
