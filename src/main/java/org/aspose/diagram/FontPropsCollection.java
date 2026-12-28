package org.aspose.diagram;

/**
 * Contains list of FontProps.
 */
class FontPropsCollection extends Collection<FontProps> {
    private Node m_Node;

    FontPropsCollection(Node parent) {
        this.m_Node = new FontPropsCollectionNode(this, parent);
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return m_Node.getNodeName();
    }

    /**
     * Add the FontProps object in the collection.
     *
     * @param fontProps the FontProps to add
     * @return the index at which the FontProps was added
     */
    int add(FontProps fontProps) {
        fontProps.getNode().setParent(getNode());

        this.getInnerList().add(fontProps);

        int index = this.getInnerList().size() - 1;
        return index;
    }

    /**
     * Remove the FontProps object from the collection.
     *
     * @param fontProps the FontProps to remove
     */
    void remove(FontProps fontProps) {
        this.getInnerList().remove(fontProps);
    }

    FontProps getFontPropsByIX(int IX) {
        for (FontProps itemFontProp : this.getInnerList()) {
            if (itemFontProp.getIX() == IX) {
                return itemFontProp;
            }
        }
        return null;
    }

    static class FontPropsCollectionNode extends Node {
        private FontPropsCollection m_obj;

        FontPropsCollectionNode(FontPropsCollection obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        FontPropsCollectionNode(FontPropsCollection obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }
    }
}
