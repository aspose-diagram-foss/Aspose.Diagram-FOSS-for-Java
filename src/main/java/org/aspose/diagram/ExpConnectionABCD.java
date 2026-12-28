package org.aspose.diagram;

/**
 */
class ExpConnectionABCD {
    private ConnectionABCD m_connection;
    private XmlTextWriter m_writer;

    ExpConnectionABCD(ConnectionABCD cn, XmlTextWriter writer) {
        this.m_connection = cn;
        this.m_writer = writer;
    }

    void write() {
        m_writer.writeStartElement(VsdxConst.ROW);
        m_writer.writeAttribute(DGConst.IX, m_connection.getIX());

        writeX();
        writeY();
        writeA();
        writeB();
        writeC();
        writeD();
        m_writer.writeEndElement();
    }

    void writeX() {
        m_writer.saveValue(DGConst.ConnectionABCDConst.X, m_connection.getX());
    }

    void writeY() {
        m_writer.saveValue(DGConst.ConnectionABCDConst.Y, m_connection.getY());
    }

    void writeA() {
        m_writer.saveValue(DGConst.ConnectionABCDConst.A, m_connection.getA());
    }

    void writeB() {
        m_writer.saveValue(DGConst.ConnectionABCDConst.B, m_connection.getB());
    }

    void writeC() {
        m_writer.saveValue(DGConst.ConnectionABCDConst.C, m_connection.getC());
    }

    void writeD() {
        m_writer.saveValue(DGConst.ConnectionABCDConst.D, m_connection.getD());
    }
}
