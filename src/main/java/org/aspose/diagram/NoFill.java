package org.aspose.diagram;

/**
 * This element specifies a solid color fill. The shape is filled entirely with the specified color.
 */
class NoFill extends FillStyle {
    // Private fields
    private Node m_Node;
    private int m_IX;

    // Public constructor
    NoFill(Node parent) {
        this.m_Node = new NoFillNode(this, parent);
    }

    int getIX() {
        return m_IX;
    }

    void setIX(int value) {
        this.m_IX = value;
    }

    boolean isDefault() {
        return false;
    }

    @Override
    Node getNode() {
        return m_Node;
    }

    @Override
    String getNodeName() {
        return VsdxConst.Themes.NO_FILL;
    }

    /**
     * Internal class representing the node for NoFill.
     */
    static class NoFillNode extends Node {
        // Private fields
        private NoFill m_obj;

        // Constructor with parent
        NoFillNode(NoFill obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        NoFillNode(NoFill obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }

        @Override
        protected String getInternalPath() {
            return super.getInternalPath() + String.format(ShareConst.Index, m_obj.getIX());
        }
    }
}
