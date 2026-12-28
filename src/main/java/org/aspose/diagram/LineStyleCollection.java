package org.aspose.diagram;

/**
 */
class LineStyleCollection extends Collection<LineStyle> {
    // Private fields
    private Node m_Node;

    // Constructors
    LineStyleCollection(Node parent) {
        m_Node = new LineStyleCollectionNode(this, parent);
    }

    // Properties
    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return m_Node.getNodeName();
    }

    // Methods
    /**
     * Add the LineStyle object in the collection.
     *
     * @param lineStyle the LineStyle to add
     * @return the index at which the LineStyle was added
     */
    int add(LineStyle lineStyle) {
        lineStyle.getNode().setParent(getNode());
        getInnerList().add(lineStyle);
        int index = getInnerList().size() - 1;
        return index;
    }

    /**
     * Remove the LineStyle object from the collection.
     *
     * @param lineStyle the LineStyle to remove
     */
    void remove(LineStyle lineStyle) {
    	getInnerList().remove(lineStyle);
    }

    /**
     * Gets the element with the specified IX value.
     *
     * @param IX the IX to search for
     * @return the matching LineStyle or null if not found
     */
    LineStyle getFontPropsByIX(int IX) {
        for (LineStyle itemLineStyle : getInnerList()) {
            if (itemLineStyle.getIX() == IX) {
                return itemLineStyle;
            }
        }
        return null;
    }

    /**
     */
    static class LineStyleCollectionNode extends Node {
        // Private fields
        private LineStyleCollection m_obj;

        // Constructors
        LineStyleCollectionNode(LineStyleCollection obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        LineStyleCollectionNode(LineStyleCollection obj) {
            this(obj, null);
        }

        // Properties
        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }
    }
}
