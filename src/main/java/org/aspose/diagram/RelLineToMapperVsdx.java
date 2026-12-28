package org.aspose.diagram;

/**
 * Mapper for RelLineTo class (Vsdx).
 */
class RelLineToMapperVsdx extends VsdxMapperRow {

    // Private fields
    private RelLineTo m_LineTo;

    // Public Constructors
    /** Mapper for RelLineTo class (Vsdx). */
    RelLineToMapperVsdx(RelLineTo lineto, VsdxXmlHelper xmlHelper) {
        super(lineto.getNode(), xmlHelper);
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

    // Private methods - Load
    void loadX() {
        loadValue(m_LineTo.getX());
    }

    void loadY() {
        loadValue(m_LineTo.getY());
    }

    
}
