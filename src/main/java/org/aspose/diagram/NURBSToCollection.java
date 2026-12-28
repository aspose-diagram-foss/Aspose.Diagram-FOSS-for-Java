package org.aspose.diagram;

/**
 * NURBSTo collection.
 */
public class NURBSToCollection extends Collection<NURBSTo> {
    // Private fields
    private Node m_parent;

    NURBSToCollection(Node parent) {
        this.m_parent = parent;
    }

    /**
     * Remove the NURBSTo object from the collection.
     *
     * @param item the NURBSTo to remove
     */
    void remove(NURBSTo item) {
        getInnerList().remove(item);
    }

    /**
     * Gets the element at the specified index of the element. Index can start from 1.
     *
     * @param IX the index to search for
     * @return the matching NURBSTo or null if not found
     */
    NURBSTo getNURBSTo(int IX) {
        NURBSTo ret = null;
        for (Object obj : getInnerList()) {
            NURBSTo nurbsTo = (NURBSTo) obj;
            if (nurbsTo.getIX() == IX) {
                ret = nurbsTo;
                break;
            }
        }
        return ret;
    }
}
