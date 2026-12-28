package org.aspose.diagram;

/**
 */
class ExpPolylineTo {
    private PolylineTo m_polylineTo;
    private XmlTextWriter m_writer;

    ExpPolylineTo(PolylineTo polylineTo, XmlTextWriter writer) {
        this.m_polylineTo = polylineTo;
        this.m_writer = writer;
    }

    void write() {
        m_writer.writeStartElement(VsdxConst.ROW);
        m_writer.writeAttributeString(VsdxConst.T, DGConst.GeomConst.POLYLINE_TO);
        m_writer.writeAttribute(DGConst.IX, m_polylineTo.getIX());
        m_writer.writeBoolAttribute(DGConst.DEL, m_polylineTo.getDel());
        writeX();
        writeY();
        writeA();
        m_writer.writeEndElement();
    }

    void writeX() {
        m_writer.saveValue(DGConst.GeomConst.X, m_polylineTo.getX());
    }

    void writeY() {
        m_writer.saveValue(DGConst.GeomConst.Y, m_polylineTo.getY());
    }

    void writeA() {
        m_writer.saveValue(DGConst.GeomConst.A, m_polylineTo.getA());
    }
}
