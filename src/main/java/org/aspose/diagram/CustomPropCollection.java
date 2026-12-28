package org.aspose.diagram;

/**
 * CustomProps collection.
 */
public class CustomPropCollection extends Collection<CustomProp> {

    // Private fields
    private Node m_Node;

    // Public Constructors

    /**
     * Constructor.
     */
    public CustomPropCollection() {
        this(null);
    }

    /**
     * CustomProps collection.
     */
    CustomPropCollection(Node parent) {
        m_Node = new CustomPropCollectionNode(this, parent);
    }


    /**
     * Gets the underlying Node.
     *
     * @return the Node instance
     */
    Node getNode() {
        return m_Node;
    }

    /**
     * Gets the node name for this collection.
     *
     * @return the node name string
     */
    String getNodeName() {
        return DocPropConst.CUSTOM_PROPS;
    }

    /**
     * Adds the CustomProp object in the collection.
     *
     * @param customProp the CustomProp to add
     * @return the index at which the item was added
     */
    public int add(CustomProp customProp) {
        getInnerList().add(customProp);
        int index = getInnerList().size() - 1;
        return index;
    }

    /**
     * Removes the CustomProp object from the collection.
     *
     * @param customProp the CustomProp to remove
     */
    public void remove(CustomProp customProp) {
        getInnerList().remove(customProp);
    }

    // ------------------------------------------------------------------------
    // ------------------------------------------------------------------------
    static class CustomPropCollectionNode extends Node {

        // Private fields
        private CustomPropCollection m_obj;

        CustomPropCollectionNode(CustomPropCollection obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        CustomPropCollectionNode(CustomPropCollection obj) {
            this(obj, null);
        }

        // Overridden property
        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }
    }
}
