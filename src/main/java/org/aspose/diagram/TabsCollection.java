package org.aspose.diagram;

/**
 * Contains a collection of TabCollection elements
 */
public class TabsCollection extends Collection<TabCollection> {
    // Private fields
    private Node m_parent;

    TabsCollection(Node parent) {
        this.m_parent = parent;
    }

    /**
     * Add the Tab object in the collection.
     *
     * @param item the TabCollection to add
     * @return the index at which the item was added
     */
    public int add(TabCollection item) {
        if (item != null) {
            item.getNode().setParent(this.m_parent);
        }
        getInnerList().add(item);
        int index = getCount() - 1;
        return index;
    }

    /**
     * Remove the Tab object from the collection.
     *
     * @param item the TabCollection to remove
     */
    public void remove(TabCollection item) {
        getInnerList().remove(item);
    }

    /**
     * Gets the element at the specified index.
     *
     * @param IX the index
     * @return the TabCollection at the index, or null if not found
     */
    TabCollection getTabCollection(int IX) {
        TabCollection ret = null;
        if (isExist(IX)) {
            ret = get(IX);
        }
        return ret;
    }

    /**
     * Gets the element with the specified IX.
     *
     * @param IX the IX value to search for
     * @return the matching TabCollection, or null if not found
     */
    TabCollection getTabsByIX(int IX) {
        TabCollection ret = null;
        for (TabCollection itemTabs : getInnerList()) {
            if (itemTabs.getIX() == IX) {
                ret = itemTabs;
                break;
            }
        }
        return ret;
    }

}
