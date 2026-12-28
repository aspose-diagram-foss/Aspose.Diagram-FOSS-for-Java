package org.aspose.diagram;

import java.util.ArrayList;

/**
 * Char collection.
 */
public class CharCollection extends Collection<Char> {

    // Private fields
    private Node m_parent;

    /**
     *
     * @param parent the parent node
     */
    CharCollection(Node parent) {
        this.m_parent = parent;
    }

    /**
     * Adds the Char object to the collection.
     *
     * @param item the Char to add
     * @return the index at which the item was added
     */
    public int add(Char item) {
        item.getNode().setParent(this.m_parent);
        getInnerList().add(item);
        int index = getInnerList().size() - 1;
        return index;
    }

    /**
     * Removes the Char object from the collection.
     *
     * @param item the Char to remove
     */
    public void remove(Char item) {
        // InnerList.Remove(item);
        getInnerList().remove(item);
    }

    /**
     * Gets the element at the specified index.
     *
     * @param IX zero‑based index
     * @return the Char at the index, or null if not found
     */
    public Char getChar(int IX) {
        Char ret = null;
        if (isExist(IX)) {
            ret = get(IX);
        }
        return ret;
    }

    /**
     * Gets the element with the specified IX.
     *
     * @param IX zero‑based index of the element within its parent element
     * @return the Char with the given IX, or null if not found
     */
    Char getCharByIX(int IX) {
        Char ret = null;
        for (Char itemChar : getInnerList()) {
            if (itemChar.getIX() == IX) {
                ret = itemChar;
                break;
            }
        }
        return ret;
    }
}
