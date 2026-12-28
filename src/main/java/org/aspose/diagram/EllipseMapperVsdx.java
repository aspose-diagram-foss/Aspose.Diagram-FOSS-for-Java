package org.aspose.diagram;

/**
 * Mapper for Ellipse class (Vsdx).
 */
class EllipseMapperVsdx extends VsdxMapperRow {
    private Ellipse m_Ellipse;

    EllipseMapperVsdx(Ellipse ellipse, VsdxXmlHelper xmlHelper) {
        super(ellipse.getNode(), xmlHelper);
        this.m_Ellipse = ellipse;
    }

    @Override
    protected void readChildElements() {
        NullableString element = new NullableString();
        element.setValue("");
        while (getXmlHelperR().readSectionElement(element, VsdxConst.ROW)) {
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
        m_Ellipse.setIX(getXmlHelperR().readAttributeInt(DGConst.IX, m_Ellipse.getIX()));
        m_Ellipse.setDel(getXmlHelperR().readAttributeBool(DGConst.DEL, m_Ellipse.getDel()));
    }

    void loadX() {
        loadValue(m_Ellipse.getX());
    }

    void loadY() {
        loadValue(m_Ellipse.getY());
    }

    void loadA() {
        loadValue(m_Ellipse.getA());
    }

    void loadB() {
        loadValue(m_Ellipse.getB());
    }

    void loadC() {
        loadValue(m_Ellipse.getC());
    }

    void loadD() {
        loadValue(m_Ellipse.getD());
    }
}
