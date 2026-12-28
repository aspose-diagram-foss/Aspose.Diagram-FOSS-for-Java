package org.aspose.diagram;

/**
 */
class ExpRelLineTo {
    private RelLineTo m_rellineto;
    private XmlTextWriter m_writer;

    /**
     *
     * @param rellineto the RelLineTo instance
     * @param writer    the XmlTextWriter instance
     */
    ExpRelLineTo(RelLineTo rellineto, XmlTextWriter writer) {
        this.m_rellineto = rellineto;
        this.m_writer = writer;
    }

    /**
     * Writes the RelLineTo element.
     */
    void write() {
        m_writer.writeStartElement(VsdxConst.ROW);
        m_writer.writeAttributeString(VsdxConst.T, DGConst.GeomConst.REL_LINE_TO);
        m_writer.writeAttribute(DGConst.IX, m_rellineto.getIX());
        m_writer.writeBoolAttribute(DGConst.DEL, m_rellineto.getDel());
        writeX();
        writeY();
        m_writer.writeEndElement();
    }

    /**
     * Writes the X attribute.
     */
    void writeX() {
        m_writer.saveValue(DGConst.GeomConst.X, m_rellineto.getX());
    }

    /**
     * Writes the Y attribute.
     */
    void writeY() {
        m_writer.saveValue(DGConst.GeomConst.Y, m_rellineto.getY());
    }
}
