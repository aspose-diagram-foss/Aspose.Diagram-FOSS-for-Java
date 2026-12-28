package org.aspose.diagram;

/**
 */
class FillProps {
    // Private fields
    private Node m_Node;
    private int m_Pattern = ShareConst.IntDefault;
    private int m_IX = ShareConst.IntDefault;

    // Public constructor
    FillProps(Node parent) {
        m_Node = new FillPropsNode(this, parent);
    }

    int getPattern() {
        return m_Pattern;
    }

    void setPattern(int value) {
        m_Pattern = value;
    }

    int getIX() {
        return m_IX;
    }

    void setIX(int value) {
        m_IX = value;
    }

    boolean isDefault() {
        return (m_Pattern == ShareConst.IntDefault) && (m_IX == ShareConst.IntDefault);
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return VsdxConst.Themes.FILL_PROPS;
    }

    /**
     */
    static class FillPropsNode extends Node {
        // Private field
        private FillProps m_obj;

        FillPropsNode(FillProps obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        FillPropsNode(FillProps obj) {
            this(obj, null);
        }

        // Override of IsDefault property
        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }

        // Override of GetInternalPath method
        @Override
        protected String getInternalPath() {
            return super.getInternalPath() + String.format(ShareConst.Index, m_obj.getIX());
        }
    }
}
