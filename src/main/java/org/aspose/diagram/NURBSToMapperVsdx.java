package org.aspose.diagram;

/**
 * Mapper for NURBSTo class (Vsdx).
 */
class NURBSToMapperVsdx extends VsdxMapperRow {
    // Private fields
    private NURBSTo m_NURBSTo;

    // Public constructor
    NURBSToMapperVsdx(NURBSTo nurbsto, VsdxXmlHelper xmlHelper) {
        super(nurbsto.getNode(), xmlHelper);
        this.m_NURBSTo = nurbsto;
    }

    // Protected overridden methods
    @Override
    protected void readChildElements() {
        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readSectionElement(element, VsdxConst.ROW)) {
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
            } else if (DGConst.GeomConst.E.equals(val)) {
                loadE();
            }
        }
    }

    @Override
    protected void readAttributes() {
        this.m_NURBSTo.setIX(this.getXmlHelperR().readAttributeInt(DGConst.IX, this.m_NURBSTo.getIX()));
        this.m_NURBSTo.setDel(this.getXmlHelperR().readAttributeBool(DGConst.DEL, this.m_NURBSTo.getDel()));
    }

    // Load methods
    void loadX() {
        loadValue(this.m_NURBSTo.getX());
    }

    void loadY() {
        loadValue(this.m_NURBSTo.getY());
    }

    void loadA() {
        loadValue(this.m_NURBSTo.getA());
    }

    void loadB() {
        loadValue(this.m_NURBSTo.getB());
    }

    void loadC() {
        loadValue(this.m_NURBSTo.getC());
    }

    void loadD() {
        loadValue(this.m_NURBSTo.getD());
    }

    void loadE() {
        loadValue(this.m_NURBSTo.getE());
    }

}
