package org.aspose.diagram;

import java.util.ArrayList;

/**
 * Master collection.
 */
public class MasterCollection extends Collection<Master> {
    // Private fields
    private Node m_Node;
    private MasterShortcutCollection m_MasterShortcuts;

    /**
     *
     * @param parent the parent node
     */
    MasterCollection(Node parent) {
        this.m_Node = new MasterCollectionNode(this, parent);
        this.m_MasterShortcuts = new MasterShortcutCollection(getNode());
    }

    // -------------------------------------------------------------------------
    // -------------------------------------------------------------------------

    /**
     * Gets the MasterShortcut collection.
     *
     * @return the master shortcuts
     */
    public MasterShortcutCollection getMasterShortcuts() {
        return this.m_MasterShortcuts;
    }

    /**
     * Gets the underlying node.
     *
     * @return the node
     */
    Node getNode() {
        return this.m_Node;
    }

    /**
     * Gets the node name.
     *
     * @return the node name
     */
    String getNodeName() {
        return DiagramConst.MASTERS;
    }

    // -------------------------------------------------------------------------
    // Public methods
    // -------------------------------------------------------------------------

    /**
     * Adds the Master object in the collection.
     *
     * @param master the master to add
     * @return the ID of the added master
     */
    public int add(Master master) {
        // Call helper to add style if needed
        MastersHelper.addStyleIfNeed(getDiagram(), master);

        // Set parent relationship
        master.getNode().setParent(getNode());

        // Ensure a valid RelId
        if (master.getRelId() == null
                || master.getRelId().length() == 0
                || isExistRelId(master.getRelId())) {
            master.setRelId("rId" + (getDiagram().getMasters().getCount() + 1));
        }

        // Ensure a unique ID
        if (getMaster(master.getID()) != null) {
            master.setID(getDiagram().getMasters().getCount() + 3);
        }

        // Add to the underlying list
        getInnerList().add(master);
        int id = master.getID();
        return id;
    }

    /**
     * Performs cleanup of all masters in the collection.
     */
    void dispose() {
        for (int i = getCount() - 1; i >= 0; i--) {
            Master master = (Master) get(i);
            removeAt(i);
            master.dispose();
        }
    }

    /**
     * Removes the Master object from the collection.
     *
     * @param master the master to remove
     */
    public void remove(Master master) {
        getInnerList().remove(master);
    }

    /**
     * Gets the element with the specified ID.
     *
     * @param ID the master ID
     * @return the matching master or null
     */
    public Master getMaster(int ID) {
        if (ID != ShareConst.INT_DEFAULT_) {
            for (Object obj : getInnerList()) {
                Master master = (Master) obj;
                if (master.getID() == ID) {
                    return master;
                }
            }
        }
        return null;
    }

    /**
     * Gets master by name.
     *
     * @param name the master name
     * @return the matching master or null
     */
    public Master getMasterByName(String name) {
        if (name != null && !name.equals(ShareConst.EMPTY)) {
            for (Object obj : getInnerList()) {
                Master master = (Master) obj;
                if (name.equals(master.getName()) || name.equals(master.getNameU())) {
                    return master;
                }
            }
        }
        return null;
    }

    /**
     * Gets master by name ignoring case.
     *
     * @param name the master name
     * @return the matching master or null
     */
    Master getMasterByNameIngoreCase(String name) {
        if (name != null && !name.equals(ShareConst.EMPTY)) {
            String lower = name.toLowerCase();
            for (Object obj : getInnerList()) {
                Master master = (Master) obj;
                if (lower.equals(master.getName().toLowerCase())
                        || lower.equals(master.getNameU().toLowerCase())) {
                    return master;
                }
            }
        }
        return null;
    }

    /**
     * Gets master by unique ID.
     *
     * @param id the unique ID string
     * @return the matching master or null
     */
    Master getMasterByUniqueID(String id) {
        if (id != null && !id.equals(ShareConst.EMPTY)) {
            for (Object obj : getInnerList()) {
                Master master = (Master) obj;
                if (master.getUniqueID().toString().toUpperCase().equals(id)) {
                    return master;
                }
            }
        }
        return null;
    }

    /**
     * Gets the maximum RelID in the collection.
     *
     * @return the maximum RelID value
     */
    public int getMaxRelID() {
        int id = 0;
        for (Object obj : getInnerList()) {
            Master master = (Master) obj;
            int relID = PalFormatter.parseInt(master.getRelId().substring(3));
            if (relID > id) {
                id = relID;
            }
        }
        return id;
    }

    /**
     * Checks whether a master with the given RelID exists.
     *
     * @param relID the RelID to check
     * @return true if exists, false otherwise
     */
    public boolean isExistRelId(String relID) {
        if (relID != null && !relID.equals(ShareConst.EMPTY)) {
            for (Object obj : getInnerList()) {
                Master master = (Master) obj;
                if (relID.equals(master.getRelId())) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Checks whether a master with the given name exists.
     *
     * @param name the master name
     * @return true if exists, false otherwise
     */
    public boolean isExist(String name) {
        if (name != null && !name.equals(ShareConst.EMPTY)) {
            for (Object obj : getInnerList()) {
                Master master = (Master) obj;
                if (name.equals(master.getName()) || name.equals(master.getNameU())) {
                    return true;
                }
            }
        }
        return false;
    }

    // -------------------------------------------------------------------------
    // Private helper methods
    // -------------------------------------------------------------------------

    /**
     * Retrieves the owning Diagram.
     *
     * @return the diagram instance
     */
    private Diagram getDiagram() {
        Diagram.DiagramNode diagramNode = (Diagram.DiagramNode) this.getNode().getParent();
        return (Diagram) diagramNode.getObj();
    }

    // -------------------------------------------------------------------------
    // Nested class
    // -------------------------------------------------------------------------

    /**
     * Internal node representing the master collection.
     */
    static class MasterCollectionNode extends Node {
        private MasterCollection m_obj;

        /**
         *
         * @param obj    the owning MasterCollection
         * @param parent the parent node
         */
        MasterCollectionNode(MasterCollection obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        /**
         * Constructor delegating to the two‑argument version.
         *
         * @param obj the owning MasterCollection
         */
        MasterCollectionNode(MasterCollection obj) {
            this(obj, null);
        }

        /**
         * Indicates whether this node is the default.
         *
         * @return true if default, false otherwise
         */
        @Override
        boolean isDefault() {
            return this.m_obj.isDefault();
        }
    }
}
