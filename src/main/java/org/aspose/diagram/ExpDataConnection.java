package org.aspose.diagram;

/**
 */
class ExpDataConnection {
    private DataConnection m_data;
    private XmlTextWriter m_writer;

    ExpDataConnection(DataConnection data, XmlTextWriter writer) {
        this.m_data = data;
        this.m_writer = writer;
    }

    void write() {
        m_writer.writeStartElement(DataConnectionConst.DATA_CONNECTION);
        saveAttributes();
        m_writer.writeEndElement();
    }

    private void saveAttributes() {
        m_writer.writeAttribute(DataConnectionConst.ID, m_data.getID());
        m_writer.writeAttributeString(DataConnectionConst.FILE_NAME, m_data.getFileName());
        m_writer.writeAttributeString(DataConnectionConst.CONNECTION_STRING, m_data.getConnectionString());
        m_writer.writeAttributeString(DataConnectionConst.COMMAND, m_data.getCommand());
        m_writer.writeAttribute(DataConnectionConst.TIMEOUT, m_data.getTimeout());
        m_writer.writeBoolAttribute(DataConnectionConst.ALWAYS_USE_CONNECTION_FILE, m_data.getAlwaysUseConnectionFile());
    }
}
