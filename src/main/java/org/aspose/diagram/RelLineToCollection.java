package org.aspose.diagram;

/**
 * RelLineTo collection.
 */
public class RelLineToCollection extends Collection<RelLineTo> {
    // Private fields
    private Node m_parent;

    /** RelLineTo collection. */
    RelLineToCollection(Node parent) {
        this.m_parent = parent;
    }

    // Public methods

    /**
     * Remove the RelLineTo object from the collection.
     *
     * @param item the RelLineTo item to remove
     */
    void remove(RelLineTo item) {
        getInnerList().remove(item);
    }

    /**
     * Gets the element at the specified index of the element. Index can start from 1.
     *
     * @param IX the index (1‑based) to search for
     * @return the matching RelLineTo object, or null if not found
     */
    RelLineTo getLineTo(int IX) {
        RelLineTo ret = null;
        for (Object obj : getInnerList()) {
            RelLineTo lineTo = (RelLineTo) obj;
            if (lineTo.getIX() == IX) {
                ret = lineTo;
                break;
            }
        }
        return ret;
    }
}
