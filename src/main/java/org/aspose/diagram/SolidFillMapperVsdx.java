package org.aspose.diagram;

/**
 * Mapper for EffectScheme class (Vsdx).
 */
class SolidFillMapperVsdx extends VsdxMapper {
    // Private fields
    private SolidFill m_SolidFill;

    // Public constructor
    SolidFillMapperVsdx(SolidFill solidFill, VsdxXmlHelper xmlHelper) {
        super(solidFill.getNode(), xmlHelper);
        this.m_SolidFill = solidFill;
    }

    // Protected overridden method
    @Override
    protected void readChildElements() throws Exception {
        NullableString element = new NullableString();
        element.setValue("");
        // some element exist
        while (m_vsdxXmlHelperR.readElement(element, getNode().getNodeName())) {
            if (element.getValue().equals(VsdxConst.Themes.SRGB_CLR)) {
                loadRgbColor();
            } else if (element.getValue().equals(VsdxConst.Themes.SCHEME_COLOR)) {
                loadSchemeColor();
            }
        }
    }

    // Load methods
    void loadRgbColor() {
        String sColor = getXmlHelperR().readAttribute(VsdxConst.Themes.VAL, ShareConst.EMPTY);
        if (sColor.length() > 0) {
            m_SolidFill.setRgbClr(MiscUtils.colorFromString("#" + sColor));
        }
    }

    void loadSchemeColor() throws Exception {
        new SchemeColorMapperVsdx(m_SolidFill.getSchemeColor(), getXmlHelperR()).load();
    }

    void loadScrgbClr() {
    }

    void loadHslClr() {
    }

    void loadSysClr() {
    }

    void loadPrstClr() {
    }
}
