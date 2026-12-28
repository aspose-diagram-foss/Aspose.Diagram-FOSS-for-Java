package org.aspose.diagram;

import java.util.ArrayList;

/**
 * Contains the list of VariationClrScheme.
 */
class VariationColorSchemeCollection extends Collection<VariationColorScheme> {
    private Node m_Node;

    /**
     * Constructs a new collection and creates its associated node.
     *
     * @param parent the parent node
     */
    VariationColorSchemeCollection(Node parent) {
        this.m_Node = new VariationColorSchemeCollectionNode(this, parent);
    }

    /**
     * Gets the underlying Node.
     *
     * @return the node associated with this collection
     */
    Node getNode() {
        return this.m_Node;
    }

    /**
     * Checks whether the given index is within the bounds of the collection.
     * (C# List&lt;T&gt; helper used by Theme.getFillColor.)
     *
     * @param index the index to check
     * @return true if the index exists
     */
    boolean isExist(int index) {
        return index >= 0 && index < size();
    }

    /**
     * Gets the name of the node as defined in VsdxConst.Themes.
     *
     * @return the constant node name
     */
    String getNodeName() {
        return VsdxConst.Themes.VARIATION_CLR_SCHEME_LST;
    }

    /**
     * Adds a VariationColorScheme to the collection and sets its parent node.
     *
     * @param scheme the scheme to add
     * @return the index at which the scheme was added
     */
    int add(VariationColorScheme scheme) {
        scheme.getNode().setParent(this.getNode());
        super.add(scheme);
        int index = super.size() - 1;
        return index;
    }

    /**
     * Removes a VariationColorScheme from the collection.
     *
     * @param scheme the scheme to remove
     */
    void remove(VariationColorScheme scheme) {
        super.remove(scheme);
    }

    /**
     * Internal node class for the collection.
     * (C# internal -> package-private in Java)
     */
    static class VariationColorSchemeCollectionNode extends Node {
        private VariationColorSchemeCollection m_obj;

        /**
         * Constructs the node with a reference to its collection and an optional parent.
         *
         * @param obj    the owning collection
         * @param parent the parent node (may be null)
         */
        VariationColorSchemeCollectionNode(VariationColorSchemeCollection obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        /**
         * Constructs the node with a reference to its collection and no parent.
         *
         * @param obj the owning collection
         */
        VariationColorSchemeCollectionNode(VariationColorSchemeCollection obj) {
            this(obj, null);
        }

        /**
         * Indicates whether this node is the default.
         *
         * @return true if default; otherwise false
         */
        @Override
        boolean isDefault() {
            return this.m_obj.isDefault();
        }
    }
}
