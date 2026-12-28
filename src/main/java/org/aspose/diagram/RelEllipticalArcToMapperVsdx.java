package org.aspose.diagram;

/**
 * Mapper for RelEllipticalArcTo class (Vsdx).
 */
class RelEllipticalArcToMapperVsdx extends VsdxMapperRow {

    // Private fields
    private RelEllipticalArcTo m_EllipticalArcTo;

    /**
     * Constructor.
     *
     * @param ellipticalarcto the RelEllipticalArcTo instance
     * @param xmlHelper       the VsdxXmlHelper instance
     */
    RelEllipticalArcToMapperVsdx(RelEllipticalArcTo ellipticalarcto, VsdxXmlHelper xmlHelper) {
        super(ellipticalarcto.getNode(), xmlHelper);
        this.m_EllipticalArcTo = ellipticalarcto;
    }

    /**
     * Reads child elements of the row.
     */
    @Override
    protected void readChildElements() {
        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readSectionElement(element, VsdxConst.ROW)) {
            String val = element.getValue();
            if (val.equals(DGConst.GeomConst.X)) {
                loadX();
            } else if (val.equals(DGConst.GeomConst.Y)) {
                loadY();
            } else if (val.equals(DGConst.GeomConst.A)) {
                loadA();
            } else if (val.equals(DGConst.GeomConst.B)) {
                loadB();
            } else if (val.equals(DGConst.GeomConst.C)) {
                loadC();
            } else if (val.equals(DGConst.GeomConst.D)) {
                loadD();
            }
        }
    }

    /**
     * Reads attributes of the row.
     */
    @Override
    protected void readAttributes() {
        this.m_EllipticalArcTo.setIX(
                getXmlHelperR().readAttributeInt(DGConst.IX, this.m_EllipticalArcTo.getIX()));
        this.m_EllipticalArcTo.setDel(
                getXmlHelperR().readAttributeBool(DGConst.DEL, this.m_EllipticalArcTo.getDel()));
    }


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
