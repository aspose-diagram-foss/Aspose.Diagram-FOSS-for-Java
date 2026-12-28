package org.aspose.diagram;

/**
 */
class VarStyle {
    // Private fields
    private Node m_Node;
    private int m_IX = ShareConst.IntDefault_;
    private int m_fillIdx = ShareConst.IntDefault_;
    private int m_lineIdx = ShareConst.IntDefault_;
    private int m_effectIdx = ShareConst.IntDefault_;
    private int m_fontIdx = ShareConst.IntDefault_;

    // Public constructor
    VarStyle(Node parent) {
        m_Node = new VarStyleNode(this, parent);
    }

    int getIX() {
        return m_IX;
    }

    void setIX(int value) {
        m_IX = value;
    }

    int getFillIdx() {
        return m_fillIdx;
    }

    void setFillIdx(int value) {
        m_fillIdx = value;
    }

    int getLineIdx() {
        return m_lineIdx;
    }

    void setLineIdx(int value) {
        m_lineIdx = value;
    }

    int getEffectIdx() {
        return m_effectIdx;
    }

    void setEffectIdx(int value) {
        m_effectIdx = value;
    }

    int getFontIdx() {
        return m_fontIdx;
    }

    void setFontIdx(int value) {
        m_fontIdx = value;
    }

    boolean isDefault() {
        return m_IX == ShareConst.IntDefault_
                && m_fillIdx == ShareConst.IntDefault_
                && m_lineIdx == ShareConst.IntDefault_
                && m_effectIdx == ShareConst.IntDefault_
                && m_fontIdx == ShareConst.IntDefault_;
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return VsdxConst.Themes.VAR_STYLE;
    }

    /**
     */
    static class VarStyleNode extends Node {
        // Private field
        private VarStyle m_obj;

        // Public constructors
        VarStyleNode(VarStyle obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        VarStyleNode(VarStyle obj) {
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
