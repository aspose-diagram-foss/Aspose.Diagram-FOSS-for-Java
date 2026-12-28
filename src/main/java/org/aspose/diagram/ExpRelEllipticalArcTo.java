package org.aspose.diagram;

class ExpRelEllipticalArcTo {
    private RelEllipticalArcTo m_arcto;
    private XmlTextWriter m_writer;

    ExpRelEllipticalArcTo(RelEllipticalArcTo arcto, XmlTextWriter writer) {
        this.m_arcto = arcto;
        this.m_writer = writer;
    }

    void write() {
        m_writer.writeStartElement(VsdxConst.ROW);
        m_writer.writeAttributeString(VsdxConst.T, DGConst.GeomConst.REL_ELLIPTICAL_ARC_TO);
        m_writer.writeAttribute(DGConst.IX, m_arcto.getIX());
        m_writer.writeBoolAttribute(DGConst.DEL, m_arcto.getDel());
        writeX();
        writeY();
        writeA();
        writeB();
        writeC();
        writeD();
        m_writer.writeEndElement();
    }

    void writeX() {
        m_writer.saveValue(DGConst.GeomConst.X, m_arcto.getX());
    }

    void writeY() {
        m_writer.saveValue(DGConst.GeomConst.Y, m_arcto.getY());
    }

    void writeA() {
        m_writer.saveValue(DGConst.GeomConst.A, m_arcto.getA());
    }

    void writeB() {
        m_writer.saveValue(DGConst.GeomConst.B, m_arcto.getB());
    }

    void writeC() {
        m_writer.saveValue(DGConst.GeomConst.C, m_arcto.getC());
    }

    void writeD() {
        m_writer.saveValue(DGConst.GeomConst.D, m_arcto.getD());
    }
}
