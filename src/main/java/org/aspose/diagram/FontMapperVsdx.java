package org.aspose.diagram;

/**
 * Mapper for Font class (Vsdx).
 */
class FontMapperVsdx extends VsdxMapper {

    private Font m_Font;

    FontMapperVsdx(Font font, VsdxXmlHelper xmlHelper) {
        super(font.getNode(), xmlHelper);
        this.m_Font = font;
    }

    @Override
    protected void readAttributes() {
        m_Font.setID(getXmlHelperR().readAttributeInt(DiagramConst.ID, m_Font.getID()));
        m_Font.setName(getXmlHelperR().readAttribute(DiagramConst.NAME_U, m_Font.getName()));
        m_Font.setUnicodeRanges(getXmlHelperR().readAttribute(DiagramConst.UNICODE_RANGES, m_Font.getUnicodeRanges()));
        m_Font.setCharSets(getXmlHelperR().readAttribute(DiagramConst.CHAR_SETS, m_Font.getCharSets()));
        m_Font.setPanos(getXmlHelperR().readAttribute(DiagramConst.PANOSE_VSDX, m_Font.getPanos()));
        m_Font.setFlags(getXmlHelperR().readAttributeInt(DiagramConst.FLAGS, m_Font.getFlags()));
    }
}
