package org.aspose.diagram;

/**
 * Defines a set of gs (GradientStop) that are used within a gradFill.
 */
class GsLst extends Collection<Gs> {
    // Private fields
    private Node m_Node;

    /**
     * Constructor.
     *
     * @param parent the parent node
     */
    GsLst(Node parent) {
        this.m_Node = new GsLstNode(this, parent);
    }

    /**
     * Gets the associated Node.
     *
     * @return the node
     */
    Node getNode() {
        return m_Node;
    }

    /**
     * Gets the node name constant.
     *
     * @return the node name string
     */
    String getNodeName() {
        return VsdxConst.Themes.GS_LST;
    }

    // -----------------------------------------------------------------
    // Public methods
    // -----------------------------------------------------------------

    /**
     * Add the Gs object in the collection.
     *
     * @param fill the Gs instance to add
     * @return the index at which the item was added
     */
    int add(Gs fill) {
        fill.getNode().setParent(getNode());

        getInnerList().add(fill);
        int index = getInnerList().size() - 1;
        return index;
    }

    /**
     * Remove the Gs object from the collection.
     *
     * @param fill the Gs instance to remove
     */
    void remove(Gs fill) {
        getInnerList().remove(fill);
    }

    // -----------------------------------------------------------------
    // Internal nested class
    // -----------------------------------------------------------------

    /**
     * Internal class representing the node for GsLst.
     */
    static class GsLstNode extends Node {
        // Private fields
        private GsLst m_obj;

        /**
         * Constructor.
         *
         * @param obj    the owning GsLst instance
         * @param parent the parent node
         */
        GsLstNode(GsLst obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        /**
         * Constructor chaining to the main constructor.
         *
         * @param obj the owning GsLst instance
         */
        GsLstNode(GsLst obj) {
            this(obj, null);
        }

        /**
         * Overrides the default flag from the base Node class.
         *
         * @return true if this node is default; otherwise false
         */
        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }
    }
}
