package org.aspose.diagram;

/**
 * Defines a major and minor font which is used in the font scheme.
 */
class TextFontCollection extends Collection<TextFont> {

    protected Node m_Node;
    protected String m_Latin;
    protected String m_Ea;
    protected String m_Cs;

    /**
     * Defines a major and minor font which is used in the font scheme.
     *
     * @param parent the parent node
     */
    TextFontCollection(Node parent) {
        this.m_Node = new TextFontCollectionNode(this, parent);
    }

    /**
     * Gets the underlying Node.
     *
     * @return the node
     */
    Node getNode() {
        return this.m_Node;
    }

    /**
     * Gets the name of the node.
     *
     * @return the node name
     */
    String getNodeName() {
        return this.m_Node.getNodeName();
    }

    /**
     * Remove the VariationClrScheme object from the collection.
     *
     * @param font the font to remove
     */
    void remove(TextFont font) {
        getInnerList().remove(font);
    }

    /** Gets the Latin font name. */
    String getLatin() {
        return this.m_Latin;
    }

    void setLatin(String value) {
        this.m_Latin = value;
    }

    /** Gets the Ea font name. */
    String getEa() {
        return this.m_Ea;
    }

    void setEa(String value) {
        this.m_Ea = value;
    }

    /** Gets the Cs font name. */
    String getCs() {
        return this.m_Cs;
    }

    void setCs(String value) {
        this.m_Cs = value;
    }

    static class TextFontCollectionNode extends Node {
        private TextFontCollection m_obj;

        /**
         * Constructs a new TextFontCollectionNode with a parent.
         *
         * @param obj    the owning TextFontCollection
         * @param parent the parent node (may be null)
         */
        TextFontCollectionNode(TextFontCollection obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        /**
         * Constructs a new TextFontCollectionNode without a parent.
         *
         * @param obj the owning TextFontCollection
         */
        TextFontCollectionNode(TextFontCollection obj) {
            this(obj, null);
        }

        /**
         * Indicates whether this node is the default.
         *
         * @return true if default, otherwise false
         */
        @Override
        boolean isDefault() {
            return this.m_obj.isDefault();
        }
    }
}
