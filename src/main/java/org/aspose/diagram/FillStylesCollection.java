package org.aspose.diagram;

/**
 * Collection of FillProps.
 */
class FillStylesCollection extends Collection<FillProps> {
    private Node m_Node;

    /**
     * Constructor.
     *
     * @param parent the parent node
     */
    FillStylesCollection(Node parent) {
        this.m_Node = new FillStylesCollectionNode(this, parent);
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
     * Gets the node name.
     *
     * @return the node name string
     */
    String getNodeName() {
        return VsdxConst.Themes.FILL_STYLES;
    }

    /**
     * Adds the FillProps object to the collection.
     *
     * @param fillProps the FillProps to add
     * @return the index at which the object was added
     */
    int add(FillProps fillProps) {
        if (fillProps.getNode() != null) {
            fillProps.getNode().setParent(getNode());
        }
        getInnerList().add(fillProps);
        int index = getInnerList().size() - 1;
        return index;
    }

    /**
     * Removes the FillProps object from the collection.
     *
     * @param fillProps the FillProps to remove
     */
    void remove(FillProps fillProps) {
        getInnerList().remove(fillProps);
    }

    /**
     * Gets the FillProps element with the specified IX.
     *
     * @param IX the IX value to search for
     * @return the matching FillProps, or null if not found
     */
    FillProps getFillPropsByIX(int IX) {
        for (FillProps itemFill : getInnerList()) {
            if (itemFill.getIX() == IX) {
                return itemFill;
            }
        }
        return null;
    }

    /**
     * Node implementation for FillStylesCollection.
     */
    static class FillStylesCollectionNode extends Node {
        private FillStylesCollection m_obj;

        /**
         * Constructor with parent node.
         *
         * @param obj    the owning FillStylesCollection
         * @param parent the parent node
         */
        FillStylesCollectionNode(FillStylesCollection obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        /**
         * Constructor without explicit parent (parent defaults to null).
         *
         * @param obj the owning FillStylesCollection
         */
        FillStylesCollectionNode(FillStylesCollection obj) {
            this(obj, null);
        }

        /**
         * Indicates whether this node is the default.
         *
         * @return true if default; otherwise false
         */
        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }
    }
}
