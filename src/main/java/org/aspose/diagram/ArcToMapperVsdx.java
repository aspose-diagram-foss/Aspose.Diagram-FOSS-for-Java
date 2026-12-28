package org.aspose.diagram;

/**
 * Mapper for ArcTo class (Vsdx).
 */
class ArcToMapperVsdx extends VsdxMapperRow {

    // Private fields
    private ArcTo m_ArcTo;

    // Public Constructors
    ArcToMapperVsdx(ArcTo arcto, VsdxXmlHelper xmlHelper) {
        super(arcto.getNode(), xmlHelper);
        this.m_ArcTo = arcto;
    }

    // Protected methods
    @Override
    protected void readChildElements() {
        NullableString element = new NullableString();
        element.setValue("");
        while (getVsdxXmlHelperR().readSectionElement(element, VsdxConst.ROW)) {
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
        m_ArcTo.setIX(getXmlHelperR().readAttributeInt(DGConst.IX, m_ArcTo.getIX()));
        m_ArcTo.setDel(getXmlHelperR().readAttributeBool(DGConst.DEL, m_ArcTo.getDel()));
    }


    // Private methods – Load
    void loadX() {
        loadValue(m_ArcTo.getX());
    }

    void loadY() {
        loadValue(m_ArcTo.getY());
    }

    void loadA() {
        loadValue(m_ArcTo.getA());
    }

}
