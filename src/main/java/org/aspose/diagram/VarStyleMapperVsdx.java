package org.aspose.diagram;

/**
 * Mapper for VarStyleMapperVsdx class (Vsdx).
 */
class VarStyleMapperVsdx extends VsdxMapper {
    // Private fields
    private VarStyle m_VarStyle;

    // Public Constructors
    VarStyleMapperVsdx(VarStyle varStyle, VsdxXmlHelper xmlHelper) {
        super(varStyle.getNode(), xmlHelper);
        this.m_VarStyle = varStyle;
    }

    @Override
    protected void readAttributes() {
        m_VarStyle.setFillIdx(getXmlHelperR().readAttributeInt(VsdxConst.Themes.FILL_IDX, m_VarStyle.getFillIdx()));
        m_VarStyle.setLineIdx(getXmlHelperR().readAttributeInt(VsdxConst.Themes.LINE_IDX, m_VarStyle.getLineIdx()));
        m_VarStyle.setEffectIdx(getXmlHelperR().readAttributeInt(VsdxConst.Themes.EFFECT_IDX, m_VarStyle.getEffectIdx()));
        m_VarStyle.setFontIdx(getXmlHelperR().readAttributeInt(VsdxConst.Themes.FONT_IDX, m_VarStyle.getFontIdx()));
    }
}
