package org.aspose.diagram;

/**
 * Mapper for Ln class (Vsdx).
 */
class LnMapperVsdx extends VsdxMapper {
    // Private fields
    private QkLn m_Ln;

    // Public Constructors
    LnMapperVsdx(QkLn ln, VsdxXmlHelper xmlHelper) {
        super(ln.getNode(), xmlHelper);
        this.m_Ln = ln;
    }

    // Protected methods

    @Override
    protected void readAttributes() {
        this.m_Ln.setLineWidth(getXmlHelperR().readAttributeInt(VsdxConst.Themes.W, 0));

        String sLineCap = getXmlHelperR().readAttribute(VsdxConst.Themes.CAP, ShareConst.EMPTY);
        if (sLineCap.length() > 0) {
            this.m_Ln.setLineCap(getLineCapValueFromString(sLineCap));
        }

        String sCompoundLineType = getXmlHelperR().readAttribute(VsdxConst.Themes.CMPD, ShareConst.EMPTY);
        if (sCompoundLineType.length() > 0) {
            this.m_Ln.setCompoundLineType(getCompoundLineTypeValueFromString(sCompoundLineType));
        }
    }

    @Override
    protected void readChildElements() throws Exception {
        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readElement(element, getNode().getNodeName())) {
            if (element.getValue().equals(VsdxConst.Themes.SOLID_FILL)) {
                loadSolidFill();
            } else if (element.getValue().equals(VsdxConst.Themes.PRST_DASH)) {
                loadPrstDash();
            }
        }
    }

    // Load

    void loadSolidFill() throws Exception {
        new SolidFillMapperVsdx(this.m_Ln.getSolidFill(), getXmlHelperR()).load();
    }

    void loadPrstDash() {
        String prstDash = getXmlHelperR().readAttribute(VsdxConst.Themes.VAL, ShareConst.EMPTY);
        this.m_Ln.setPrstDashType(getDashTypeValueFromString(prstDash));
    }


    private int getDashTypeValueFromString(String sValue) {
        switch (sValue) {
            case "Dot":
                return DashTypeValue.DOT;
            case "Dash":
                return DashTypeValue.DASH;
            case "LgDash":
                return DashTypeValue.LG_DASH;
            case "DashDot":
                return DashTypeValue.DASH_DOT;
            case "LgDashDot":
                return DashTypeValue.LG_DASH_DOT;
            case "LgDashDotDot":
                return DashTypeValue.LG_DASH_DOT_DOT;
            case "SysDash":
                return DashTypeValue.SYS_DASH;
            case "SysDot":
                return DashTypeValue.SYS_DOT;
            case "SysDashDot":
                return DashTypeValue.SYS_DASH_DOT;
            case "SysDashDotDot":
                return DashTypeValue.SYS_DASH_DOT_DOT;
            default:
                return DashTypeValue.SOLID;
        }
    }

    private int getCompoundLineTypeValueFromString(String sValue) {
        switch (sValue) {
            case "ddbl":
                return CompoundLineTypeValue.DDBL;
            case "thickThin":
                return CompoundLineTypeValue.THICK_THIN;
            case "thinThick":
                return CompoundLineTypeValue.THIN_THICK;
            case "tri":
                return CompoundLineTypeValue.TRI;
            default:
                return CompoundLineTypeValue.SNG;
        }
    }

    private int getLineCapValueFromString(String sValue) {
        switch (sValue) {
            case "flat":
                return LineCapValue.FLAT;
            case "sq":
                return LineCapValue.SQUARE;
            default:
                return LineCapValue.ROUND;
        }
    }
}
