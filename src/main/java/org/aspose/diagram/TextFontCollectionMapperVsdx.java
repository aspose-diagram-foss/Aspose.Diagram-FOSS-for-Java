package org.aspose.diagram;

/**
 * Mapper for FontSchemeMapperVsdx class (Vsdx).
 */
class TextFontCollectionMapperVsdx extends VsdxMapper {
    // Private fields
    private TextFontCollection m_TextFontCollection;

    // Public Constructors
    TextFontCollectionMapperVsdx(TextFontCollection textFontCollection, VsdxXmlHelper xmlHelper) {
        super(textFontCollection.getNode(), xmlHelper);
        this.m_TextFontCollection = textFontCollection;
    }

    // Protected methods
    @Override
    protected void readChildElements() {
        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readElement(element, getNode().getNodeName())) {
            if (element.getValue().equals(VsdxConst.Themes.LATIN)) {
                loadLatin();
            } else if (element.getValue().equals(VsdxConst.Themes.EA)) {
                loadEa();
            } else if (element.getValue().equals(VsdxConst.Themes.CS)) {
                loadCs();
            } else if (element.getValue().equals(VsdxConst.Themes.FONT)) {
                loadFont();
            }
        }
    }

    // Load methods
    void loadLatin() {
        m_TextFontCollection.setLatin(getXmlHelperR().readAttribute(VsdxConst.Themes.TYPEFACE, ""));
    }

    void loadEa() {
        m_TextFontCollection.setEa(getXmlHelperR().readAttribute(VsdxConst.Themes.TYPEFACE, ""));
    }

    void loadCs() {
        m_TextFontCollection.setCs(getXmlHelperR().readAttribute(VsdxConst.Themes.TYPEFACE, ""));
    }

    void loadFont() {
        TextFont font = new TextFont();
        font.setScript(getXmlHelperR().readAttribute(VsdxConst.Themes.SCRIPT, ""));
        font.setTypeface(getXmlHelperR().readAttribute(VsdxConst.Themes.TYPEFACE, ""));
        font.setIX(m_TextFontCollection.add(font));
    }
}
