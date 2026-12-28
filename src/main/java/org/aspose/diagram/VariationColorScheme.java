package org.aspose.diagram;

import org.aspose.diagram.Color;

/**
 * Specifies a color scheme list of a dynamic theme variant.
 */
class VariationColorScheme {
    // Private fields
    private Node m_Node;
    private int m_IX;
    private boolean m_monotone = false;
    private Color m_varColor1;
    private Color m_varColor2;
    private Color m_varColor3;
    private Color m_varColor4;
    private Color m_varColor5;
    private Color m_varColor6;
    private Color m_varColor7;

    VariationColorScheme(Node parent) {
        this.m_Node = new VariationColorSchemeNode(this, parent);
    }


    int getIX() {
        return m_IX;
    }

    void setIX(int value) {
        this.m_IX = value;
    }

    Color getVarColor1() {
        return m_varColor1;
    }

    void setVarColor1(Color value) {
        this.m_varColor1 = value;
    }

    Color getVarColor2() {
        return m_varColor2;
    }

    void setVarColor2(Color value) {
        this.m_varColor2 = value;
    }

    Color getVarColor3() {
        return m_varColor3;
    }

    void setVarColor3(Color value) {
        this.m_varColor3 = value;
    }

    Color getVarColor4() {
        return m_varColor4;
    }

    void setVarColor4(Color value) {
        this.m_varColor4 = value;
    }

    Color getVarColor5() {
        return m_varColor5;
    }

    void setVarColor5(Color value) {
        this.m_varColor5 = value;
    }

    Color getVarColor6() {
        return m_varColor6;
    }

    void setVarColor6(Color value) {
        this.m_varColor6 = value;
    }

    Color getVarColor7() {
        return m_varColor7;
    }

    void setVarColor7(Color value) {
        this.m_varColor7 = value;
    }

    boolean isDefault() {
        return m_IX == 0
                && m_varColor1 == null
                && m_varColor2 == null
                && m_varColor3 == null
                && m_varColor4 == null
                && m_varColor5 == null
                && m_varColor6 == null
                && m_varColor7 == null;
    }

    boolean isMonotone() {
        return m_monotone;
    }

    void setMonotone(boolean value) {
        this.m_monotone = value;
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return VsdxConst.Themes.VARIATION_CLR_SCHEME;
    }

    /**
     * Nested class representing the node for this variation color scheme.
     */
    static class VariationColorSchemeNode extends Node {
        // Private fields
        private VariationColorScheme m_obj;


        VariationColorSchemeNode(VariationColorScheme obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        VariationColorSchemeNode(VariationColorScheme obj) {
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
