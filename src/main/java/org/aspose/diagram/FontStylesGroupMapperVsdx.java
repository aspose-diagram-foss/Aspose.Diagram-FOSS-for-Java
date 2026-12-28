package org.aspose.diagram;

/**
 * Mapper for FontStylesGroup class (Vsdx).
 */
class FontStylesGroupMapperVsdx extends VsdxMapper {
    // Private fields
    private FontStylesGroup m_FontStylesGroup;

    // Public Constructors
    FontStylesGroupMapperVsdx(FontStylesGroup fontStylesGroup, VsdxXmlHelper xmlHelper) {
        super(fontStylesGroup.getNode(), xmlHelper);
        this.m_FontStylesGroup = fontStylesGroup;
    }

    // Protected methods
    @Override
    protected void readChildElements() throws Exception {
        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readElement(element, getNode().getNodeName())) {
            if (element.getValue().equals(VsdxConst.Themes.FONT_STYLES)) {
                loadFontStyles();
            } else if (element.getValue().equals(VsdxConst.Themes.CONNECTOR_FONT_STYLES)) {
                loadConnectorFontStyles();
            }
        }
    }

    // Load
    void loadFontStyles() throws Exception {
        new FontPropsCollectionMapperVsdx(m_FontStylesGroup.getFontStyles(), getXmlHelperR()).load();
    }

    void loadConnectorFontStyles() throws Exception {
        new FontPropsCollectionMapperVsdx(m_FontStylesGroup.getConnectorFontStyles(), getXmlHelperR()).load();
    }
}
