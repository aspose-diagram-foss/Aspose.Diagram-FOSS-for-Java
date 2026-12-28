package org.aspose.diagram;

/**
 * SplineStart collection.
 */
public class SplineStartCollection extends Collection<SplineStart> {
    // Private fields
    private Node m_parent;

    SplineStartCollection(Node parent) {
        this.m_parent = parent;
    }


    /**
     * Remove the SplineStart object from the collection.
     *
     * @param item the SplineStart to remove
     */
    void remove(SplineStart item) {
        getInnerList().remove(item);
    }

    /**
     * Gets the element at the specified index of the element. Index can start from 1.
     *
     * @param IX the index (1‑based) to search for
     * @return the matching SplineStart or null if not found
     */
    SplineStart getSplineStart(int IX) {
        SplineStart ret = null;
        for (SplineStart splineStart : getInnerList()) {
            if (splineStart.getIX() == IX) {
                ret = splineStart;
                break;
            }
        }
        return ret;
    }
}
