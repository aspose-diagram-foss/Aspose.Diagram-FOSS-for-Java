package org.aspose.diagram;

import java.util.ArrayList;
import java.util.Comparator;

/**
 * Connect collection.
 */
public class ConnectCollection extends Collection<Connect> {

    // Private fields
    private Node m_Node;

    ConnectCollection(Node parent) {
        this.m_Node = new ConnectCollectionNode(this, parent);
    }

    Node getNode() {
        return this.m_Node;
    }

    String getNodeName() {
        return ConnectConst.CONNECTS;
    }

    /**
     * Add the connect in the collection.
     *
     * @param connect the connect to add
     * @return the index at which the connect was added
     */
    public int add(Connect connect) {
        // connect.Node.Parent = Node;
        connect.getNode().setParent(this.getNode());
        // this.InnerList.Add(connect);
        this.getInnerList().add(connect);
        // int index = this.InnerList.Count - 1;
        int index = this.getInnerList().size() - 1;
        return index;
    }

    /**
     * Remove the connect from the collection.
     *
     * @param connect the connect to remove
     */
    public void remove(Connect connect) {
        this.getInnerList().remove(connect);
    }

    /**
     * Gets the element by Connector ID.
     *
     * @param connectorId the connector ID
     * @return the matching Connect or null
     */
    Connect getConnectByConnectorID(int connectorId) {
        Connect ret = null;
        for (Connect item : this.getInnerList()) {
            if (item.getFromSheet() == connectorId) {
                ret = item;
            }
        }
        return ret;
    }

    ConnectCollection getConnectByShapeID(long connectorId) {
        ConnectCollection ret = new ConnectCollection(this.getNode().getParent());
        for (Connect item : this.getInnerList()) {
            if (item.getFromSheet() == connectorId) {
                ret.add(item);
            }
        }
        return ret;
    }

    ConnectCollection getConnectByToShapeID(long id) {
        ConnectCollection ret = new ConnectCollection(this.getNode().getParent());
        for (Connect item : this.getInnerList()) {
            if (item.getToSheet() == id) {
                ret.add(item);
            }
        }
        return ret;
    }

    Connect getConnectToByConnectorIDAndFromID(long connectorId, long from) {
        Connect ret = null;
        for (Connect item : this.getInnerList()) {
            if (item.getFromSheet() == connectorId && item.getToSheet() != from) {
                ret = item;
            }
        }
        return ret;
    }

    Connect getConnectBySheetID(Connect connect) {
        Connect ret = null;
        for (Connect item : this.getInnerList()) {
            if (item.getToSheet() == connect.getToSheet()
                    && item.getFromSheet() == connect.getFromSheet()
                    && item.getFromCell().equals(connect.getFromCell())) {
                ret = item;
            }
        }
        return ret;
    }

    int getConnectID(Connect connect) {
        int ret = -1;
        for (int i = 0; i < this.getInnerList().size(); i++) {
            if (this.getInnerList().get(i).equals(connect)) {
                ret = i;
            }
        }
        return ret;
    }

    // -----------------------------------------------------------------
    // Internal nested classes
    // -----------------------------------------------------------------

    /**
     * Internal node class for ConnectCollection.
     */
    static class ConnectCollectionNode extends Node {
        private ConnectCollection m_obj;

        ConnectCollectionNode(ConnectCollection obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        ConnectCollectionNode(ConnectCollection obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return this.m_obj.isDefault();
        }
    }

    /**
     * Comparator for Connect objects.
     */
    static class ComparerConnect implements Comparator<Connect> {

        @Override
        public int compare(Connect obj1, Connect obj2) {
            int ret = Long.compare(obj1.getFromSheet(), obj2.getFromSheet());
            if (ret == 0) {
                ret = Integer.compare(obj1.getFromPart(), obj2.getFromPart());
            }
            return ret;
        }
    }
}
