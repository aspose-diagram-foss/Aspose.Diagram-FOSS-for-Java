package org.aspose.diagram;

/**
 * MasterShortcut collection.
 */
public class MasterShortcutCollection extends Collection<MasterShortcut> {
    // Private fields
    private Node m_parent;

    MasterShortcutCollection(Node parent) {
        this.m_parent = parent;
    }

    /**
     * Add the Master object in the collection.
     *
     * @param masterShortcut the master shortcut to add
     * @return the index at which the shortcut was added
     */
    public int add(MasterShortcut masterShortcut) {
        masterShortcut.getNode().setParent(this.m_parent);
        getInnerList().add(masterShortcut);
        int index = getInnerList().size() - 1;
        return index;
    }

    /**
     * Remove the MasterShortcut object from the collection.
     *
     * @param masterShortcut the master shortcut to remove
     */
    public void remove(MasterShortcut masterShortcut) {
        getInnerList().remove(masterShortcut);
    }

}
