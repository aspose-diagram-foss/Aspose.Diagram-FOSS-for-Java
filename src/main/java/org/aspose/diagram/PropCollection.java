package org.aspose.diagram;

import java.util.ArrayList;

/**
 * Prop collection.
 */
public class PropCollection extends Collection<Prop> {
    // Private fields
    private Node m_parent;

    // Public Constructors
    /** Prop collection. */
    PropCollection(Node parent) {
        this.m_parent = parent;
    }

    // Public methods

    /**
     * Add the Prop object in the collection.
     *
     * @param item the Prop to add
     * @return the index at which the item was added
     */
    public int add(Prop item) {
        item.setID(this.getCount() + 1);
        item.setIX(this.getCount());
        if (item.getNode() != null) {
            item.getNode().setParent(this.m_parent);
        }
        this.getInnerList().add(item);
        int index = this.getInnerList().size() - 1;
        return index;
    }

    /**
     * Remove the Prop object from the collection.
     *
     * @param item the Prop to remove
     */
    public void remove(Prop item) {
        this.getInnerList().remove(item);
    }

    /**
     * Retrieves a Prop by its name.
     *
     * @param name the name to search for
     * @return the matching Prop or null if not found
     */
    Prop getPropByName(String name) {
        for (int i = 0; i < this.getInnerList().size(); i++) {
            Prop p = (Prop) this.getInnerList().get(i);
            if ((p.getName().length() > 0 && p.getName().equals(name))
                    || (p.getNameU().length() > 0 && p.getNameU().equals(name))) {
                return p;
            }
        }
        return null;
    }

    /**
     * Returns the index of the given Prop in the collection.
     *
     * @param prop the Prop to locate
     * @return the index or -1 if not found
     */
    int getPropIndex(Prop prop) {
        for (int i = 0; i < this.getInnerList().size(); i++) {
            Prop p = (Prop) this.getInnerList().get(i);
            if (p.getID() == prop.getID()) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Sets a Prop at the specified index.
     *
     * @param index the position to set
     * @param prop  the Prop to place
     */
    void setProp(int index, Prop prop) {
        this.getInnerList().set(index, prop);
    }

    /**
     * Gets the element at the specified ID.
     *
     * @param ID the ID to search for
     * @return the matching Prop or null if not found
     */
    public Prop getProp(int ID) {
        Prop ret = null;
        for (Object obj : this.getInnerList()) {
            Prop prop = (Prop) obj;
            if (prop.getID() == ID) {
                ret = prop;
                break;
            }
        }
        return ret;
    }

    /**
     * Gets the element at the specified name.
     *
     * @param name the name to search for
     * @return the matching Prop or null if not found
     */
    public Prop getProp(String name) {
        Prop ret = null;
        for (Object obj : this.getInnerList()) {
            Prop prop = (Prop) obj;
            if (prop.getName().equals(name) || prop.getNameU().equals(name)) {
                ret = prop;
                break;
            }
        }
        return ret;
    }
}
