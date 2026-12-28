package org.aspose.diagram;

/**
 * RelCubBezTo collection.
 */
public class RelCubBezToCollection extends Collection<RelCubBezTo> {
    // Private fields
    private Node m_parent;

    /** RelCubBezTo collection. */
    RelCubBezToCollection(Node parent) {
        this.m_parent = parent;
    }

    /**
     * Remove the RelCubBezTo object from the collection.
     *
     * @param item the RelCubBezTo instance to remove
     */
    void remove(RelCubBezTo item) {
        getInnerList().remove(item);
    }

    /**
     * Gets the element at the specified index of the element. Index can start from 1.
     *
     * @param IX the IX value to search for
     * @return the matching RelCubBezTo instance, or null if not found
     */
    RelCubBezTo getRelCubBezTo(int IX) {
        RelCubBezTo ret = null;
        for (Object obj : getInnerList()) {
            RelCubBezTo relCubBezTo = (RelCubBezTo) obj;
            if (relCubBezTo.getIX() == IX) {
                ret = relCubBezTo;
                break;
            }
        }
        return ret;
    }
}
