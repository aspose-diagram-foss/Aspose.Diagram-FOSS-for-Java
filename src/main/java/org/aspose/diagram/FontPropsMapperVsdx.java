package org.aspose.diagram;

/**
 * Mapper for FontProps class (Vsdx).
 */
class FontPropsMapperVsdx extends VsdxMapper {
    private FontProps m_FontProps;

    FontPropsMapperVsdx(FontProps fontProps, VsdxXmlHelper xmlHelper) {
        super(fontProps.getNode(), xmlHelper);
        this.m_FontProps = fontProps;
    }

    @Override
    protected void readAttributes() {
        m_FontProps.setStyle(
            getXmlHelperR().readAttributeInt(VsdxConst.Themes.STYLE, m_FontProps.getStyle()));
    }

    @Override
    protected void readChildElements() throws Exception {
        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readElement(element, getNode().getNodeName())) {
            if (element.getValue().equals(VsdxConst.Themes.SRGB_CLR)) {
                loadRgbColor();
            } else if (element.getValue().equals(VsdxConst.Themes.SCHEME_COLOR)) {
                loadSchemeColor();
            }
        }
    }

    void loadSchemeColor() throws Exception {
        new SchemeColorMapperVsdx(m_FontProps.getSchemeColor(), getXmlHelperR()).load();
    }

    void loadRgbColor() {
        String sColor = getXmlHelperR().readAttribute(VsdxConst.Themes.VAL, ShareConst.EMPTY);
        if (sColor.length() > 0) {
            m_FontProps.setRgbClr(MiscUtils.colorFromString("#" + sColor));
        }
    }
}
