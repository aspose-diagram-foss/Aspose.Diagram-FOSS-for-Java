package org.aspose.diagram;

/**
 * Mapper for SplineStart class (Vsdx).
 * <p>
 */
class SplineStartMapperVsdx extends VsdxMapperRow {

    // Private fields
    private SplineStart m_SplineStart;

    /**
     * Constructs a new mapper.
     *
     * @param splinestart the spline start shape
     * @param xmlHelper   the XML helper
     */
    SplineStartMapperVsdx(SplineStart splinestart, VsdxXmlHelper xmlHelper) {
        super(splinestart.getNode(), xmlHelper);
        this.m_SplineStart = splinestart;
    }


    @Override
    protected void readChildElements() {
        NullableString element = new NullableString();
        element.setValue("");
        while (getXmlHelperR().readSectionElement(element, VsdxConst.ROW)) {
            String val = element.getValue();
            if (DGConst.GeomConst.X.equals(val)) {
                loadX();
            } else if (DGConst.GeomConst.Y.equals(val)) {
                loadY();
            } else if (DGConst.GeomConst.A.equals(val)) {
                loadA();
            } else if (DGConst.GeomConst.B.equals(val)) {
                loadB();
            } else if (DGConst.GeomConst.C.equals(val)) {
                loadC();
            } else if (DGConst.GeomConst.D.equals(val)) {
                loadD();
            }
        }
    }

    @Override
    protected void readAttributes() {
        m_SplineStart.setIX(getXmlHelperR().readAttributeInt(DGConst.IX, m_SplineStart.getIX()));
        m_SplineStart.setDel(getXmlHelperR().readAttributeBool(DGConst.DEL, m_SplineStart.getDel()));
    }


    void loadX() {
        loadValue(m_SplineStart.getX());
    }

    void loadY() {
        loadValue(m_SplineStart.getY());
    }

    void loadA() {
        loadValue(m_SplineStart.getA());
    }

    void loadB() {
        loadValue(m_SplineStart.getB());
    }

    void loadC() {
        loadValue(m_SplineStart.getC());
    }

    void loadD() {
        loadValue(m_SplineStart.getD());
    }

}
