package org.aspose.diagram;

/**
 */
class ExpArcTo {
    private ArcTo m_arcto;
    private XmlTextWriter m_writer;

    ExpArcTo(ArcTo arcto, XmlTextWriter writer) {
        this.m_arcto = arcto;
        this.m_writer = writer;
    }

    void write() {
        m_writer.writeStartElement(VsdxConst.ROW);
        m_writer.writeAttributeString(VsdxConst.T, DGConst.GeomConst.ARC_TO);
        m_writer.writeAttribute(DGConst.IX, m_arcto.getIX());
        m_writer.writeBoolAttribute(DGConst.DEL, m_arcto.getDel());
        writeX();
        writeY();
        writeA();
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
}
