package org.aspose.diagram;

/**
 * Mapper for SchemeColor class (Vsdx).
 */
class SchemeColorMapperVsdx extends VsdxMapper {
    // Private fields
    private SchemeColor m_SchemeColor;

    // Public Constructors
    SchemeColorMapperVsdx(SchemeColor schemeColor, VsdxXmlHelper xmlHelper) {
        super(schemeColor.getNode(), xmlHelper);
        this.m_SchemeColor = schemeColor;
    }

    // Protected methods

    @Override
    protected void readAttributes() {
        String stringColorValue = getXmlHelperR().readAttribute(VsdxConst.Themes.VAL, ShareConst.EMPTY);
        this.m_SchemeColor.setSchemeClr(getSchemeColorValueFromString(stringColorValue));
    }

    @Override
    protected void readChildElements() {
        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readElement(element, getNode().getNodeName())) {
            if (element.getValue().equals(VsdxConst.Themes.ALPHA)) {
                loadAlpha();
            } else if (element.getValue().equals(VsdxConst.Themes.SAT_MOD)) {
                loadSatMod();
            } else if (element.getValue().equals(VsdxConst.Themes.LUM_MOD)) {
                loadLumMod();
            } else if (element.getValue().equals(VsdxConst.Themes.SHADE)) {
                loadShade();
            } else if (element.getValue().equals(VsdxConst.Themes.TINT)) {
                loadTint();
            }
        }
    }

    // Load methods

    void loadAlpha() {
        String val = getXmlHelperR().readAttribute(VsdxConst.Themes.VAL, ShareConst.EMPTY);
        if (val != null && val.length() != 0) {
            this.m_SchemeColor.setAlpha(PalFormatter.parseInt(val));
        }
    }

    void loadSatMod() {
        String val = getXmlHelperR().readAttribute(VsdxConst.Themes.VAL, ShareConst.EMPTY);
        if (val != null && val.length() != 0) {
            this.m_SchemeColor.setSatMod(PalFormatter.parseInt(val));
        }
    }

    void loadLumMod() {
        String val = getXmlHelperR().readAttribute(VsdxConst.Themes.VAL, ShareConst.EMPTY);
        if (val != null && val.length() != 0) {
            this.m_SchemeColor.setLumMod(PalFormatter.parseInt(val));
        }
    }

    void loadShade() {
        String val = getXmlHelperR().readAttribute(VsdxConst.Themes.VAL, ShareConst.EMPTY);
        if (val != null && val.length() != 0) {
            this.m_SchemeColor.setShade(PalFormatter.parseInt(val));
        }
    }

    void loadTint() {
        String val = getXmlHelperR().readAttribute(VsdxConst.Themes.VAL, ShareConst.EMPTY);
        if (val != null && val.length() != 0) {
            this.m_SchemeColor.setTint(PalFormatter.parseInt(val));
        }
    }

    private int getSchemeColorValueFromString(String sValue) {
        switch (sValue) {
            case "accent1":
                return SchemeColorValue.ACCENT1;
            case "accent2":
                return SchemeColorValue.ACCENT2;
            case "accent3":
                return SchemeColorValue.ACCENT3;
            case "accent4":
                return SchemeColorValue.ACCENT4;
            case "accent5":
                return SchemeColorValue.ACCENT5;
            case "accent6":
                return SchemeColorValue.ACCENT6;
            case "bg1":
                return SchemeColorValue.BG1;
            case "bg2":
                return SchemeColorValue.BG2;
            case "dk1":
                return SchemeColorValue.DK1;
            case "dk2":
                return SchemeColorValue.DK2;
            case "folHlink":
                return SchemeColorValue.FOL_HLINK;
            case "hlink":
                return SchemeColorValue.HLINK;
            case "lt1":
                return SchemeColorValue.LT1;
            case "lt2":
                return SchemeColorValue.LT2;
            case "tx1":
                return SchemeColorValue.TX1;
            case "tx2":
                return SchemeColorValue.TX2;
            default:
                return SchemeColorValue.PH_CLR;
        }
    }
}
