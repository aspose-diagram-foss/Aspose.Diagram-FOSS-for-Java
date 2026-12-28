package org.aspose.diagram;

class ExpRelMoveTo {
    private RelMoveTo m_relmoveto;
    private XmlTextWriter m_writer;

    ExpRelMoveTo(RelMoveTo relmoveto, XmlTextWriter writer) {
        this.m_relmoveto = relmoveto;
        this.m_writer = writer;
    }

    void write() {
        m_writer.writeStartElement(VsdxConst.ROW);
        m_writer.writeAttributeString(VsdxConst.T, DGConst.GeomConst.REL_MOVE_TO);
        m_writer.writeAttribute(DGConst.IX, m_relmoveto.getIX());
        m_writer.writeBoolAttribute(DGConst.DEL, m_relmoveto.getDel());
        writeX();
        writeY();
        m_writer.writeEndElement();
    }

    void writeX() {
        m_writer.saveValue(DGConst.GeomConst.X, m_relmoveto.getX());
    }

    void writeY() {
        m_writer.saveValue(DGConst.GeomConst.Y, m_relmoveto.getY());
    }
}
