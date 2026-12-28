package org.aspose.diagram;

/**
 * Mapper for EffectScheme class (Vsdx).
 */
class PattFillMapperVsdx extends VsdxMapper {
    // Private fields
    private PattFill m_PattFill;
    private boolean isFg;

    // Public constructor
    PattFillMapperVsdx(PattFill solidFill, VsdxXmlHelper xmlHelper) {
        super(solidFill.getNode(), xmlHelper);
        this.m_PattFill = solidFill;
    }

    @Override
    protected void readChildElements() throws Exception {
        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readElement(element, getNode().getNodeName())) {
            if (VsdxConst.Themes.FG_CLR.equals(element.getValue())) {
                loadFgClr();
            } else if (VsdxConst.Themes.BG_CLR.equals(element.getValue())) {
                loadBgClr();
            } else if (VsdxConst.Themes.BG_CLR.equals(element.getValue())) {
                loadBgClr();
            } else if (VsdxConst.Themes.SRGB_CLR.equals(element.getValue())) {
                loadRgbColor();
            } else if (VsdxConst.Themes.SCHEME_COLOR.equals(element.getValue())) {
                loadSchemeColor();
            }
        }
    }

    void loadFgClr() {
        this.isFg = true;
    }

    void loadBgClr() {
        this.isFg = false;
    }

    void loadRgbColor() {
        String sColor = getXmlHelperR().readAttribute(VsdxConst.Themes.VAL, ShareConst.EMPTY);
        if (sColor.length() > 0) {
            if (isFg) {
                m_PattFill.setFgClr_Color(MiscUtils.colorFromString("#" + sColor));
            } else {
                m_PattFill.setBgClr_Color(MiscUtils.colorFromString("#" + sColor));
            }
        }
    }

    void loadSchemeColor() throws Exception {
        if (isFg) {
            new SchemeColorMapperVsdx(m_PattFill.getFgClr_SchemeColor(), getXmlHelperR()).load();
        } else {
            new SchemeColorMapperVsdx(m_PattFill.getBgClr_SchemeColor(), getXmlHelperR()).load();
        }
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
