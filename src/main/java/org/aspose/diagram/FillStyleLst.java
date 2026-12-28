package org.aspose.diagram;

/**
 * Defines a set of fill styles that are used within a theme.
 */
class FillStyleLst extends Collection<FillStyle> {
    private Node m_Node;
    private boolean isBg;

    FillStyleLst(Node parent) {
        this.m_Node = new FillStyleLstNode(this, parent);
    }

    FillStyleLst(Node parent, boolean isBg) {
        this.isBg = isBg;
        this.m_Node = new FillStyleLstNode(this, parent);
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return isBg ? VsdxConst.Themes.BG_FILL_STYLE_LST : VsdxConst.Themes.FILL_STYLE_LST;
    }

    /**
     * Add the FillStyle object in the collection.
     *
     * @param fill the FillStyle to add
     * @return the index at which the FillStyle was added
     */
    int add(FillStyle fill) {
        fill.getNode().setParent(getNode());

        getInnerList().add(fill);

        int index = getInnerList().size() - 1;
        return index;
    }

    /**
     * Remove the FillStyle object from the collection.
     *
     * @param fill the FillStyle to remove
     */
    void remove(FillStyle fill) {
        getInnerList().remove(fill);
    }

    /**
     * Gets the FillStyle with the specified IX value.
     *
     * @param IX the IX to search for
     * @return the matching FillStyle or null if not found
     */
    FillStyle getFillStyleByIX(int IX) {
        for (Object obj : getInnerList()) {
            FillStyle itemFill = (FillStyle) obj;
            if (itemFill.getIX() == IX) {
                return itemFill;
            }
        }
        return null;
    }

    /**
     * Node implementation for FillStyleLst.
     */
    static class FillStyleLstNode extends Node {
        private FillStyleLst m_obj;

        FillStyleLstNode(FillStyleLst obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        FillStyleLstNode(FillStyleLst obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }
    }
}
