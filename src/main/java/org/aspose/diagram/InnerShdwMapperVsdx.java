package org.aspose.diagram;

/**
 * Mapper for InnerShdw class (Vsdx).
 */
class InnerShdwMapperVsdx extends VsdxMapper {
    // Private fields
    private InnerShdw m_InnerShdw;

    // Public constructor
    InnerShdwMapperVsdx(InnerShdw outerShdw, VsdxXmlHelper xmlHelper) {
        super(outerShdw.getNode(), xmlHelper);
        this.m_InnerShdw = outerShdw;
    }

    // Protected overridden methods
    @Override
    protected void readAttributes() {
        String blurrad = getXmlHelperR().readAttribute(VsdxConst.Themes.BLUR_RAD, ShareConst.EMPTY);
        if (blurrad != null && blurrad.length() != 0) {
            this.m_InnerShdw.m_BlurRadius = PalFormatter.parseInt(blurrad);
        }

        String dist = getXmlHelperR().readAttribute(VsdxConst.Themes.DIST, ShareConst.EMPTY);
        if (dist != null && dist.length() != 0) {
            this.m_InnerShdw.m_Distance = PalFormatter.parseInt(dist);
        }

        String dir = getXmlHelperR().readAttribute(VsdxConst.Themes.DIR, ShareConst.EMPTY);
        if (dir != null && dir.length() != 0) {
            this.m_InnerShdw.m_Direction = PalFormatter.parseInt(dir);
        }
    }

    @Override
    protected void readChildElements() throws Exception {
        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readElement(element, getNode().getNodeName())) {
            if (VsdxConst.Themes.SCHEME_COLOR.equals(element.getValue())) {
                loadSchemeColor();
            } else if (VsdxConst.Themes.SRGB_CLR.equals(element.getValue())) {
                loadSrgbClr();
            } else if (VsdxConst.Themes.ALPHA.equals(element.getValue())) {
                loadAlpha();
            }
        }
    }

    // Load methods
    void loadSchemeColor() throws Exception {
        new SchemeColorMapperVsdx(this.m_InnerShdw.getSchemeColor(), getXmlHelperR()).load();
    }

    void loadSrgbClr() {
        String sColor = getXmlHelperR().readAttribute(VsdxConst.Themes.VAL, ShareConst.EMPTY);
        if (sColor.length() > 0) {
            this.m_InnerShdw.setRgbClr(MiscUtils.colorFromString("#" + sColor));
        }
    }

    void loadAlpha() {
        String sColor = getXmlHelperR().readAttribute(VsdxConst.Themes.VAL, ShareConst.EMPTY);
        if (sColor.length() > 0) {
            this.m_InnerShdw.setAlpha(PalFormatter.parseInt(sColor));
        }
    }
}
