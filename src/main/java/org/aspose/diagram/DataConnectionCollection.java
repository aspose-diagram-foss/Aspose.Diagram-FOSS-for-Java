package org.aspose.diagram;

/**
 * DataConnection collection.
 */
public class DataConnectionCollection extends Collection<DataConnection> {
    // Private fields
    private long m_NextId = ShareConst.UINT_DEFAUL;
    private Node m_Node;

    /**
     *
     * @param parent the parent node
     */
    DataConnectionCollection(Node parent) {
        m_Node = new DataConnectionCollectionNode(this, parent);
    }


    /**
     * Gets the next available ID for new connections.
     *
     * @return the next ID
     */
    public long getNextID() {
        return m_NextId;
    }

    /**
     * Sets the next available ID for new connections.
     *
     * @param value the next ID
     */
    public void setNextID(long value) {
        this.m_NextId = value;
    }

    /**
     * Gets the associated node.
     *
     * @return the node
     */
    Node getNode() {
        return m_Node;
    }

    /**
     * Gets the node name constant.
     *
     * @return the node name
     */
    String getNodeName() {
        return DiagramConst.DATA_CONNECTIONS;
    }

    // Public methods

    /**
     * Adds the dataConnection in the collection.
     *
     * @param dataConnection the data connection to add
     * @return the index at which the connection was added
     */
    public int add(DataConnection dataConnection) {
        // Set the parent of the connection's node to this collection's node
        dataConnection.getNode().setParent(getNode());
        // Add to the underlying list
        this.getInnerList().add(dataConnection);
        int index = this.getInnerList().size() - 1;
        return index;
    }

    /**
     * Removes the dataConnection from the collection.
     *
     * @param dataConnection the data connection to remove
     */
    public void remove(DataConnection dataConnection) {
        this.getInnerList().remove(dataConnection);
    }

    /**
     * Gets the element with the specified ID.
     *
     * @param ID the ID of the DataConnection
     * @return the matching DataConnection or null if not found
     */
    public DataConnection getDataConnection(int ID) {
        DataConnection ret = null;
        if (ID != ShareConst.INT_DEFAULT_) {
            for (DataConnection connection : this.getInnerList()) {
                if (connection.getID() == ID) {
                    ret = connection;
                    break;
                }
            }
        }
        return ret;
    }

    // Nested class
    static class DataConnectionCollectionNode extends Node {
        // Private fields
        private DataConnectionCollection m_obj;

        /**
         *
         * @param obj    the owning collection
         * @param parent the parent node
         */
        DataConnectionCollectionNode(DataConnectionCollection obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        /**
         * Constructor delegating to the main one.
         *
         * @param obj the owning collection
         */
        DataConnectionCollectionNode(DataConnectionCollection obj) {
            this(obj, null);
        }

        /**
         * Overrides the IsDefault property.
         *
         * @return true if default, otherwise false
         */
        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }
    }
}
