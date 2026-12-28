package org.aspose.diagram;

class VariationStyleSchemeLst extends Collection<VariationStyleScheme> {
    // Private fields
    private Node m_Node;

    // Constructors
    VariationStyleSchemeLst(Node parent) {
        this.m_Node = new VariationStyleSchemeLstNode(this, parent);
    }

    Node getNode() {
        return this.m_Node;
    }

    String getNodeName() {
        return VsdxConst.Themes.VARIATION_STYLE_SCHEME_LST;
    }

    int add(VariationStyleScheme varScheme) {
        varScheme.getNode().setParent(getNode());

        getInnerList().add(varScheme);

        int index = getInnerList().size() - 1;
        return index;
    }

    void remove(VariationStyleScheme varScheme) {
    	getInnerList().remove(varScheme);
    }

    VariationStyleScheme getVariationStyleSchemeByIX(int IX) {
        for (VariationStyleScheme itemVarScheme : getInnerList()) {
            if (itemVarScheme.getIX() == IX) {
                return itemVarScheme;
            }
        }
        return null;
    }

    
    static class VariationStyleSchemeLstNode extends Node {
        // Private fields
        private VariationStyleSchemeLst m_obj;

        // Constructors
        VariationStyleSchemeLstNode(VariationStyleSchemeLst obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        VariationStyleSchemeLstNode(VariationStyleSchemeLst obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return this.m_obj.isDefault();
        }
    }
}
