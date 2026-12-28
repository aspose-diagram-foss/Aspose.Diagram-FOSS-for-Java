package org.aspose.diagram;

/**
 * Contains a collection of Font elements.
 */
public class FontCollection extends Collection<Font> {

    private Node m_Node;

    /** Constructor. */
    FontCollection(Node parent) {
        this.m_Node = new FontCollectionNode(this, parent);
    }

    /** Constructor. */
    public FontCollection() {
        this(null);
    }

    /**
     * Adds the Font object to the collection and returns its index.
     *
     * @param font the Font to add
     * @return the index of the added Font
     */
    public int addFont(Font font) {
        font.getNode().setParent(getNode());

        getInnerList().add(font);

        int index = getInnerList().size() - 1;
        return index;
    }

    /**
     * Removes the Font object from the collection.
     *
     * @param font the Font to remove
     */
    public void removeFont(Font font) {
        getInnerList().remove(font);
    }

    /**
     * Gets the Font element with the specified ID.
     *
     * @param ID the ID of the Font
     * @return the matching Font, or null if not found
     */
    public Font getFont(int ID) {
        Font ret = null;
        for (Object obj : getInnerList()) {
            Font item = (Font) obj;
            if (item.getID() == ID) {
                ret = item;
                break;
            }
        }
        return ret;
    }

    /**
     * Gets the Font element with the specified name.
     *
     * @param name the name of the Font
     * @return the matching Font, or null if not found
     */
    Font getFontByName(String name) {
        Font ret = null;
        for (Object obj : getInnerList()) {
            Font item = (Font) obj;
            if (item.getName().equals(name)) {
                ret = item;
                break;
            }
        }
        return ret;
    }

    /**
     * Gets the underlying Node.
     *
     * @return the Node associated with this collection
     */
    Node getNode() {
        return m_Node;
    }

    /**
     * Gets the node name used for this collection.
     *
     * @return the node name constant
     */
    String getNodeName() {
        return DiagramConst.FACE_NAMES;
    }

    /**
     * Node implementation for FontCollection.
     */
    static class FontCollectionNode extends Node {

        private FontCollection m_obj;

        /**
         * Constructor.
         *
         * @param obj    the owning FontCollection
         * @param parent the parent Node
         */
        FontCollectionNode(FontCollection obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        /**
         * Constructor.
         *
         * @param obj the owning FontCollection
         */
        FontCollectionNode(FontCollection obj) {
            this(obj, null);
        }

        /**
         * Indicates whether the collection is the default.
         *
         * @return true if the collection is default; otherwise false
         */
        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }
    }
}
