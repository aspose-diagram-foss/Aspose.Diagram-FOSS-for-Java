package org.aspose.diagram;

/**
 * Mapper for EffectScheme class (Vsdx).
 */
class GradFillMapperVsdx extends VsdxMapper {
    // Private fields
    private GradFill m_GradFill;

    // Public Constructors
    GradFillMapperVsdx(GradFill gradFill, VsdxXmlHelper xmlHelper) {
        super(gradFill.getNode(), xmlHelper);
        this.m_GradFill = gradFill;
    }

    // Protected methods
    @Override
    protected void readAttributes() {
        String flipString = getXmlHelperR().readAttribute(VsdxConst.Themes.FLIP, "none");
        this.m_GradFill.setFlip(parseFlipValue(flipString));
        this.m_GradFill.setRotWithShape(getXmlHelperR().readAttributeBool(VsdxConst.Themes.ROT_WITH_SHAPE, BOOL.TRUE));
    }

    private int parseFlipValue(String flipString) {
        switch (flipString) {
            case "x":
            case "X":
                return FlipValue.X;
            case "y":
            case "Y":
                return FlipValue.Y;
            case "xy":
            case "XY":
                return FlipValue.XY;
            default:
                return FlipValue.NONE;
        }
    }

    @Override
    protected void readChildElements() throws Exception {
        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readElement(element, getNode().getNodeName())) {
            if (element.getValue().equals(VsdxConst.Themes.GS_LST)) {
                loadGsLst();
            } else if (element.getValue().equals(VsdxConst.Themes.LIN)) {
                loadLin();
            }
        }
    }

    // Load
    void loadGsLst() throws Exception {
        new GsLstMapperVsdx(this.m_GradFill.getGsLst(), getXmlHelperR()).load();
    }

    void loadLin() throws Exception {
        this.m_GradFill.setLin(new Lin(getNode()));
        new LinMapperVsdx(this.m_GradFill.getLin(), getXmlHelperR()).load();
    }
}
