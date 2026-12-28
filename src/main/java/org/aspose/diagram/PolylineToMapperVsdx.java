package org.aspose.diagram;

/**
 * Mapper for PolylineTo class (Vsdx).
 */
class PolylineToMapperVsdx extends VsdxMapperRow {

    // Private fields
    private PolylineTo m_PolylineTo;

    // Public constructor
    PolylineToMapperVsdx(PolylineTo polylineto, VsdxXmlHelper xmlHelper) {
        super(polylineto.getNode(), xmlHelper);
        this.m_PolylineTo = polylineto;
    }

    // Protected overridden methods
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
            }
        }
    }

    @Override
    protected void readAttributes() {
        m_PolylineTo.setIX(getXmlHelperR().readAttributeInt(DGConst.IX, m_PolylineTo.getIX()));
        m_PolylineTo.setDel(getXmlHelperR().readAttributeBool(DGConst.DEL, m_PolylineTo.getDel()));
    }

    // Load methods
    void loadX() {
        loadValue(m_PolylineTo.getX());
    }

    void loadY() {
        loadValue(m_PolylineTo.getY());
    }

    void loadA() {
        loadValue(m_PolylineTo.getA());
    }
}
