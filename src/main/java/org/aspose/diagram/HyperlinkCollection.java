package org.aspose.diagram;

/**
 * Hyperlink collection.
 */
public class HyperlinkCollection extends Collection<Hyperlink> {
    private Node m_parent;

    HyperlinkCollection(Node parent) {
        this.m_parent = parent;
    }

    /**
     * Add the Hyperlink object in the collection.
     *
     * @param item Hyperlink to add.
     * @return index of the added item.
     */
    public int add(Hyperlink item) {
        item.getNode().setParent(this.m_parent);
        this.getInnerList().add(item);
        int index = this.getInnerList().size() - 1;
        return index;
    }

    /**
     * Remove the Hyperlink object from the collection.
     *
     * @param item Hyperlink to remove.
     */
    public void remove(Hyperlink item) {
        this.getInnerList().remove(item);
    }

    /**
     * Gets the element at the specified ID.
     *
     * @param ID identifier of the hyperlink.
     * @return the matching Hyperlink or null if not found.
     */
    Hyperlink getHyperlink(int ID) {
        Hyperlink ret = null;
        for (Hyperlink hyperlink : this.getInnerList()) {
            if (hyperlink.getID() == ID) {
                ret = hyperlink;
                break;
            }
        }
        return ret;
    }

    /**
     * Gets the element with the specified name.
     *
     * @param name name of the hyperlink.
     * @return the matching Hyperlink or null if not found.
     */
    Hyperlink getHyperlinkFromName(String name) {
        Hyperlink ret = null;
        for (Hyperlink item : this.getInnerList()) {
            if (item.getName() != null && item.getName().equals(name)) {
                ret = item;
                break;
            }
        }
        return ret;
    }
}
