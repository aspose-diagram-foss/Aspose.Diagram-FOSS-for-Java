package org.aspose.diagram;

/**
 * Geom collection.
 */
public class GeomCollection extends Collection<Geom> {
    // Private fields
    private Node m_parent;

    GeomCollection(Node parent) {
        this.m_parent = parent;
    }

    // Public methods

    /**
     * Add the Geom object in the collection.
     */
    public int add(Geom item) {
        item.getNode().setParent(this.m_parent);
        this.getInnerList().add(item);
        int index = this.getInnerList().size() - 1;
        return index;
    }

    /**
     * Remove the Geom object from the collection.
     */
    public void remove(Geom item) {
        getInnerList().remove(item);
    }

    /**
     * Gets the element at the zero‑based index of the element.
     */
    Geom getGeom(int IX) {
        Geom ret = null;
        if (isExist(IX)) {
            ret = get(IX);
        }
        return ret;
    }

    Geom getGeomByIX(int IX) {
        for (Geom item : getInnerList()) {
            if (item.getIX() == IX) {
                return item;
            }
        }
        return null;
    }

    /**
     * get the valid Geom object's count in the collection.
     */
    int getValidCounts() {
        int count = 0;
        for (int i = 0; i < this.getInnerList().size(); i++) {
            Geom geom = get(i);
            if (!geom.getNoShow().getUfe().isDefault()) {
                if ("NOT(REF())".equals(geom.getNoShow().getUfe().getF())
                        && "#REF!".equals(geom.getNoShow().getUfe().getErr())) {
                    geom.getNoShow().setValue(BOOL.TRUE);
                }
            }
            if ((geom.getDel() == BOOL.TRUE)
                    || (geom.getNoShow().getValue() == BOOL.TRUE)) {
                count++;
            }
        }
        return getInnerList().size() - count;
    }
}
