package org.aspose.diagram;

/**
 * Mapper for EffectScheme class (Vsdx).
 */
class LinMapperVsdx extends VsdxMapper {
    // Private fields
    private Lin m_Lin;

    // Public constructor
    LinMapperVsdx(Lin lin, VsdxXmlHelper xmlHelper) {
        super(lin.getNode(), xmlHelper);
        this.m_Lin = lin;
    }

    @Override
    protected void readAttributes() {
        m_Lin.setAng(getXmlHelperR().readAttributeInt(VsdxConst.Themes.ANG, 0));
        m_Lin.setScaled(getXmlHelperR().readAttributeBool(VsdxConst.Themes.SCALED, BOOL.FALSE));
    }

    protected void fillKeyFunc() {
        // No implementation
    }

}
