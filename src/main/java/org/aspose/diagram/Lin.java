package org.aspose.diagram;

/// <summary>
/// This element specifies LinearShadeProperties in the gradFill.
/// </summary>
class Lin {

    // Private fields
    private Node m_Node;
    private int m_ang;
    private int m_scaled;

    // Public Constructors
    Lin(Node parent) {
        this.m_Node = new LinNode(this, parent);
    }

    // Public properties

    int getAng() {
        return m_ang;
    }

    void setAng(int value) {
        this.m_ang = value;
    }

    int getScaled() {
        return m_scaled;
    }

    void setScaled(int value) {
        this.m_scaled = value;
    }


    /**
     * Is default state of object
     */
    boolean isDefault() {
        return false;
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return VsdxConst.Themes.LIN;
    }

    // Nested class
    static class LinNode extends Node {
        // Private fields
        private Lin m_obj;

        // Public Constructors
        LinNode(Lin obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        LinNode(Lin obj) {
            this(obj, null);
        }

        // Public Properties
        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }

        // Protected Methods
        @Override
        protected String getInternalPath() {
            return super.getInternalPath();
        }
    }
}
