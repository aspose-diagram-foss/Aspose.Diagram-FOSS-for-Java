package org.aspose.diagram;

/**
 * MoveTo collection.
 */
public class MoveToCollection extends Collection<MoveTo> {
    private Node m_parent;

    MoveToCollection(Node parent) {
        this.m_parent = parent;
    }

    void remove(MoveTo item) {
        getInnerList().remove(item);
    }

    MoveTo getMoveTo(int IX) {
        MoveTo ret = null;
        for (Object obj : getInnerList()) {
            MoveTo moveTo = (MoveTo) obj;
            if (moveTo.getIX() == IX) {
                ret = moveTo;
                break;
            }
        }
        return ret;
    }
}
