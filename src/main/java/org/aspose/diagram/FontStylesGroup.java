package org.aspose.diagram;

/**
 * Specifies the properties used to format a text run in shapes.
 * <p>
 * </p>
 */
class FontStylesGroup {

    // Private fields
    private Node m_Node;
    private FontPropsCollection m_FontStyles;
    private FontPropsCollection m_ConnectorFontStyles;

    /**
     * Constructs a new {@code FontStylesGroup}.
     *
     * @param parent the parent {@code Node}
     */
    FontStylesGroup(Node parent) {
        this.m_Node = new FontStylesGroupNode(this, parent);
        this.m_FontStyles = new FontStyles(getNode());
        this.m_ConnectorFontStyles = new ConnectorFontStyles(getNode());
    }


    /**
     * Gets the collection of font styles.
     *
     * @return the {@code FontPropsCollection} instance
     */
    FontPropsCollection getFontStyles() {
        return m_FontStyles;
    }

    /**
     * Gets the collection of connector font styles.
     *
     * @return the {@code FontPropsCollection} instance
     */
    FontPropsCollection getConnectorFontStyles() {
        return m_ConnectorFontStyles;
    }


    /**
     * Indicates whether this object is in its default state.
     *
     * @return {@code false} (original implementation)
     */
    boolean isDefault() {
        return false;
    }

    /**
     * Gets the underlying {@code Node}.
     *
     * @return the {@code Node} instance
     */
    Node getNode() {
        return m_Node;
    }

    /**
     * Gets the name of the node.
     *
     * @return the node name string
     */
    String getNodeName() {
        return VsdxConst.Themes.FONT_STYLES_GROUP;
    }

    /**
     * Internal nested class representing the node for {@code FontStylesGroup}.
     */
    static class FontStylesGroupNode extends Node {

        // Private fields
        private FontStylesGroup m_obj;

        /**
         * Constructs a new {@code FontStylesGroupNode} with a parent node.
         *
         * @param obj    the owning {@code FontStylesGroup}
         * @param parent the parent {@code Node}
         */
        FontStylesGroupNode(FontStylesGroup obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        /**
         * Constructs a new {@code FontStylesGroupNode} without a parent node.
         *
         * @param obj the owning {@code FontStylesGroup}
         */
        FontStylesGroupNode(FontStylesGroup obj) {
            this(obj, null);
        }

        /**
         * Indicates whether this node is in its default state.
         *
         * @return {@code true} if the owning {@code FontStylesGroup} is default; otherwise {@code false}
         */
        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }

        // It has been omitted in the Java translation.
    }
}
