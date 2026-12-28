package org.aspose.diagram;

/**
 */
class ExpRelCubBezTo {
    private RelCubBezTo m_cubbezto;
    private XmlTextWriter m_writer;

    ExpRelCubBezTo(RelCubBezTo cubbezto, XmlTextWriter writer) {
        this.m_cubbezto = cubbezto;
        this.m_writer = writer;
    }

    void write() {
        m_writer.writeStartElement(VsdxConst.ROW);
        m_writer.writeAttributeString(VsdxConst.T, DGConst.GeomConst.REL_CUB_BEZ_TO);
        m_writer.writeAttribute(DGConst.IX, m_cubbezto.getIX());
        m_writer.writeBoolAttribute(DGConst.DEL, m_cubbezto.getDel());
        writeX();
        writeY();
        writeA();
        writeB();
        writeC();
        writeD();
        m_writer.writeEndElement();
    }

    void writeX() {
        m_writer.saveValue(DGConst.GeomConst.X, m_cubbezto.getX());
    }

    void writeY() {
        m_writer.saveValue(DGConst.GeomConst.Y, m_cubbezto.getY());
    }

    void writeA() {
        m_writer.saveValue(DGConst.GeomConst.A, m_cubbezto.getA());
    }

    void writeB() {
        m_writer.saveValue(DGConst.GeomConst.B, m_cubbezto.getB());
    }

    void writeC() {
        m_writer.saveValue(DGConst.GeomConst.C, m_cubbezto.getC());
    }

    void writeD() {
        m_writer.saveValue(DGConst.GeomConst.D, m_cubbezto.getD());
    }
}
