package org.aspose.diagram;

/**
 * Mapper for LineExMapperVsdx class (Vsdx).
 */
class LineExMapperVsdx extends VsdxMapper {
    // Private fields
    private LineEx m_LineEx;

    // Public constructor
    LineExMapperVsdx(LineEx lineEx, VsdxXmlHelper xmlHelper) {
        super(lineEx.getNode(), xmlHelper);
        this.m_LineEx = lineEx;
    }

    // Protected methods
    @Override
    protected void readAttributes() {
        this.m_LineEx.setRndg(getXmlHelperR().readAttributeInt(VsdxConst.Themes.RNDG, this.m_LineEx.getRndg()));
        this.m_LineEx.setStart(getXmlHelperR().readAttributeInt(VsdxConst.Themes.START, this.m_LineEx.getStart()));
        this.m_LineEx.setStartSize(getXmlHelperR().readAttributeInt(VsdxConst.Themes.START_SIZE, ShareConst.INT_DEFAULT_));
        this.m_LineEx.setEnd(getXmlHelperR().readAttributeInt(VsdxConst.Themes.END, this.m_LineEx.getEnd()));
        this.m_LineEx.setEndSize(getXmlHelperR().readAttributeInt(VsdxConst.Themes.END_SIZE, ShareConst.INT_DEFAULT_));
        this.m_LineEx.setPattern(getXmlHelperR().readAttributeInt(VsdxConst.Themes.PATTERN, this.m_LineEx.getPattern()));
    }
}
