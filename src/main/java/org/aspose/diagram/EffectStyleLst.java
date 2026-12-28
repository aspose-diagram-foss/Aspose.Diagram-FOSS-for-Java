package org.aspose.diagram;

/**
 * Contains the list of EffectStyle objects.
 */
class EffectStyleLst extends Collection<EffectStyle> {
    // Private fields
    private Node m_Node;

    EffectStyleLst(Node parent) {
        this.m_Node = new EffectStyleLstNode(this, parent);
    }


    /**
     * Gets the associated Node.
     */
    Node getNode() {
        return m_Node;
    }

    /**
     * Gets the node name constant.
     */
    String getNodeName() {
        return VsdxConst.Themes.EFFECT_STYLE_LST;
    }

    // Public methods

    /**
     * Add the EffectStyle object in the collection.
     *
     * @param style the EffectStyle to add
     * @return the index at which the style was added
     */
    int add(EffectStyle style) {
        if (style.getNode() != null) {
            style.getNode().setParent(getNode());
        }
        getInnerList().add(style);
        int index = getInnerList().size() - 1;
        return index;
    }

    /**
     * Remove the EffectStyle object from the collection.
     *
     * @param style the EffectStyle to remove
     */
    void remove(EffectStyle style) {
    	getInnerList().remove(style);
    }

    /**
     * Gets the EffectStyle with the specified IX.
     *
     * @param IX the IX to search for
     * @return the matching EffectStyle or null if not found
     */
    EffectStyle getEffectStyleByIX(int IX) {
        for (EffectStyle itemStyle : getInnerList()) {
            if (itemStyle.getIX() == IX) {
                return itemStyle;
            }
        }
        return null;
    }

    static class EffectStyleLstNode extends Node {
        // Private fields
        private EffectStyleLst m_obj;

        EffectStyleLstNode(EffectStyleLst obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        EffectStyleLstNode(EffectStyleLst obj) {
            this(obj, null);
        }


        /**
         * Indicates whether this node is the default.
         *
         * @return true if default, otherwise false
         */
        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }
    }
}
