package org.aspose.diagram;

/**
 * Mapper for StyleProp class (Vsdx).
 */
class StylePropMapperVsdx extends VsdxMapper {

    // Private fields
    private StyleProp m_StyleProp;

    // Public Constructors
    StylePropMapperVsdx(StyleProp styleprop, VsdxXmlHelper xmlHelper) {
        super(styleprop.getNode(), xmlHelper);
        this.m_StyleProp = styleprop;
    }

    void loadChildElements(String value) {
        switch (value) {
            case DGConst.StylePropConst.ENABLE_LINE_PROPS:
                loadEnableLineProps();
                break;
            case DGConst.StylePropConst.ENABLE_FILL_PROPS:
                loadEnableFillProps();
                break;
            case DGConst.StylePropConst.ENABLE_TEXT_PROPS:
                loadEnableTextProps();
                break;
            case DGConst.StylePropConst.HIDE_FOR_APPLY:
                loadHideForApply();
                break;
            default:
                // No action for other values
                break;
        }
    }

    void loadEnableLineProps() {
        loadValue(m_StyleProp.getEnableLineProps());
    }

    void loadEnableFillProps() {
        loadValue(m_StyleProp.getEnableFillProps());
    }

    void loadEnableTextProps() {
        loadValue(m_StyleProp.getEnableTextProps());
    }

    void loadHideForApply() {
        loadValue(m_StyleProp.getHideForApply());
    }

   
}
