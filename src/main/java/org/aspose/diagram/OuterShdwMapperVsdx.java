package org.aspose.diagram;

import java.util.regex.Pattern;

/**
 * Mapper for OuterShdw class (Vsdx).
 */
class OuterShdwMapperVsdx extends VsdxMapper {
    // Private fields
    private OuterShdw m_OuterShdw;

    // Public Constructors
    OuterShdwMapperVsdx(OuterShdw outerShdw, VsdxXmlHelper xmlHelper) {
        super(outerShdw.getNode(), xmlHelper);
        this.m_OuterShdw = outerShdw;
    }

    // Protected methods
    @Override
    protected void readAttributes() {
        String blurrad = getXmlHelperR().readAttribute(VsdxConst.Themes.BLUR_RAD, ShareConst.EMPTY);
        if (blurrad != null && blurrad.length() != 0) {
            m_OuterShdw.setBlur(PalFormatter.parseInt(blurrad));
        }

        String dist = getXmlHelperR().readAttribute(VsdxConst.Themes.DIST, ShareConst.EMPTY);
        if (dist != null && dist.length() != 0) {
            m_OuterShdw.setDistance(PalFormatter.parseInt(dist));
        }

        String dir = getXmlHelperR().readAttribute(VsdxConst.Themes.DIR, ShareConst.EMPTY);
        if (dir != null && dir.length() != 0) {
            m_OuterShdw.setDir(PalFormatter.parseInt(dir));
        }

        String rs = getXmlHelperR().readAttribute(VsdxConst.Themes.ROT_WITH_SHAPE, ShareConst.EMPTY);
        m_OuterShdw.setRotWithShape(!"0".equals(rs));

        String kx = getXmlHelperR().readAttribute(VsdxConst.Themes.KX, ShareConst.EMPTY);
        if (kx != null && kx.length() != 0) {
            m_OuterShdw.setKx(PalFormatter.parseInt(kx));
        }

        String ky = getXmlHelperR().readAttribute(VsdxConst.Themes.KY, ShareConst.EMPTY);
        if (ky != null && ky.length() != 0) {
            m_OuterShdw.setKy(PalFormatter.parseInt(ky));
        }

        String sx = getXmlHelperR().readAttribute(VsdxConst.Themes.SX, ShareConst.EMPTY);
        if (sx != null && sx.length() != 0) {
            Pattern reg = Pattern.compile("-?[0-9]+(\\.[0-9]+)?%");
            if (reg.matcher(sx).matches()) {
                m_OuterShdw.setSx(Double.parseDouble(sx.replace("%", "")) / 100d);
            }
        }

        String sy = getXmlHelperR().readAttribute(VsdxConst.Themes.SY, ShareConst.EMPTY);
        if (sy != null && sy.length() != 0) {
            Pattern reg = Pattern.compile("-?[0-9]+(\\.[0-9]+)?%");
            if (reg.matcher(sy).matches()) {
                m_OuterShdw.setSy(Double.parseDouble(sy.replace("%", "")) / 100d);
            }
        }
    }

    @Override
    protected void readChildElements() throws Exception {
        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readElement(element, getNode().getNodeName())) {
            if (element.getValue().equals(VsdxConst.Themes.SCHEME_COLOR)) {
                loadSchemeColor();
            } else if (element.getValue().equals(VsdxConst.Themes.SRGB_CLR)) {
                loadSrgbClr();
            } else if (element.getValue().equals(VsdxConst.Themes.ALPHA)) {
                loadAlpha();
            }
        }
    }

    // Load methods
    void loadSchemeColor() throws Exception {
        new SchemeColorMapperVsdx(m_OuterShdw.getSchemeColor(), getXmlHelperR()).load();
    }

    void loadSrgbClr() {
        String sColor = getXmlHelperR().readAttribute(VsdxConst.Themes.VAL, ShareConst.EMPTY);
        if (sColor.length() > 0) {
            m_OuterShdw.setRgbClr(MiscUtils.colorFromString("#" + sColor));
        }

        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readElement(element, VsdxConst.Themes.SRGB_CLR)) {
            if (element.getValue().equals(VsdxConst.Themes.ALPHA)) {
                String sAlpha = getXmlHelperR().readAttribute(VsdxConst.Themes.VAL, ShareConst.EMPTY);
                if (sAlpha.length() > 0) {
                    double alpha = PalFormatter.parseInt(sAlpha) / 100000d;
                    m_OuterShdw.setRgbClr(
                        Color.fromArgb((int) (alpha * 255), m_OuterShdw.getRgbClr()));
                }
            }
        }
    }

    void loadAlpha() {
        String sColor = getXmlHelperR().readAttribute(VsdxConst.Themes.VAL, ShareConst.EMPTY);
        if (sColor.length() > 0) {
            m_OuterShdw.setAlpha(PalFormatter.parseInt(sColor));
        }
    }
}
