package org.aspose.diagram;

import java.util.regex.Pattern;

/**
 * Mapper for Reflection class (Vsdx).
 */
class ReflectionMapperVsdx extends VsdxMapper {
    // Private fields
    private Reflection m_Reflection;

    // Constructors
    /** Mapper for Reflection class (Vsdx). */
    ReflectionMapperVsdx(Reflection outerShdw, VsdxXmlHelper xmlHelper) {
        super(outerShdw.getNode(), xmlHelper);
        this.m_Reflection = outerShdw;
    }

    // Protected methods
    @Override
    protected void readAttributes() {
        // TODO: have many attributes
        String blurrad = getXmlHelperR().readAttribute(VsdxConst.Themes.BLUR_RAD, ShareConst.EMPTY);
        if (blurrad != null && blurrad.length() != 0) {
            m_Reflection.setBlur(PalFormatter.parseInt(blurrad));
        }

        String dist = getXmlHelperR().readAttribute(VsdxConst.Themes.DIST, ShareConst.EMPTY);
        if (dist != null && dist.length() != 0) {
            m_Reflection.setDistance(PalFormatter.parseInt(dist));
        }

        String dir = getXmlHelperR().readAttribute(VsdxConst.Themes.DIR, ShareConst.EMPTY);
        if (dir != null && dir.length() != 0) {
            m_Reflection.setDir(PalFormatter.parseInt(dir));
        }

        String rs = getXmlHelperR().readAttribute(VsdxConst.Themes.ROT_WITH_SHAPE, ShareConst.EMPTY);
        boolean rotWithShape = !"0".equals(rs);
        m_Reflection.setRotWithShape(rotWithShape);

        String kx = getXmlHelperR().readAttribute(VsdxConst.Themes.KX, ShareConst.EMPTY);
        if (kx != null && kx.length() != 0) {
            m_Reflection.setKx(PalFormatter.parseInt(kx));
        }

        String ky = getXmlHelperR().readAttribute(VsdxConst.Themes.KY, ShareConst.EMPTY);
        if (ky != null && ky.length() != 0) {
            m_Reflection.setKy(PalFormatter.parseInt(ky));
        }

        Pattern regPercentage = Pattern.compile("-?[0-9]+(\\.[0-9]+)?%");
        String sx = getXmlHelperR().readAttribute(VsdxConst.Themes.SX, ShareConst.EMPTY);
        if (sx != null && sx.length() != 0) {
            if (regPercentage.matcher(sx).find()) {
                m_Reflection.setSx(Double.parseDouble(sx.substring(0, sx.length() - 1)) / 100d);
            }
        }

        String sy = getXmlHelperR().readAttribute(VsdxConst.Themes.SY, ShareConst.EMPTY);
        if (sy != null && sy.length() != 0) {
            if (regPercentage.matcher(sy).find()) {
                m_Reflection.setSy(Double.parseDouble(sx.substring(0, sy.length() - 1)) / 100d);
            }
        }

        String fadeDir = getXmlHelperR().readAttribute(VsdxConst.Themes.FADE_DIR, ShareConst.EMPTY);
        if (fadeDir != null && fadeDir.length() != 0) {
            m_Reflection.setFadeDir(PalFormatter.parseInt(fadeDir));
        }

        Pattern regPositiveFixedPercentage = Pattern.compile("((100)|([0-9][0-9]?))(\\.[0-9][0-9]?)?%");
        String stA = getXmlHelperR().readAttribute(VsdxConst.Themes.ST_A, ShareConst.EMPTY);
        if (stA != null && stA.length() != 0) {
            if (regPositiveFixedPercentage.matcher(stA).find()) {
                m_Reflection.setStA(Double.parseDouble(stA.substring(0, stA.length() - 1)) / 100d);
            }
        }

        String endA = getXmlHelperR().readAttribute(VsdxConst.Themes.END_A, ShareConst.EMPTY);
        if (endA != null && endA.length() != 0) {
            if (regPositiveFixedPercentage.matcher(endA).find()) {
                m_Reflection.setEndA(Double.parseDouble(endA.substring(0, endA.length() - 1)) / 100d);
            }
        }

        String stPos = getXmlHelperR().readAttribute(VsdxConst.Themes.ST_POS, ShareConst.EMPTY);
        if (stPos != null && stPos.length() != 0) {
            if (regPositiveFixedPercentage.matcher(stPos).find()) {
                m_Reflection.setStPos(Double.parseDouble(stPos.substring(0, stPos.length() - 1)) / 100d);
            }
        }

        String endPos = getXmlHelperR().readAttribute(VsdxConst.Themes.END_POS, ShareConst.EMPTY);
        if (endPos != null && endPos.length() != 0) {
            if (regPositiveFixedPercentage.matcher(endPos).find()) {
                m_Reflection.setEndPos(Double.parseDouble(endPos.substring(0, endPos.length() - 1)) / 100d);
            }
        }
    }

    @Override
    protected void readChildElements() throws Exception {
        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readElement(element, getNode().getNodeName())) {
            String val = element.getValue();
            if (VsdxConst.Themes.SCHEME_COLOR.equals(val)) {
                loadSchemeColor();
            } else if (VsdxConst.Themes.SRGB_CLR.equals(val)) {
                loadSrgbClr();
            } else if (VsdxConst.Themes.ALPHA.equals(val)) {
                loadAlpha();
            }
        }
    }

    // Load methods
    void loadSchemeColor() throws Exception {
        new SchemeColorMapperVsdx(m_Reflection.getSchemeColor(), getXmlHelperR()).load();
    }

    void loadSrgbClr() {
        String sColor = getXmlHelperR().readAttribute(VsdxConst.Themes.VAL, ShareConst.EMPTY);
        if (sColor.length() > 0) {
            m_Reflection.setRgbClr(MiscUtils.colorFromString("#" + sColor));
        }
    }

    void loadAlpha() {
        String sColor = getXmlHelperR().readAttribute(VsdxConst.Themes.VAL, ShareConst.EMPTY);
        if (sColor.length() > 0) {
            m_Reflection.setAlpha(PalFormatter.parseInt(sColor));
        }
    }
}
