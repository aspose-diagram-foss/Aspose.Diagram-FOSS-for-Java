package org.aspose.diagram;

/**
 * Mapper for RelQuadBezTo class (Vsdx).
 */
class RelQuadBezToMapperVsdx extends VsdxMapperRow {

    private RelQuadBezTo m_RelQuadBezTo;

    RelQuadBezToMapperVsdx(RelQuadBezTo relQuadBezTo, VsdxXmlHelper xmlHelper) {
        super(relQuadBezTo.getNode(), xmlHelper);
        this.m_RelQuadBezTo = relQuadBezTo;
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
            }
        }
    }

    @Override
    protected void readAttributes() {
        m_RelQuadBezTo.setIX(getXmlHelperR().readAttributeInt(DGConst.IX, m_RelQuadBezTo.getIX()));
        m_RelQuadBezTo.setDel(getXmlHelperR().readAttributeBool(DGConst.DEL, m_RelQuadBezTo.getDel()));
    }

    void loadX() {
        loadValue(m_RelQuadBezTo.getX());
    }

    void loadY() {
        loadValue(m_RelQuadBezTo.getY());
    }

    void loadA() {
        loadValue(m_RelQuadBezTo.getA());
    }

    void loadB() {
        loadValue(m_RelQuadBezTo.getB());
    }
}
