package org.aspose.diagram;

/**
 * Contains the text of a shape. Each item is text with character, paragraph and tabs properties.
 */
public class TextCollection extends Collection<Text> {

    // Private fields
    private Node m_Node;

    /**
     * Internal constructor.
     *
     * @param parent the parent node
     */
    TextCollection(Node parent) {
        this.m_Node = new TextCollectionNode(this, parent);
    }

    /**
     * Gets the node associated with this collection.
     *
     * @return the node
     */
    Node getNode() {
        return this.m_Node;
    }

    /**
     * Gets the node name constant.
     *
     * @return the node name
     */
    String getNodeName() {
        return DGConst.TextConst.TEXT;
    }

    /**
     * Add the Text object in the collection.
     *
     * @param item the text item to add
     * @return the index at which the item was added
     */
    public int add(Text item) {
        // Set the parent of the text's node to this collection's node
        if (item != null && item.getNode() != null) {
            item.getNode().setParent(getNode());
        }
        getInnerList().add(item);
        int index = getInnerList().size() - 1;
        return index;
    }

    /**
     * Remove the Text object from the collection.
     *
     * @param item the text item to remove
     */
    public void remove(Text item) {
        getInnerList().remove(item);
    }

    static class TextCollectionNode extends Node {

        // Private fields
        private TextCollection m_obj;

        /**
         * Internal constructor.
         *
         * @param obj    the owning TextCollection
         * @param parent the parent node
         */
        TextCollectionNode(TextCollection obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        /**
         * Internal constructor with no parent.
         *
         * @param obj the owning TextCollection
         */
        TextCollectionNode(TextCollection obj) {
            this(obj, null);
        }

        /**
         * Indicates whether this node is the default.
         *
         * @return true if default, otherwise false
         */
        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }
    }
}
