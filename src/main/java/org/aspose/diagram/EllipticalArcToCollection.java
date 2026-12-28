package org.aspose.diagram;

/**
 * EllipticalArcTo collection.
 */
public class EllipticalArcToCollection extends Collection<EllipticalArcTo> {
    // Private fields
    private Node m_parent;

    /**
     *
     * @param parent the parent node
     */
    EllipticalArcToCollection(Node parent) {
        this.m_parent = parent;
    }

    /**
     * Removes the EllipticalArcTo object from the collection.
     *
     * @param item the item to remove
     */
    void remove(EllipticalArcTo item) {
        getInnerList().remove(item);
    }

    /**
     * Gets the EllipticalArcTo element with the specified IX value.
     * Index can start from 1.
     *
     * @param IX the IX identifier to search for
     * @return the matching EllipticalArcTo object, or null if not found
     */
    EllipticalArcTo getEllipticalArcTo(int IX) {
        EllipticalArcTo ret = null;
        for (EllipticalArcTo ellipticalArcTo : getInnerList()) {
            if (ellipticalArcTo.getIX() == IX) {
                ret = ellipticalArcTo;
                break;
            }
        }
        return ret;
    }
}
