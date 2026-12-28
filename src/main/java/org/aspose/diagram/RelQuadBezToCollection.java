package org.aspose.diagram;

/**
 * RelQuadBezTo collection.
 */
public class RelQuadBezToCollection extends Collection<RelQuadBezTo> {
    // Private fields
    private Node m_parent;

    /**
     * Constructor.
     *
     * @param parent the parent node
     */
    RelQuadBezToCollection(Node parent) {
        this.m_parent = parent;
    }

    /**
     * Remove the RelQuadBezTo object from the collection.
     *
     * @param item the item to remove
     */
    void remove(RelQuadBezTo item) {
        getInnerList().remove(item);
    }

    /**
     * Gets the element at the specified index of the element. Index can start from 1.
     *
     * @param IX the IX value to search for
     * @return the matching RelQuadBezTo object, or null if not found
     */
    RelQuadBezTo getRelQuadBezTo(int IX) {
        RelQuadBezTo ret = null;
        for (Object obj : getInnerList()) {
            RelQuadBezTo relQuadBezTo = (RelQuadBezTo) obj;
            if (relQuadBezTo.getIX() == IX) {
                ret = relQuadBezTo;
                break;
            }
        }
        return ret;
    }
}
