package org.aspose.diagram;

/**
 * SplineKnot collection.
 */
public class SplineKnotCollection extends Collection<SplineKnot> {
    private Node m_parent;

    /**
     * SplineKnot collection.
     *
     * @param parent the parent {@link Node}
     */
    SplineKnotCollection(Node parent) {
        this.m_parent = parent;
    }

    /**
     * Remove the SplineKnot object from the collection.
     *
     * @param item the spline knot to remove
     */
    void remove(SplineKnot item) {
        getInnerList().remove(item);
    }

    /**
     * Gets the element at the specified index of the element. Index can start from 1.
     *
     * @param IX the IX value to search for
     * @return the matching {@link SplineKnot}, or {@code null} if not found
     */
    SplineKnot getSplineKnot(int IX) {
        SplineKnot ret = null;
        for (SplineKnot splineKnot : getInnerList()) {
            if (splineKnot.getIX() == IX) {
                ret = splineKnot;
                break;
            }
        }
        return ret;
    }
}
