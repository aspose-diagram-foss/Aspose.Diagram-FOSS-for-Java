package org.aspose.diagram;

/**
 * Contains elements that control style behavior, such as whether a style includes text, line, and fill attributes.
 */
public class StyleProp {

    // Private fields
    private int m_Del = ShareConst.BOOL_DEFAULT;
    private Node m_Node;
    private BoolValue m_EnableLineProps = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_EnableFillProps = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_EnableTextProps = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_HideForApply = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);

    /**
     * Internal constructor in C#; package-private in Java.
     */
    StyleProp(Node parent) {
        m_Node = new StylePropNode(this, parent);
    }

    // -----------------------------------------------------------------
    // -----------------------------------------------------------------

    /**
     * Gets the underlying Node.
     */
    Node getNode() {
        return m_Node;
    }

    /**
     * Gets the node name constant.
     */
    String getNodeName() {
        return DGConst.StylePropConst.STYLE_PROP;
    }

    /**
     * Indicates whether the object is in its default state.
     */
    boolean isDefault() {
        return m_Del == ShareConst.BOOL_DEFAULT &&
               m_EnableLineProps.isDefault() &&
               m_EnableFillProps.isDefault() &&
               m_EnableTextProps.isDefault() &&
               m_HideForApply.isDefault();
    }

    /**
     * A flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     *
     * @return a flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     */
    public int getDel() {
        return m_Del;
    }

    /**
     * Sets the flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     *
     * @param value the new flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     */
    public void setDel(int value) {
        m_Del = value;
    }

    /**
     * Gets the BoolValue that specifies whether a style includes line properties.
     *
     * @return the BoolValue that specifies whether a style includes line properties.
     */
    public BoolValue getEnableLineProps() {
        return m_EnableLineProps;
    }

    /**
     * Gets the BoolValue that specifies whether a style includes fill properties.
     *
     * @return the BoolValue that specifies whether a style includes fill properties.
     */
    public BoolValue getEnableFillProps() {
        return m_EnableFillProps;
    }

    /**
     * Gets the BoolValue that specifies whether a style includes text properties.
     *
     * @return the BoolValue that specifies whether a style includes text properties.
     */
    public BoolValue getEnableTextProps() {
        return m_EnableTextProps;
    }

    /**
     * Gets the BoolValue that specifies where a style is shown in the Microsoft Visio user interface.
     *
     * @return the BoolValue that specifies where a style is shown in the Microsoft Visio user interface.
     */
    public BoolValue getHideForApply() {
        return m_HideForApply;
    }


    /**
     * Internal class in C#; package-private in Java.
     */
    static class StylePropNode extends Node {
        private StyleProp m_obj;

        /**
         * Constructor matching the C# internal StylePropNode(StyleProp obj, Node parent).
         */
        StylePropNode(StyleProp obj, Node parent) {
            super(obj.getNodeName(), parent);
            m_obj = obj;
        }

        /**
         * Constructor matching the C# internal StylePropNode(StyleProp obj).
         */
        StylePropNode(StyleProp obj) {
            this(obj, null);
        }

        /**
         * Overrides the IsDefault property from Node.
         */
        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }
    }
}
