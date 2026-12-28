package org.aspose.diagram;

/**
 * Mapper for EllipticalArcTo class (Vsdx).
 */
class EllipticalArcToMapperVsdx extends VsdxMapperRow {

    // Private fields
    private EllipticalArcTo m_EllipticalArcTo;

    /**
     * Constructor.
     *
     * @param ellipticalarcto the EllipticalArcTo instance
     * @param xmlHelper       the VsdxXmlHelper instance
     */
    EllipticalArcToMapperVsdx(EllipticalArcTo ellipticalarcto, VsdxXmlHelper xmlHelper) {
        super(ellipticalarcto.getNode(), xmlHelper);
        this.m_EllipticalArcTo = ellipticalarcto;
    }

    // -------------------------------------------------------------------------
    // Protected overridden methods
    // -------------------------------------------------------------------------

    @Override
    protected void readChildElements() {
        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readSectionElement(element, VsdxConst.ROW)) {
            if (element.getValue().equals(DGConst.GeomConst.X)) {
                loadX();
            } else if (element.getValue().equals(DGConst.GeomConst.Y)) {
                loadY();
            } else if (element.getValue().equals(DGConst.GeomConst.A)) {
                loadA();
            } else if (element.getValue().equals(DGConst.GeomConst.B)) {
                loadB();
            } else if (element.getValue().equals(DGConst.GeomConst.C)) {
                loadC();
            } else if (element.getValue().equals(DGConst.GeomConst.D)) {
                loadD();
            }
        }
    }

    @Override
    protected void readAttributes() {
        // IX property
        this.m_EllipticalArcTo.setIX(
                getXmlHelperR().readAttributeInt(DGConst.IX, this.m_EllipticalArcTo.getIX()));
        // Del property
        this.m_EllipticalArcTo.setDel(
                getXmlHelperR().readAttributeBool(DGConst.DEL, this.m_EllipticalArcTo.getDel()));
    }

    // -------------------------------------------------------------------------
    // Private load methods
    // -------------------------------------------------------------------------

    void loadX() {
        loadValue(this.m_EllipticalArcTo.getX());
    }

    void loadY() {
        loadValue(this.m_EllipticalArcTo.getY());
    }

    void loadA() {
        loadValue(this.m_EllipticalArcTo.getA());
    }

    void loadB() {
        loadValue(this.m_EllipticalArcTo.getB());
    }

    void loadC() {
        loadValue(this.m_EllipticalArcTo.getC());
    }

    void loadD() {
        loadValue(this.m_EllipticalArcTo.getD());
    }

}
