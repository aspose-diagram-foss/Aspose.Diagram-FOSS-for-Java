package org.aspose.diagram;

/**
 * Contains a collection of Tab elements
 */
public class TabCollection extends Collection<Tab> {
    // Private fields
    private int m_Del = ShareConst.BOOL_DEFAULT; 
    private int m_IX = ShareConst.INT_DEFAULT;
    private Node m_Node;
    private int m_CharCount = 0;

    TabCollection(Node parent) {
        m_Node = new TabCollectionNode(this, parent);
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return DGConst.TabsConst.TABS;
    }

    /**
     * Add the Tab object in the collection.
     *
     * @param item Tab to add
     * @return index of the added item
     */
    public int add(Tab item) {
        item.getNode().setParent(getNode());
        this.getInnerList().add(item);
        int index = this.getInnerList().size() - 1;
        return index;
    }

    /**
     * Remove the Tab object from the collection.
     *
     * @param item Tab to remove
     */
    public void remove(Tab item) {
        this.getInnerList().remove(item);
    }

    Tab getTab(int IX) {
        Tab ret = null;
        if (this.isExist(IX)) {
            ret = this.get(IX);
        }
        return ret;
    }

    Tab getTabByIX(int IX) {
        Tab ret = null;
        for (Tab itemTab : this.getInnerList()) {
            if (itemTab.getIX() == IX) {
                ret = itemTab;
                break;
            }
        }
        return ret;
    }

    int getCharCount() {
        return m_CharCount;
    }

    void setCharCount(int value) {
        m_CharCount = value;
    }

    /**
     * A flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     *
     * @return a flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     */
    public int getDel() {
        return m_Del;
    }

    /**
     * Sets the flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     *
     * @param value the new flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     */
    public void setDel(int value) {
        m_Del = value;
    }

    /**
     * The zero-based index of the element within its parent element.
     *
     * @return the zero-based index of the element within its parent element.
     */
    public int getIX() {
        return m_IX;
    }

    /**
     * Sets the zero-based index of the element within its parent element.
     *
     * @param value the new zero-based index of the element within its parent element.
     */
    public void setIX(int value) {
        m_IX = value;
    }

    @Override
    boolean isDefault() {
        return super.isDefault()
                && m_Del == ShareConst.BOOL_DEFAULT
                && m_IX == ShareConst.INT_DEFAULT;
    }

    /**
     * Internal class representing the node for TabCollection.
     */
    static class TabCollectionNode extends Node {
        // Private fields
        private TabCollection m_obj;

        TabCollectionNode(TabCollection obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        TabCollectionNode(TabCollection obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }

        @Override
        protected String getInternalPath() {
            return super.getInternalPath() + String.format(ShareConst.INDEX, m_obj.getIX());
        }
    }
}
