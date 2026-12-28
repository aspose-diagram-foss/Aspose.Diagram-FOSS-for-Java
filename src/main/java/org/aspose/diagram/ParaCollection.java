package org.aspose.diagram;

/**
 * Para collection.
 */
public class ParaCollection extends Collection<Para> {
    // Private fields
    private Node m_parent;

    ParaCollection(Node parent) {
        this.m_parent = parent;
    }

    // Public methods

    /**
     * Add the Para object in the collection.
     *
     * @param item the Para to add
     * @return the index at which the item was added
     */
    public int add(Para item) {
        if (item != null && item.getNode() != null) {
            item.getNode().setParent(this.m_parent);
        }
        getInnerList().add(item);
        int index = getInnerList().size() - 1;
        return index;
    }

    /**
     * Remove the Para object from the collection.
     *
     * @param item the Para to remove
     */
    public void remove(Para item) {
        getInnerList().remove(item);
    }

    /**
     * Gets the element at the specified index IX. Returns null if the element does not exist.
     *
     * @param IX the index
     * @return the Para at the given index or null
     */
    public Para getPara(int IX) {
        Para ret = null;
        if (isExist(IX)) {
            ret = get(IX);
        }
        return ret;
    }

    /**
     * Gets the element at the specified IX.
     *
     * @param IX the IX value to search for
     * @return the matching Para or null
     */
    Para getParaByIX(int IX) {
        Para ret = null;
        for (Para itemPara : getInnerList()) {
            if (itemPara.getIX() == IX) {
                ret = itemPara;
                break;
            }
        }
        return ret;
    }
}
