package org.aspose.diagram;

/**
 * Contains list of VarStyle objects.
 * <p>
 * </p>
 */
class VarStyleCollection extends Collection<VarStyle> {
    private Node m_Node;

    /**
     * Constructs a VarStyleCollection with the specified parent node.
     *
     * @param parent the parent Node
     */
    VarStyleCollection(Node parent) {
        this.m_Node = parent;
    }

    /**
     * Adds the varStyle object to the collection and returns its index.
     *
     * @param varStyle the VarStyle to add
     * @return the index at which the varStyle was added
     */
    int add(VarStyle varStyle) {
        if (varStyle.getNode() != null) {
            varStyle.getNode().setParent(this.m_Node);
        }
        super.add(varStyle);
        // Return the index of the newly added element
        int index = super.size() - 1;
        return index;
    }

    /**
     * Removes the specified varStyle object from the collection.
     *
     * @param varStyle the VarStyle to remove
     */
    void remove(VarStyle varStyle) {
        super.remove(varStyle);
    }

    /**
     * Retrieves a VarStyle from the collection whose IX matches the supplied value.
     *
     * @param ix the IX value to search for
     * @return the matching VarStyle, or {@code null} if none is found
     */
    VarStyle getVarStyleByIX(int ix) {
        for (VarStyle itemVarStyle : this) {
            if (itemVarStyle.getIX() == ix) {
                return itemVarStyle;
            }
        }
        return null;
    }
}
