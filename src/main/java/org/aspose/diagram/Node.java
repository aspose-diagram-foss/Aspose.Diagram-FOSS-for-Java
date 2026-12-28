package org.aspose.diagram;

/**
 * It is base class for all nodes in object model.
 */
class Node {
    // Private fields
    private Node m_parent;
    private String m_nodename = ShareConst.EMPTY;

    // Public constructors
    Node(String nodename, Node parent) {
        this.m_parent = parent;
        this.m_nodename = nodename;
    }

    Node(String nodename) {
        this.m_nodename = nodename;
    }

    String getPath() {
        return getInternalPath();
    }

    Node getParent() {
        return m_parent;
    }

    void setParent(Node value) {
        this.m_parent = value;
    }

    String getNodeName() {
        return m_nodename;
    }


    boolean isDefault() {
        return true;
    }

    protected String getInternalPath() {
        if (m_parent == null) {
            return ShareConst.SLESH + getNodeName();
        } else {
            return m_parent.getPath() + ShareConst.SLESH + getNodeName();
        }
    }
}
