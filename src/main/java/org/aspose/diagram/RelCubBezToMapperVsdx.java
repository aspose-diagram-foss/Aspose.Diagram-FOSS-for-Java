package org.aspose.diagram;

/**
 * Mapper for RelCubBezTo class (Vsdx).
 */
class RelCubBezToMapperVsdx extends VsdxMapperRow {

    // Private fields
    private RelCubBezTo m_RelCubBezTo;

    /**
     * Constructor.
     *
     * @param relCubBezTo the RelCubBezTo instance
     * @param xmlHelper   the VsdxXmlHelper instance
     */
    RelCubBezToMapperVsdx(RelCubBezTo relCubBezTo, VsdxXmlHelper xmlHelper) {
        super(relCubBezTo.getNode(), xmlHelper);
        this.m_RelCubBezTo = relCubBezTo;
    }

    /**
     * Reads child elements of the row.
     */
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

    /**
     * Reads attributes of the row.
     */
    @Override
    protected void readAttributes() {
        m_RelCubBezTo.setIX(getXmlHelperR().readAttributeInt(DGConst.IX, m_RelCubBezTo.getIX()));
        m_RelCubBezTo.setDel(getXmlHelperR().readAttributeBool(DGConst.DEL, m_RelCubBezTo.getDel()));
    }



    void loadX() {
        loadValue(m_RelCubBezTo.getX());
    }

    void loadY() {
        loadValue(m_RelCubBezTo.getY());
    }

    void loadA() {
        loadValue(m_RelCubBezTo.getA());
    }

    void loadB() {
        loadValue(m_RelCubBezTo.getB());
    }

    void loadC() {
        loadValue(m_RelCubBezTo.getC());
    }

    void loadD() {
        loadValue(m_RelCubBezTo.getD());
    }


}
