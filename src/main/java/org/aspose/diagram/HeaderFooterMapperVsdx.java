package org.aspose.diagram;

/**
 * Mapper for HeaderFooter class (vsdx).
 */
class HeaderFooterMapperVsdx extends VsdxMapper {

    // Private fields
    private HeaderFooter m_HeaderFooter;

    // Public Constructors
    HeaderFooterMapperVsdx(HeaderFooter headerFooter, VsdxXmlHelper xmlHelper) {
        super(headerFooter.getNode(), xmlHelper);
        this.m_HeaderFooter = headerFooter;
    }

    // Protected methods
    @Override
    protected void readChildElements() {
        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readElement(element, getNode().getNodeName())) {
            switch (element.getValue()) {
                case HeaderFooterConst.HEADER_MARGIN:
                    loadHeaderMargin();
                    break;
                case HeaderFooterConst.FOOTER_MARGIN:
                    loadFooterMargin();
                    break;
                case HeaderFooterConst.HEADER_LEFT:
                    loadHeaderLeft();
                    break;
                case HeaderFooterConst.HEADER_CENTER:
                    loadHeaderCenter();
                    break;
                case HeaderFooterConst.HEADER_RIGHT:
                    loadHeaderRight();
                    break;
                case HeaderFooterConst.FOOTER_LEFT:
                    loadFooterLeft();
                    break;
                case HeaderFooterConst.FOOTER_CENTER:
                    loadFooterCenter();
                    break;
                case HeaderFooterConst.FOOTER_RIGHT:
                    loadFooterRight();
                    break;
                case HeaderFooterConst.HEADER_FOOTER_FONT:
                    loadHeaderFooterFont();
                    break;
                default:
                    // No action for unknown elements
                    break;
            }
        }
    }

    @Override
    protected void readAttributes() {
        m_HeaderFooter.setHeaderFooterColor(
                MiscUtils.colorFromString(
                        getXmlHelperR().readAttribute(HeaderFooterConst.HEADER_FOOTER_COLOR, ShareConst.COLOR_RGB)));
    }

    // Load methods
    void loadHeaderMargin() {
        m_HeaderFooter.getHeaderMargin().setUnit(
                MiscUtils.measureFromString(
                        getXmlHelperR().readAttribute(HeaderFooterConst.UNIT,
                                MiscUtils.stringFromMeasure(m_HeaderFooter.getHeaderMargin().getUnit()))));
        m_HeaderFooter.getHeaderMargin().setValue(getXmlHelperR().readDoubleValue());
    }

    void loadFooterMargin() {
        m_HeaderFooter.getFooterMargin().setUnit(
                MiscUtils.measureFromString(
                        getXmlHelperR().readAttribute(HeaderFooterConst.UNIT,
                                MiscUtils.stringFromMeasure(m_HeaderFooter.getFooterMargin().getUnit()))));
        m_HeaderFooter.getFooterMargin().setValue(getXmlHelperR().readDoubleValue());
    }

    void loadHeaderLeft() {
        m_HeaderFooter.setHeaderLeft(getXmlHelperR().readTextValue());
    }

    void loadHeaderCenter() {
        m_HeaderFooter.setHeaderCenter(getXmlHelperR().readTextValue());
    }

    void loadHeaderRight() {
        m_HeaderFooter.setHeaderRight(getXmlHelperR().readTextValue());
    }

    void loadFooterLeft() {
        m_HeaderFooter.setFooterLeft(getXmlHelperR().readTextValue());
    }

    void loadFooterCenter() {
        m_HeaderFooter.setFooterCenter(getXmlHelperR().readTextValue());
    }

    void loadFooterRight() {
        m_HeaderFooter.setFooterRight(getXmlHelperR().readTextValue());
    }

    void loadHeaderFooterFont() {
        HeaderFooterFont hff = m_HeaderFooter.getHeaderFooterFont();
        hff.setHeight(getXmlHelperR().readAttributeInt(HeaderFooterConst.HEIGHT, hff.getHeight()));
        hff.setWidth(getXmlHelperR().readAttributeInt(HeaderFooterConst.WIDTH, hff.getWidth()));
        hff.setEscapement(getXmlHelperR().readAttributeInt(HeaderFooterConst.ESCAPEMENT, hff.getEscapement()));
        hff.setOrientation(getXmlHelperR().readAttributeInt(HeaderFooterConst.ORIENTATION, hff.getOrientation()));
        hff.setWeight(getXmlHelperR().readAttributeInt(HeaderFooterConst.WEIGHT, hff.getHeight()));
        hff.setItalic(getXmlHelperR().readAttributeBool(HeaderFooterConst.ITALIC, hff.getItalic()));
        hff.setUnderline(getXmlHelperR().readAttributeBool(HeaderFooterConst.UNDERLINE, hff.getUnderline()));
        hff.setStrikeOut(getXmlHelperR().readAttributeBool(HeaderFooterConst.STRIKE_OUT, hff.getStrikeOut()));
        hff.setCharSet(getXmlHelperR().readAttributeLong(HeaderFooterConst.CHAR_SET, hff.getCharSet()));
        hff.setOutPrecision(getXmlHelperR().readAttributeLong(HeaderFooterConst.OUT_PRECISION, hff.getOutPrecision()));
        hff.setClipPrecision(getXmlHelperR().readAttributeLong(HeaderFooterConst.CLIP_PRECISION, hff.getClipPrecision()));
        hff.setQuality(getXmlHelperR().readAttributeLong(HeaderFooterConst.QUALITY, hff.getQuality()));
        hff.setPitchAndFamily(getXmlHelperR().readAttributeLong(HeaderFooterConst.PITCH_AND_FAMILY, hff.getPitchAndFamily()));
        hff.setFaceName(getXmlHelperR().readAttribute(HeaderFooterConst.FACE_NAME, hff.getFaceName()));
    }

}
