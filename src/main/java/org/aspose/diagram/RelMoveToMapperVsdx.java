package org.aspose.diagram;

/**
 * Mapper for RelMoveTo class (Vsdx).
 */
class RelMoveToMapperVsdx extends VsdxMapperRow {
    // private field
    private RelMoveTo m_MoveTo;

    /**
     * Constructor.
     *
     * @param moveto    the RelMoveTo instance
     * @param xmlHelper the VsdxXmlHelper instance
     */
    RelMoveToMapperVsdx(RelMoveTo moveto, VsdxXmlHelper xmlHelper) {
        super(moveto.getNode(), xmlHelper);
        this.m_MoveTo = moveto;
    }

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
        m_MoveTo.setIX(getXmlHelperR().readAttributeInt(DGConst.IX, m_MoveTo.getIX()));
        m_MoveTo.setDel(getXmlHelperR().readAttributeBool(DGConst.DEL, m_MoveTo.getDel()));
    }

    void loadX() {
        loadValue(m_MoveTo.getX());
    }

    void loadY() {
        loadValue(m_MoveTo.getY());
    }
}
