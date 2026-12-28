package org.aspose.diagram;

/**
 * Mapper for FontSchemeMapperVsdx class (Vsdx).
 */
class FontSchemeMapperVsdx extends VsdxMapper {
    private FontScheme m_FontScheme;

    FontSchemeMapperVsdx(FontScheme sheme, VsdxXmlHelper xmlHelper) {
        super(sheme.getNode(), xmlHelper);
        this.m_FontScheme = sheme;
    }

    @Override
    protected void readAttributes() {
        this.m_FontScheme.setName(getXmlHelperR().readAttribute(VsdxConst.Themes.NAME, this.m_FontScheme.getName()));
    }

    @Override
    protected void readChildElements() throws Exception {
        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readElement(element, getNode().getNodeName())) {
            if (element.getValue().equals(VsdxConst.Themes.SCHEME_ID)) {
                loadSchemeId();
            } else if (element.getValue().equals(VsdxConst.Themes.MAJOR_FONT)) {
                loadMajorFont();
            } else if (element.getValue().equals(VsdxConst.Themes.MINOR_FONT)) {
                loadMinorFont();
            }
        }
    }

    void loadSchemeId() {
        this.m_FontScheme.setSchemeID(getXmlHelperR().readAttributeInt(VsdxConst.Themes.SCHEME_ENUM, ShareConst.INT_DEFAULT));
    }

    void loadMajorFont() throws Exception {
        new TextFontCollectionMapperVsdx(this.m_FontScheme.getMajorFont(), getXmlHelperR()).load();
    }

    void loadMinorFont() throws Exception {
        new TextFontCollectionMapperVsdx(this.m_FontScheme.getMinorFont(), getXmlHelperR()).load();
    }
}
