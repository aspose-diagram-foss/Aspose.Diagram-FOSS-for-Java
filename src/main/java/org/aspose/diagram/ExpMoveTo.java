package org.aspose.diagram;

class ExpMoveTo {
    private MoveTo m_moveto;
    private XmlTextWriter m_writer;

    ExpMoveTo(MoveTo moveto, XmlTextWriter writer) {
        this.m_moveto = moveto;
        this.m_writer = writer;
    }

    void write() {
        m_writer.writeStartElement(VsdxConst.ROW);
        m_writer.writeAttributeString(VsdxConst.T, DGConst.GeomConst.MOVE_TO);
        m_writer.writeAttribute(DGConst.IX, m_moveto.getIX());
        m_writer.writeBoolAttribute(DGConst.DEL, m_moveto.getDel());
        writeX();
        writeY();
        m_writer.writeEndElement();
    }

    void writeX() {
        m_writer.saveValue(DGConst.GeomConst.X, m_moveto.getX());
    }

    void writeY() {
        m_writer.saveValue(DGConst.GeomConst.Y, m_moveto.getY());
    }
}
