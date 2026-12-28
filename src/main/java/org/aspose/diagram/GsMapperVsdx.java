package org.aspose.diagram;

/**
 * Mapper for gs class (Vsdx).
 */
class GsMapperVsdx extends VsdxMapper {
    // Private fields
    private Gs m_Gs;

    // Public Constructors
    GsMapperVsdx(Gs gradFill, VsdxXmlHelper xmlHelper) {
        super(gradFill.getNode(), xmlHelper);
        this.m_Gs = gradFill;
    }

    // Protected methods
    @Override
    protected void readAttributes() {
        this.m_Gs.setPos(getXmlHelperR().readAttributeInt(VsdxConst.Themes.POS, 0));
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

    // Load
    void loadRgbColor() {
        String sColor = getXmlHelperR().readAttribute(VsdxConst.Themes.VAL, ShareConst.EMPTY);
        if (sColor.length() > 0) {
            this.m_Gs.setRgbClr(MiscUtils.colorFromString("#" + sColor));
        }
    }

    void loadSchemeColor() throws Exception {
        new SchemeColorMapperVsdx(this.m_Gs.getSchemeColor(), getXmlHelperR()).load();
    }
}
