package org.aspose.diagram;

/**
 * ConnectionABCD collection.
 */
public class ConnectionABCDCollection extends Collection<ConnectionABCD> {
    // Private fields
    private Node m_parent;

    /**
     * ConnectionABCD collection.
     */
    ConnectionABCDCollection(Node parent) {
        this.m_parent = parent;
    }

    /**
     * Add the ConnectionABCD object in the collection.
     *
     * @param item the ConnectionABCD to add
     * @return the index at which the item was added
     */
    public int add(ConnectionABCD item) {
        if (item != null) {
            item.getNode().setParent(this.m_parent);
        }
        this.getInnerList().add(item);
        int index = this.getInnerList().size() - 1;
        return index;
    }

    /**
     * Remove the ConnectionABCD object from the collection.
     *
     * @param item the ConnectionABCD to remove
     */
    public void remove(ConnectionABCD item) {
        this.getInnerList().remove(item);
    }

}
