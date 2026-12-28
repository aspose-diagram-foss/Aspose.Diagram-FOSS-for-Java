package org.aspose.diagram;

/**
 * InfiniteLine collection.
 */
public class InfiniteLineCollection extends Collection<InfiniteLine> {
    // Private fields
    private Node m_parent;

    InfiniteLineCollection(Node parent) {
        this.m_parent = parent;
    }

    /**
     * Remove the InfiniteLine object from the collection.
     */
    void remove(InfiniteLine item) {
        getInnerList().remove(item);
    }

    /**
     * Gets the element at the specified index of the element. Index can start from 1.
     *
     * @param IX the IX value to search for
     * @return the matching InfiniteLine or null if not found
     */
    InfiniteLine getInfiniteLine(int IX) {
        InfiniteLine ret = null;
        for (Object obj : getInnerList()) {
            InfiniteLine infiniteLine = (InfiniteLine) obj;
            if (infiniteLine.getIX() == IX) {
                ret = infiniteLine;
                break;
            }
        }
        return ret;
    }
}
