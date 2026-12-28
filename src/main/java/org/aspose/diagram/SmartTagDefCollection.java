package org.aspose.diagram;

/**
 * SmartTagDef collection.
 */
public class SmartTagDefCollection extends Collection<SmartTagDef> {

    // Private fields
    private Node m_parent;

    SmartTagDefCollection(Node parent) {
        this.m_parent = parent;
    }

    /**
     * Add the SmartTagDef object in the collection.
     *
     * @param item the SmartTagDef to add
     * @return the index at which the item was added
     */
    public int add(SmartTagDef item) {
        if (item != null) {
            if (item.getNode() != null) {
                item.getNode().setParent(this.m_parent);
            }
        }
        this.getInnerList().add(item);
        int index = this.getInnerList().size() - 1;
        return index;
    }

    /**
     * Remove the SmartTagDef object from the collection.
     *
     * @param item the SmartTagDef to remove
     */
    public void remove(SmartTagDef item) {
        this.getInnerList().remove(item);
    }

    /**
     * Gets the element at the specified ID.
     *
     * @param ID the ID to search for
     * @return the matching SmartTagDef, or null if not found
     */
    SmartTagDef getSmartTagDef(int ID) {
        SmartTagDef ret = null;
        for (Object obj : this.getInnerList()) {
            SmartTagDef smartTagDef = (SmartTagDef) obj;
            if (smartTagDef.getID() == ID) {
                ret = smartTagDef;
                break;
            }
        }
        return ret;
    }
}
