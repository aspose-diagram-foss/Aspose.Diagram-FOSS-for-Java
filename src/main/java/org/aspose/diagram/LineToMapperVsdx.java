package org.aspose.diagram;

/**
 * Mapper for LineTo class (Vsdx).
 */
class LineToMapperVsdx extends VsdxMapperRow {

    // Private fields
    private LineTo m_LineTo;

    // Public Constructors
    LineToMapperVsdx(LineTo lineto, VsdxXmlHelper xmlHelper) {
        super(lineto.getNode(), xmlHelper); // base constructor call
        this.m_LineTo = lineto;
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
            }
        }
    }

    @Override
    protected void readAttributes() {
        m_LineTo.setIX(getXmlHelperR().readAttributeInt(DGConst.IX, m_LineTo.getIX()));
        m_LineTo.setDel(getXmlHelperR().readAttributeBool(DGConst.DEL, m_LineTo.getDel()));
    }

    // Load methods
    void loadX() {
        loadValue(m_LineTo.getX());
    }

    void loadY() {
        loadValue(m_LineTo.getY());
    }

    
}
