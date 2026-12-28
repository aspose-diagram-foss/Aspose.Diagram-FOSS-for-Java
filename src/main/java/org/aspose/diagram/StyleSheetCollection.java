package org.aspose.diagram;

import java.util.ArrayList;
import java.util.Objects;

/**
 * Collection of StyleSheets.
 */
public class StyleSheetCollection extends Collection<StyleSheet> {

    private Node m_Node;

    /**
     * Constructs a StyleSheetCollection with the given parent node.
     * (C# internal; package-private in Java)
     *
     * @param parent the parent node
     */
    StyleSheetCollection(Node parent) {
        this.m_Node = new StyleSheetCollectionNode(this, parent);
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
        return DiagramConst.STYLE_SHEETS;
    }

    /**
     * Adds a StyleSheet to the collection.
     * (C# new int Add(StyleSheet) → public int add(StyleSheet))
     *
     * @param item the StyleSheet to add
     * @return the index at which the item was added
     */
    public int add(StyleSheet item) {
        // item.Node.Parent = Node;
        item.getNode().setParent(this.getNode());
        this.getInnerList().add(item);
        int index = this.getInnerList().size() - 1;
        return index;
    }

    /**
     * Removes a StyleSheet from the collection.
     *
     * @param item the StyleSheet to remove
     */
    public void remove(StyleSheet item) {
        this.getInnerList().remove(item);
    }

    /**
     * Retrieves a StyleSheet by its ID.
     *
     * @param ID the identifier
     * @return the matching StyleSheet or null
     */
    public StyleSheet getStyleSheet(int ID) {
        StyleSheet ret = null;
        if (ID != ShareConst.INT_DEFAULT_) {
            for (StyleSheet styleSheet : this.getInnerList()) {
                if (styleSheet.getID() == ID) {
                    ret = styleSheet;
                    break;
                }
            }
        }
        return ret;
    }

    /**
     * Retrieves a StyleSheet by its name (or universal name).
     *
     * @param name the name to search for
     * @return the matching StyleSheet or null
     */
    StyleSheet getStyleSheet(String name) {
        if (name == null || name.length() == 0) {
            return null;
        }
        StyleSheet ret = null;
        for (StyleSheet styleSheet : this.getInnerList()) {
            if ((styleSheet.getName() != null && styleSheet.getName().equals(name))
                    || (styleSheet.getNameU() != null && styleSheet.getNameU().equals(name))) {
                ret = styleSheet;
                break;
            }
        }
        return ret;
    }

    /**
     * Determines whether the collection contains the given StyleSheet.
     *
     * @param styleSheet the StyleSheet to test
     * @return true if present, false otherwise
     */
    public boolean contains(StyleSheet styleSheet) {
        return this.getInnerList().contains(styleSheet);
    }

    /**
     * Determines whether a StyleSheet with the given ID exists in the collection.
     *
     * @param id the ID to test
     * @return true if present, false otherwise
     */
    boolean containsID(int id) {
        boolean ret = false;
        for (StyleSheet styleSheet : this.getInnerList()) {
            if (styleSheet.getID() == id) {
                ret = true;
                break;
            }
        }
        return ret;
    }

    /**
     * Determines whether a StyleSheet with the given name exists in the collection.
     *
     * @param name the name to test
     * @return true if present, false otherwise
     */
    boolean containsName(String name) {
        boolean ret = false;
        if (name != null && !name.isEmpty()) {
            for (StyleSheet styleSheet : this.getInnerList()) {
                if (name.equals(styleSheet.getName())) {
                    ret = true;
                    break;
                }
            }
        }
        return ret;
    }

    /**
     * Determines whether a StyleSheet with the given universal name exists in the collection.
     *
     * @param nameU the universal name to test
     * @return true if present, false otherwise
     */
    boolean containsNameU(String nameU) {
        boolean ret = false;
        if (nameU != null && !nameU.isEmpty()) {
            for (StyleSheet styleSheet : this.getInnerList()) {
                if (nameU.equals(styleSheet.getNameU())) {
                    ret = true;
                    break;
                }
            }
        }
        return ret;
    }

    /**
     * Finds a StyleSheet in the collection that has the same ID, Name and NameU as the supplied style.
     *
     * @param style the style to compare with
     * @return the matching StyleSheet ID or -1 if none found
     */
    int getEqualStyleID(StyleSheet style) {
        int ret = -1;
        if (style != null) {
            for (StyleSheet styleSheet : this.getInnerList()) {
                if (styleSheet.getID() == style.getID()
                        && Objects.equals(styleSheet.getName(), style.getName())
                        && Objects.equals(styleSheet.getNameU(), style.getNameU())) {
                    ret = styleSheet.getID();
                    break;
                }
            }
        }
        return ret;
    }

    /**
     * Sets the FontName property on each Char of each StyleSheet based on the diagram's fonts.
     */
    void setFontName() {
        Diagram diagram = getDiagram();
        if (diagram != null) {
            for (StyleSheet styleSheet : this.getInnerList()) {
                for (Char ch : styleSheet.getChars()) {
                    Font font = diagram.getFonts().getFont(ch.getFont().getValue());
                    if (font != null) {
                        // ch.FontName.Value = diagram.Fonts.GetFont(ch.Font.Value).Name;
                        ch.getFontName().setValue(diagram.getFonts().getFont(ch.getFont().getValue()).getName());
                    }
                }
            }
        }
    }

    /**
     * Retrieves the parent Diagram instance.
     *
     * @return the Diagram or null
     */
    Diagram getDiagram() {
        Diagram.DiagramNode diagramNode = (Diagram.DiagramNode) this.getNode().getParent();
        return (Diagram) diagramNode.getObj();
    }

    /**
     * Resolves FillStyle, LineStyle and TextStyle references from their stored IDs.
     */
    void setStyleSheetFromID() {
        for (StyleSheet styleSheet : this.getInnerList()) {
            styleSheet.setFillStyle(getStyleSheet(styleSheet.getFillStyle_()));
            styleSheet.setLineStyle(getStyleSheet(styleSheet.getLineStyle_()));
            styleSheet.setTextStyle(getStyleSheet(styleSheet.getTextStyle_()));
        }
    }

    /**
     * Nested class representing the collection node in the diagram hierarchy.
     */
    static class StyleSheetCollectionNode extends Node {

        private StyleSheetCollection m_obj;

        /**
         * Constructs a node with the given collection and parent.
         *
         * @param obj    the owning collection
         * @param parent the parent node
         */
        StyleSheetCollectionNode(StyleSheetCollection obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        /**
         * Constructs a node with the given collection and no parent.
         *
         * @param obj the owning collection
         */
        StyleSheetCollectionNode(StyleSheetCollection obj) {
            this(obj, null);
        }

        /**
         * Indicates whether this node represents a default collection.
         *
         * @return true if default, false otherwise
         */
        @Override
        boolean isDefault() {
            return this.m_obj.isDefault();
        }
    }
}
