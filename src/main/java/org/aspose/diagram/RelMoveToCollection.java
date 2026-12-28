package org.aspose.diagram;

/**
 * RelMoveTo collection.
 */
public class RelMoveToCollection extends Collection<RelMoveTo> {
    // Private fields
    private Node m_parent;

    /**
     * RelMoveTo collection.
     *
     * @param parent the parent node
     */
    RelMoveToCollection(Node parent) {
        this.m_parent = parent;
    }

    /**
     * Remove the RelMoveTo object from the collection.
     *
     * @param item the RelMoveTo item to remove
     */
    void remove(RelMoveTo item) {
        getInnerList().remove(item);
    }

    /**
     * Gets the element at the specified index of the element. Index can start from 1.
     *
     * @param IX the IX value to search for
     * @return the matching RelMoveTo object, or null if not found
     */
    RelMoveTo getRelMoveTo(int IX) {
        RelMoveTo ret = null;
        for (RelMoveTo moveTo : getInnerList()) {
            if (moveTo.getIX() == IX) {
                ret = moveTo;
                break;
            }
        }
        return ret;
    }
}
