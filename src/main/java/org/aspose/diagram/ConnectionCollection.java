package org.aspose.diagram;

import java.util.ArrayList;

/**
 * Connection collection.
 */
public class ConnectionCollection extends Collection<Connection> {
    // Private fields
    private Node m_parent;

    /**
     * Constructs a ConnectionCollection with the specified parent node.
     *
     * @param parent the parent node
     */
    ConnectionCollection(Node parent) {
        this.m_parent = parent;
    }

    /**
     * Adds the Connection object to the collection.
     *
     * @param item the connection to add
     * @return the index at which the connection was added
     */
    public int add(Connection item) {
        if (item.getNode() != null) {
            item.getNode().setParent(this.m_parent);
        }
        if (item.getIX() == ShareConst.INT_DEFAULT) {
            item.setIX(this.getCount());
        }
        this.getInnerList().add(item);
        int index = this.getInnerList().size() - 1;
        return index;
    }

    /**
     * Removes the Connection object from the collection.
     *
     * @param item the connection to remove
     */
    public void remove(Connection item) {
        this.getInnerList().remove(item);
    }

    /**
     * Gets the element at the specified index.
     *
     * @param index the index
     * @return the connection at the index, or null if not found
     */
    public Connection get(int index) {
        if (this.isExist(index)) {
            return (Connection) this.getInnerList().get(index);
        }
        return null;
    }

    /**
     * Gets the element with the specified ID.
     *
     * @param ID the connection ID
     * @return the matching connection, or null if not found
     */
    Connection getConnectionFromID(int ID) {
        Connection ret = null;
        for (Object obj : this.getInnerList()) {
            Connection connection = (Connection) obj;
            if (connection.getID() == ID) {
                ret = connection;
                break;
            }
        }
        return ret;
    }

    /**
     * Gets the element with the specified IX.
     *
     * @param IX the IX value
     * @return the matching connection, or null if not found
     */
    Connection getConnection(int IX) {
        Connection ret = null;
        for (Object obj : this.getInnerList()) {
            Connection connection = (Connection) obj;
            if (connection.getIX() == IX) {
                ret = connection;
                break;
            }
        }
        return ret;
    }

    /**
     * Gets the element with the specified name.
     *
     * @param name the connection name
     * @return the matching connection, or null if not found
     */
    Connection getConnectionFromName(String name) {
        Connection ret = null;
        for (Object obj : this.getInnerList()) {
            Connection connection = (Connection) obj;

            if (connection.getName() != null && connection.getName().equals(name)) {
                ret = connection;
                break;
            }
            if (connection.getName() != null && connection.getName().length() == 0) {
                if (connection.getNameU() != null && connection.getNameU().equals(name)) {
                    ret = connection;
                    break;
                }
            }
        }
        return ret;
    }
}
