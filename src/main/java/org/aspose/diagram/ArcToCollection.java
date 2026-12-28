package org.aspose.diagram;

/**
 * ArcTo collection.
 */
public class ArcToCollection extends Collection<ArcTo> {

    // Private field
    private Node m_parent;

    /**
     * Constructs an ArcToCollection with the specified parent node.
     *
     * @param parent the parent node
     */
    ArcToCollection(Node parent) {
        this.m_parent = parent;
    }

    /**
     * Removes the specified ArcTo object from the collection.
     *
     * @param item the ArcTo object to remove
     */
    void remove(ArcTo item) {
        getInnerList().remove(item);
    }

    /**
     * Gets the ArcTo element whose IX matches the supplied index.
     *
     * @param IX the index (starting from 1) to search for
     * @return the matching ArcTo object, or null if not found
     */
    ArcTo getArcTo(int IX) {
        ArcTo ret = null;
        for (ArcTo arcTo : getInnerList()) {
            if (arcTo.getIX() == IX) {
                ret = arcTo;
                break;
            }
        }
        return ret;
    }
}
