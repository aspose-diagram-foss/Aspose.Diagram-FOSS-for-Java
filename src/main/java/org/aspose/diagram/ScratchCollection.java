package org.aspose.diagram;

/**
 * Scratch collection.
 */
public class ScratchCollection extends Collection<Scratch> {
    private Node m_parent;

    ScratchCollection(Node parent) {
        this.m_parent = parent;
    }

    /**
     * Add the Scratch object in the collection.
     *
     * @param item the Scratch to add
     * @return the index at which the item was added
     */
    public int add(Scratch item) {
        item.getNode().setParent(this.m_parent);
        this.getInnerList().add(item);
        int index = this.getInnerList().size() - 1;
        return index;
    }

    /**
     * Remove the Scratch object from the collection.
     *
     * @param item the Scratch to remove
     */
    public void remove(Scratch item) {
        this.getInnerList().remove(item);
    }

    /**
     * Gets the element at the specified ID.
     */
    Scratch getScratch(int IX) {
        Scratch ret = null;
        if (this.isExist(IX)) {
            ret = this.get(IX);
        }
        return ret;
    }
}
