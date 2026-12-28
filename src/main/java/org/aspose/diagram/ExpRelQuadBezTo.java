package org.aspose.diagram;

class ExpRelQuadBezTo {
    private RelQuadBezTo m_bezto;
    private XmlTextWriter m_writer;

    ExpRelQuadBezTo(RelQuadBezTo bezto, XmlTextWriter writer) {
        this.m_bezto = bezto;
        this.m_writer = writer;
    }

    void write() {
        m_writer.writeStartElement(VsdxConst.ROW);
        m_writer.writeAttributeString(VsdxConst.T, DGConst.GeomConst.REL_QUAD_BEZ_TO);
        m_writer.writeAttribute(DGConst.IX, m_bezto.getIX());
        m_writer.writeBoolAttribute(DGConst.DEL, m_bezto.getDel());
        writeX();
        writeY();
        writeA();
        writeB();
        m_writer.writeEndElement();
    }

    void writeX() {
        m_writer.saveValue(DGConst.GeomConst.X, m_bezto.getX());
    }

    void writeY() {
        m_writer.saveValue(DGConst.GeomConst.Y, m_bezto.getY());
    }

    void writeA() {
        m_writer.saveValue(DGConst.GeomConst.A, m_bezto.getA());
    }

    void writeB() {
        m_writer.saveValue(DGConst.GeomConst.B, m_bezto.getB());
    }
}
