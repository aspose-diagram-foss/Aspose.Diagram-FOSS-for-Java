package org.aspose.diagram;

class ExpInfiniteLine {
    private InfiniteLine m_line;
    private XmlTextWriter m_writer;

    ExpInfiniteLine(InfiniteLine line, XmlTextWriter writer) {
        this.m_line = line;
        this.m_writer = writer;
    }

    void write() {
        m_writer.writeStartElement(VsdxConst.ROW);
        m_writer.writeAttributeString(VsdxConst.T, DGConst.GeomConst.INFINITE_LINE);
        m_writer.writeAttribute(DGConst.IX, m_line.getIX());
        m_writer.writeBoolAttribute(DGConst.DEL, m_line.getDel());
        writeX();
        writeY();
        writeA();
        writeB();
        m_writer.writeEndElement();
    }

    void writeX() {
        m_writer.saveValue(DGConst.GeomConst.X, m_line.getX());
    }

    void writeY() {
        m_writer.saveValue(DGConst.GeomConst.Y, m_line.getY());
    }

    void writeA() {
        m_writer.saveValue(DGConst.GeomConst.A, m_line.getA());
    }

    void writeB() {
        m_writer.saveValue(DGConst.GeomConst.B, m_line.getB());
    }
}
