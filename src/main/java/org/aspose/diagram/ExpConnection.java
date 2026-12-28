package org.aspose.diagram;

/**
 */
class ExpConnection {
    private Connection m_connection;
    private XmlTextWriter m_writer;

    ExpConnection(Connection cn, XmlTextWriter writer) {
        this.m_connection = cn;
        this.m_writer = writer;
    }

    void write() {
        m_writer.writeStartElement(VsdxConst.ROW);
        m_writer.writeAttributeString(VsdxConst.T, DGConst.ConnectionConst.CONNECTION);
        m_writer.writeAttribute(DGConst.IX, m_connection.getIX());
        if (m_connection.getName().length() > 0) {
            m_writer.writeAttributeString(VsdxConst.N, m_connection.getName());
        } else {
            m_writer.writeAttributeString(VsdxConst.N, m_connection.getNameU());
        }
        writeX();
        writeY();
        writeDirX();
        writeDirY();
        writeType();
        writeAutoGen();
        writePrompt();
        m_writer.writeEndElement();
    }

    void writeX() {
        m_writer.saveValue(DGConst.ConnectionConst.X, m_connection.getX());
    }

    void writeY() {
        m_writer.saveValue(DGConst.ConnectionConst.Y, m_connection.getY());
    }

    void writeDirX() {
        m_writer.saveValue(DGConst.ConnectionConst.DIR_X, m_connection.getDirX());
    }

    void writeDirY() {
        m_writer.saveValue(DGConst.ConnectionConst.DIR_Y, m_connection.getDirY());
    }

    void writeType() {
        m_writer.saveValue(DGConst.ConnectionConst.TYPE, m_connection.getType().getUfe(), (int) m_connection.getType().getValue());
    }

    void writeAutoGen() {
        m_writer.saveValue(DGConst.ConnectionConst.AUTO_GEN, m_connection.getAutoGen());
    }

    void writePrompt() {
        m_writer.saveValue(DGConst.ConnectionConst.PROMPT, m_connection.getPrompt());
    }
}
