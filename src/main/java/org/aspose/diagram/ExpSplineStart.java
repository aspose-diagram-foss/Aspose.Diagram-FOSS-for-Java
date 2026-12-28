package org.aspose.diagram;

class ExpSplineStart {
    private SplineStart m_splinestart;
    private XmlTextWriter m_writer;

    ExpSplineStart(SplineStart splinestart, XmlTextWriter writer) {
        this.m_splinestart = splinestart;
        this.m_writer = writer;
    }

    void write() {
        m_writer.writeStartElement(VsdxConst.ROW);
        m_writer.writeAttributeString(VsdxConst.T, DGConst.GeomConst.SPLINE_START);
        m_writer.writeAttribute(DGConst.IX, m_splinestart.getIX());
        m_writer.writeBoolAttribute(DGConst.DEL, m_splinestart.getDel());
        writeX();
        writeY();
        writeA();
        writeB();
        writeC();
        writeD();
        m_writer.writeEndElement();
    }

    void writeX() {
        m_writer.saveValue(DGConst.GeomConst.X, m_splinestart.getX());
    }

    void writeY() {
        m_writer.saveValue(DGConst.GeomConst.Y, m_splinestart.getY());
    }

    void writeA() {
        m_writer.saveValue(DGConst.GeomConst.A, m_splinestart.getA());
    }

    void writeB() {
        m_writer.saveValue(DGConst.GeomConst.B, m_splinestart.getB());
    }

    void writeC() {
        m_writer.saveValue(DGConst.GeomConst.C, m_splinestart.getC());
    }

    void writeD() {
        m_writer.saveValue(DGConst.GeomConst.D, m_splinestart.getD());
    }
}
