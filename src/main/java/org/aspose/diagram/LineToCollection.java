package org.aspose.diagram;

/**
 * LineTo collection.
 */
public class LineToCollection extends Collection<LineTo> {
    private Node m_parent;

    LineToCollection(Node parent) {
        this.m_parent = parent;
    }

    void remove(LineTo item) {
        getInnerList().remove(item);
    }

    LineTo getLineTo(int ix) {
        LineTo ret = null;
        for (Object obj : getInnerList()) {
            LineTo lineTo = (LineTo) obj;
            if (lineTo.getIX() == ix) {
                ret = lineTo;
                break;
            }
        }
        return ret;
    }
}
