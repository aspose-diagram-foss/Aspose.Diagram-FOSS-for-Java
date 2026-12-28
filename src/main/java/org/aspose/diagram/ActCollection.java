package org.aspose.diagram;

import java.util.ArrayList;

/**
 * Act collection.
 */
public class ActCollection extends Collection<Act> {
    // Private fields
    private Node m_parent;

    /**
     * Act collection.
     */
    ActCollection(Node parent) {
        this.m_parent = parent;
    }

    /**
     * Add the Act object in the collection.
     *
     * @param item the Act to add
     * @return the index at which the item was added
     */
    public int add(Act item) {
        item.getNode().setParent(this.m_parent);
        getInnerList().add(item);
        int index = getInnerList().size() - 1;
        return index;
    }

    /**
     * Remove the Act object from the collection.
     *
     * @param item the Act to remove
     */
    public void remove(Act item) {
        getInnerList().remove(item);
    }

    /**
     * Gets the element with the specified ID.
     *
     * @param ID the ID to search for
     * @return the matching Act or null if not found
     */
    public Act getAct(int ID) {
        Act ret = null;
        for (Object obj : getInnerList()) {
            Act act = (Act) obj;
            if (act.getID() == ID) {
                ret = act;
                break;
            }
        }
        return ret;
    }

    Act getActFromName(String name) {
        Act ret = null;
        for (Object obj : getInnerList()) {
            Act act = (Act) obj;
            if (act.getName().equals(name)) {
                ret = act;
                break;
            }
        }
        return ret;
    }
}
