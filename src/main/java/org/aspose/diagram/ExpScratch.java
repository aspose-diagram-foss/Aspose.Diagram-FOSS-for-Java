package org.aspose.diagram;

class ExpScratch {
    private Scratch m_scratch;
    private XmlTextWriter m_writer;

    ExpScratch(Scratch cn, XmlTextWriter writer) {
        this.m_scratch = cn;
        this.m_writer = writer;
    }

    void write() {
        m_writer.writeStartElement(VsdxConst.ROW);
        m_writer.writeAttribute(DGConst.IX, m_scratch.getIX());

        writeX();
        writeY();
        writeA();
        writeB();
        writeC();
        writeD();

        m_writer.writeEndElement();
    }

    void writeX() {
        m_writer.saveValue(DGConst.ScratchConst.X, m_scratch.getX());
    }

    void writeY() {
        m_writer.saveValue(DGConst.ScratchConst.Y, m_scratch.getY());
    }

    void writeA() {
        m_writer.saveValue(DGConst.ScratchConst.A, m_scratch.getA());
    }

    void writeB() {
        m_writer.saveValue(DGConst.ScratchConst.B, m_scratch.getB());
    }

    void writeC() {
        m_writer.saveValue(DGConst.ScratchConst.C, m_scratch.getC());
    }

    void writeD() {
        m_writer.saveValue(DGConst.ScratchConst.D, m_scratch.getD());
    }
}
