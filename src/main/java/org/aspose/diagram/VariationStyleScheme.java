package org.aspose.diagram;

/**
 * Specifies a style scheme list of a dynamic theme variant.
 */
class VariationStyleScheme {
    static final int FILLIDX = 0;
    static final int LINEIDX = 1;
    static final int EFFECTIDX = 2;
    static final int FONTIDX = 3;

    // Private fields
    private Node m_Node;
    private int m_IX;
    private int m_Embellishment;
    private VarStyleCollection m_VarStyles;

    /**
     */
    VariationStyleScheme(Node parent) {
        this.m_Node = new VariationStyleSchemeNode(this, parent);
        this.m_VarStyles = new VarStyleCollection(getNode());
    }


    int getIX() {
        return m_IX;
    }

    void setIX(int value) {
        this.m_IX = value;
    }

    int getEmbellishment() {
        return m_Embellishment;
    }

    void setEmbellishment(int value) {
        this.m_Embellishment = value;
    }

    VarStyleCollection getVarStyles() {
        return m_VarStyles;
    }

    int getMatrix(int matrixIndex, int type) {
        if (matrixIndex >= 100 && matrixIndex <= 103) {
            matrixIndex -= 100;
        } else {
            matrixIndex = 0;
        }

        switch (type) {
            case FILLIDX:
                return getVarStyles().get(matrixIndex).getFillIdx();
            case EFFECTIDX:
                return getVarStyles().get(matrixIndex).getEffectIdx();
            case FONTIDX:
                return getVarStyles().get(matrixIndex).getFontIdx();
            case LINEIDX:
                return getVarStyles().get(matrixIndex).getLineIdx();
            default:
                return 1;
        }
    }


    boolean isDefault() {
        return false;
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return VsdxConst.Themes.VARIATION_STYLE_SCHEME;
    }

    /**
     */
    static class VariationStyleSchemeNode extends Node {
        // Private fields
        private VariationStyleScheme m_obj;

        /**
         */
        VariationStyleSchemeNode(VariationStyleScheme obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        /**
         */
        VariationStyleSchemeNode(VariationStyleScheme obj) {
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
