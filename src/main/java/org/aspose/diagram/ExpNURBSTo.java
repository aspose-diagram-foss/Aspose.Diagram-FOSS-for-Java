package org.aspose.diagram;

/**
 */
class ExpNURBSTo {
    private NURBSTo m_nurbsto;
    private XmlTextWriter m_writer;

    /**
     */
    ExpNURBSTo(NURBSTo nurbsto, XmlTextWriter writer) {
        this.m_nurbsto = nurbsto;
        this.m_writer = writer;
    }

    /**
     * Writes the NURBSTo element.
     */
    void write() {
        m_writer.writeStartElement(VsdxConst.ROW);
        m_writer.writeAttributeString(VsdxConst.T, DGConst.GeomConst.NURBS_TO);
        m_writer.writeAttribute(DGConst.IX, m_nurbsto.getIX());
        m_writer.writeBoolAttribute(DGConst.DEL, m_nurbsto.getDel());
        writeX();
        writeY();
        writeA();
        writeB();
        writeC();
        writeD();
        writeE();
        m_writer.writeEndElement();
    }

    void writeX() {
        m_writer.saveValue(DGConst.GeomConst.X, m_nurbsto.getX());
    }

    void writeY() {
        m_writer.saveValue(DGConst.GeomConst.Y, m_nurbsto.getY());
    }

    void writeA() {
        m_writer.saveValue(DGConst.GeomConst.A, m_nurbsto.getA());
    }

    void writeB() {
        m_writer.saveValue(DGConst.GeomConst.B, m_nurbsto.getB());
    }

    void writeC() {
        m_writer.saveValue(DGConst.GeomConst.C, m_nurbsto.getC());
    }

    void writeD() {
        m_writer.saveValue(DGConst.GeomConst.D, m_nurbsto.getD());
    }

    void writeE() {
        m_writer.saveValue(DGConst.GeomConst.E, m_nurbsto.getE());
    }
}
