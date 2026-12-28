package org.aspose.diagram;

/**
 */
class ExpLineTo {
    private LineTo m_lineto;
    private XmlTextWriter m_writer;

    ExpLineTo(LineTo lineto, XmlTextWriter writer) {
        this.m_lineto = lineto;
        this.m_writer = writer;
    }

    void write() {
        m_writer.writeStartElement(VsdxConst.ROW);
        m_writer.writeAttributeString(VsdxConst.T, DGConst.GeomConst.LINE_TO);
        m_writer.writeAttribute(DGConst.IX, m_lineto.getIX());
        m_writer.writeBoolAttribute(DGConst.DEL, m_lineto.getDel());
        writeX();
        writeY();
        m_writer.writeEndElement();
    }

    void writeX() {
        m_writer.saveValue(DGConst.GeomConst.X, m_lineto.getX());
    }

    void writeY() {
        m_writer.saveValue(DGConst.GeomConst.Y, m_lineto.getY());
    }
}
