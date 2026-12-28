package org.aspose.diagram;

class ExpSplineKnot {
    private SplineKnot m_splineknot;
    private XmlTextWriter m_writer;

    ExpSplineKnot(SplineKnot splineknot, XmlTextWriter writer) {
        this.m_splineknot = splineknot;
        this.m_writer = writer;
    }

    void write() {
        m_writer.writeStartElement(VsdxConst.ROW);
        m_writer.writeAttributeString(VsdxConst.T, DGConst.GeomConst.SPLINE_KNOT);
        m_writer.writeAttribute(DGConst.IX, m_splineknot.getIX());
        m_writer.writeBoolAttribute(DGConst.DEL, m_splineknot.getDel());
        writeX();
        writeY();
        writeA();
        m_writer.writeEndElement();
    }

    void writeX() {
        m_writer.saveValue(DGConst.GeomConst.X, m_splineknot.getX());
    }

    void writeY() {
        m_writer.saveValue(DGConst.GeomConst.Y, m_splineknot.getY());
    }

    void writeA() {
        m_writer.saveValue(DGConst.GeomConst.A, m_splineknot.getA());
    }
}
