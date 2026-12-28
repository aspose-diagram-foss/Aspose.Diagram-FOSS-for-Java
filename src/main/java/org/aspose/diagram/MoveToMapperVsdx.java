package org.aspose.diagram;

/**
 * Mapper for MoveTo class (Vsdx).
 */
class MoveToMapperVsdx extends VsdxMapperRow {

    // Private fields
    private MoveTo m_MoveTo;

    /**
     * Constructor.
     *
     * @param moveto    the MoveTo instance
     * @param xmlHelper the VsdxXmlHelper instance
     */
    MoveToMapperVsdx(MoveTo moveto, VsdxXmlHelper xmlHelper) {
        super(moveto.getNode(), xmlHelper);
        this.m_MoveTo = moveto;
    }

    // -------------------------------------------------------------------------
    // Protected methods (overrides)
    // -------------------------------------------------------------------------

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

    // -------------------------------------------------------------------------
    // Private methods – Load
    // -------------------------------------------------------------------------

    /**
     * Loads the X value.
     */
    void loadX() {
        loadValue(m_MoveTo.getX());
    }

    /**
     * Loads the Y value.
     */
    void loadY() {
        loadValue(m_MoveTo.getY());
    }

}
