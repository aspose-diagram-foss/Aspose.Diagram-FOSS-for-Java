package org.aspose.diagram;

/**
 * RelEllipticalArcTo collection.
 */
public class RelEllipticalArcToCollection extends Collection<RelEllipticalArcTo> {
    // Private fields
    private Node m_parent;

    /**
     * Constructs a new RelEllipticalArcToCollection with the specified parent node.
     *
     * @param parent the parent Node
     */
    RelEllipticalArcToCollection(Node parent) {
        this.m_parent = parent;
    }

    /**
     * Remove the RelEllipticalArcTo object from the collection.
     *
     * @param item the RelEllipticalArcTo to remove
     */
    void remove(RelEllipticalArcTo item) {
        getInnerList().remove(item);
    }

    /**
     * Gets the element at the specified index of the element. Index can start from 1.
     *
     * @param ix the IX value to search for
     * @return the matching RelEllipticalArcTo, or null if not found
     */
    RelEllipticalArcTo getEllipticalArcTo(int ix) {
        for (RelEllipticalArcTo ellipticalArcTo : getInnerList()) {
            if (ellipticalArcTo.getIX() == ix) {
                return ellipticalArcTo;
            }
        }
        return null;
    }
}
