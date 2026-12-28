package org.aspose.diagram;

/**
 * Mapper for SplineKnot class (Vsdx).
 */
class SplineKnotMapperVsdx extends VsdxMapperRow {

    // Private fields
    private SplineKnot m_SplineKnot;

    // Public Constructors
    SplineKnotMapperVsdx(SplineKnot splineKnot, VsdxXmlHelper xmlHelper) {
        super(splineKnot.getNode(), xmlHelper);
        this.m_SplineKnot = splineKnot;
    }

    // Protected methods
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
        m_SplineKnot.setIX(getXmlHelperR().readAttributeInt(DGConst.IX, m_SplineKnot.getIX()));
        m_SplineKnot.setDel(getXmlHelperR().readAttributeBool(DGConst.DEL, m_SplineKnot.getDel()));
    }

    // Load methods
    void loadX() {
        loadValue(m_SplineKnot.getX());
    }

    void loadY() {
        loadValue(m_SplineKnot.getY());
    }

    void loadA() {
        loadValue(m_SplineKnot.getA());
    }

    
}
