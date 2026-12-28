package org.aspose.diagram;

/**
 * Mapper for StyleSheetCollection class (Vsdx).
 */
class StyleSheetsMapperVsdx extends VsdxMapper {

    // Private fields
    private StyleSheetCollection m_styleSheets;
    private Diagram m_diagram;

    // Public constructor
    StyleSheetsMapperVsdx(Diagram diagram, StyleSheetCollection styleSheets, VsdxXmlHelper xmlHelper) {
        super(styleSheets.getNode(), xmlHelper);
        this.m_diagram = diagram;
        this.m_styleSheets = styleSheets;
    }

    @Override
    protected void readChildElements() throws Exception {
        NullableString element = new NullableString();
        element.setValue("");
        while (this.m_vsdxXmlHelperR.readElement(element, getNode().getNodeName())) {
            if (element.getValue().equals(StyleSheetConst.STYLE_SHEET)) {
                loadStyleSheet();
            }
        }
        this.m_styleSheets.setStyleSheetFromID();
    }

    void loadStyleSheet() throws Exception {
        StyleSheet styleSheet = new StyleSheet(this.m_styleSheets.getNode());
        new StyleSheetMapperVsdx(this.m_diagram, styleSheet, getXmlHelperR()).load();
        this.m_styleSheets.add(styleSheet);
    }
}
