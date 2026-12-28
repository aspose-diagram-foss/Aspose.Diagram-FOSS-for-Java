package org.aspose.diagram;

/**
 * Ellipse collection.
 */
public class EllipseCollection extends Collection<Ellipse> {
    private Node m_parent;

    EllipseCollection(Node parent) {
        this.m_parent = parent;
    }

    void remove(Ellipse item) {
        getInnerList().remove(item);
    }

    Ellipse getEllipse(int IX) {
        Ellipse ret = null;
        for (Ellipse ellipse : getInnerList()) {
            if (ellipse.getIX() == IX) {
                ret = ellipse;
                break;
            }
        }
        return ret;
    }
}
