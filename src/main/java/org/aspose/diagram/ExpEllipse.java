package org.aspose.diagram;

class ExpEllipse {
    private Ellipse m_ellipse;
    private XmlTextWriter m_writer;

    ExpEllipse(Ellipse ellipse, XmlTextWriter writer) {
        this.m_ellipse = ellipse;
        this.m_writer = writer;
    }

    void write() {
        m_writer.writeStartElement(VsdxConst.ROW);
        m_writer.writeAttributeString(VsdxConst.T, DGConst.GeomConst.ELLIPSE);
        m_writer.writeAttribute(DGConst.IX, m_ellipse.getIX());
        m_writer.writeBoolAttribute(DGConst.DEL, m_ellipse.getDel());
        writeX();
        writeY();
        writeA();
        writeB();
        writeC();
        writeD();
        m_writer.writeEndElement();
    }

    void writeX() {
        m_writer.saveValue(DGConst.GeomConst.X, m_ellipse.getX());
    }

    void writeY() {
        m_writer.saveValue(DGConst.GeomConst.Y, m_ellipse.getY());
    }

    void writeA() {
        m_writer.saveValue(DGConst.GeomConst.A, m_ellipse.getA());
    }

    void writeB() {
        m_writer.saveValue(DGConst.GeomConst.B, m_ellipse.getB());
    }

    void writeC() {
        m_writer.saveValue(DGConst.GeomConst.C, m_ellipse.getC());
    }

    void writeD() {
        m_writer.saveValue(DGConst.GeomConst.D, m_ellipse.getD());
    }
}
