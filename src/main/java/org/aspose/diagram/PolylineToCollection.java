package org.aspose.diagram;

/**
 * PolylineTo collection.
 */
public class PolylineToCollection extends Collection<PolylineTo> {
    // Private fields
    private Node m_parent;

    /**
     * PolylineTo collection.
     *
     * @param parent the parent Node
     */
    PolylineToCollection(Node parent) {
        this.m_parent = parent;
    }

    /**
     * Remove the PolylineTo object from the collection.
     *
     * @param item the PolylineTo item to remove
     */
    void remove(PolylineTo item) {
        getInnerList().remove(item);
    }

    /**
     * Gets the element at the specified index of the element. Index can start from 1.
     *
     * @param IX the IX value to search for
     * @return the matching PolylineTo object, or null if not found
     */
    PolylineTo getPolylineTo(int IX) {
        PolylineTo ret = null;
        for (PolylineTo polylineTo : getInnerList()) {
            if (polylineTo.getIX() == IX) {
                ret = polylineTo;
                break;
            }
        }
        return ret;
    }
}
