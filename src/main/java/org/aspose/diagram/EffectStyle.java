package org.aspose.diagram;

/**
 * This element defines a set of effects and 3D properties that can be applied to an object.
 */
class EffectStyle {
    // Private fields
    private Node m_Node;
    private OuterShdw m_outerShdw;
    private int m_IX;

    // Public constructor
    EffectStyle(Node parent) {
        this.m_Node = new EffectStyleNode(this, parent);
    }

    // Public property OuterShdw
    OuterShdw getOuterShdw() {
        return m_outerShdw;
    }

    void setOuterShdw(OuterShdw value) {
        this.m_outerShdw = value;
    }

    // Public property IX
    int getIX() {
        return m_IX;
    }

    void setIX(int value) {
        this.m_IX = value;
    }

    boolean isDefault() {
        return false;
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return VsdxConst.Themes.EFFECT_STYLE;
    }

    /**
     * Nested class EffectStyleNode.
     */
    static class EffectStyleNode extends Node {
        // Private fields
        private EffectStyle m_obj;

        // Public constructors
        EffectStyleNode(EffectStyle obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        EffectStyleNode(EffectStyle obj) {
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
