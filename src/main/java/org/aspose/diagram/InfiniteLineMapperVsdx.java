package org.aspose.diagram;

/**
 * Mapper for InfiniteLine class (Vsdx).
 */
class InfiniteLineMapperVsdx extends VsdxMapperRow {

    // Private fields
    private InfiniteLine m_InfiniteLine;

    // Public Constructors
    InfiniteLineMapperVsdx(InfiniteLine infiniteline, VsdxXmlHelper xmlHelper) {
        super(infiniteline.getNode(), xmlHelper);
        this.m_InfiniteLine = infiniteline;
    }

    // Protected methods
    @Override
    protected void readChildElements() {
        NullableString element = new NullableString();
        element.setValue("");
        while (this.m_vsdxXmlHelperR.readSectionElement(element, VsdxConst.ROW)) {
            if (DGConst.GeomConst.X.equals(element.getValue())) {
                loadX();
            } else if (DGConst.GeomConst.Y.equals(element.getValue())) {
                loadY();
            } else if (DGConst.GeomConst.A.equals(element.getValue())) {
                loadA();
            } else if (DGConst.GeomConst.B.equals(element.getValue())) {
                loadB();
            }
        }
    }

    @Override
    protected void readAttributes() {
        this.m_InfiniteLine.setIX(this.getXmlHelperR().readAttributeInt(DGConst.IX, this.m_InfiniteLine.getIX()));
        this.m_InfiniteLine.setDel(this.getXmlHelperR().readAttributeBool(DGConst.DEL, this.m_InfiniteLine.getDel()));
    }

    // Private methods – Load
    void loadX() {
        loadValue(this.m_InfiniteLine.getX());
    }

    void loadY() {
        loadValue(this.m_InfiniteLine.getY());
    }

    void loadA() {
        loadValue(this.m_InfiniteLine.getA());
    }

    void loadB() {
        loadValue(this.m_InfiniteLine.getB());
    }

}
