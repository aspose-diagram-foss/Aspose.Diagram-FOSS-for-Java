package org.aspose.diagram;

import java.util.ArrayList;

/**
 * Contains the document's color table. Each document contains a single color table,
 * which lists the 24 standard colors that are available for application to objects
 * such as shapes, text, and layers in the document.
 */
public class ColorEntryCollection extends Collection<ColorEntry> {

    // Private fields
    private Node m_Node;

    // Public Constructors
    ColorEntryCollection(Node parent) {
        this.m_Node = new ColorEntryCollectionNode(this, parent);
    }

    Node getNode() {
        return this.m_Node;
    }

    String getNodeName() {
        return DiagramConst.COLORS;
    }

    // Public methods
    /**
     * Add the Color object in the collection.
     *
     * @param color the ColorEntry to add
     * @return the index at which the color was added
     */
    @Override
    public int add(ColorEntry color) {
        color.getNode().setParent(getNode());
        this.getInnerList().add(color);

        int index = this.getInnerList().size() - 1;
        return index;
    }

    /**
     * Remove the Color object from the collection.
     *
     * @param color the ColorEntry to remove
     */
    public void remove(ColorEntry color) {
        // InnerList.Remove(color);
        this.getInnerList().remove(color);
    }

    /**
     * Retrieves a ColorEntry by its IX value.
     *
     * @param IX the IX identifier
     * @return the matching ColorEntry or null if not found
     */
    ColorEntry getColorEntry(int IX) {
        ColorEntry ret = null;
        for (ColorEntry color : this.getInnerList()) {
            if (color.getIX() == IX) {
                ret = color;
                break;
            }
        }
        return ret;
    }

    /**
     * Gets the IX identifier for a given HTML color string.
     *
     * @param htmlColor the HTML color string (e.g., "#FF0000")
     * @return the IX value corresponding to the color, or 0 if not found
     */
    int getIXByHtmlValue(String htmlColor) {
        int ret = 0;
        htmlColor = htmlColor.toUpperCase();
        for (ColorEntry entry : this.getInnerList()) {
            if (htmlColor.equals(MiscUtils.colorToString(entry.getColor()))) {
                ret = entry.getIX();
                break;
            }
        }
        return ret;
    }

    // Internal Class
    static class ColorEntryCollectionNode extends Node {

        // Private fields
        private ColorEntryCollection m_obj;

        // Public Constructors
        ColorEntryCollectionNode(ColorEntryCollection obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        ColorEntryCollectionNode(ColorEntryCollection obj) {
            this(obj, null);
        }

        // Public Properties (overridden)
        @Override
        boolean isDefault() {
            return this.m_obj.isDefault();
        }
    }
}
