package org.aspose.diagram;

/**
 * Contains a color table entry. Each color table entry specifies a standard color that is
 * available for objects such as shapes, text, and layers in the document.
 */
public class ColorEntry {

    // Private fields
    private Node m_Node;
    private Color m_Color = null;
    private int m_IX = ShareConst.INT_DEFAULT;

    // Public Constructors

    /**
     * Constructor.
     */
    public ColorEntry() {
        this(null);
    }

    ColorEntry(Node parent) {
        m_Node = new ColorEntryNode(this, parent);
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return DiagramConst.COLOR_ENTRY;
    }

    /**
     * Is default state of object
     */
    boolean isDefault() {
        return getColor() == null && getIX() == ShareConst.INT_DEFAULT;
    }

    /**
     * Required int. The zero-based index of the element within its parent element.
     *
     * @return required int. The zero-based index of the element within its parent element.
     */
    public int getIX() {
        return m_IX;
    }

    /**
     * Sets the ix.
     *
     * @param value the new ix.
     */
    public void setIX(int value) {
        m_IX = value;
    }

    /**
     * Represents an ARGB color.
     *
     * @return an ARGB color.
     */
    public Color getColor() {
        return m_Color;
    }

    /**
     * Sets an ARGB color.
     *
     * @param value the new ARGB color.
     */
    public void setColor(Color value) {
        m_Color = value;
    }

    // ------------------------------------------------------------------------
    // ------------------------------------------------------------------------
    static class ColorEntryNode extends Node {

        // Private fields
        private ColorEntry m_obj;

        ColorEntryNode(ColorEntry obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        ColorEntryNode(ColorEntry obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }

        @Override
        protected String getInternalPath() {
            return super.getInternalPath() + String.format(ShareConst.INDEX, m_obj.getIX());
        }
    }
}
