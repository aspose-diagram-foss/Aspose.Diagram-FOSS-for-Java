package org.aspose.diagram;


class ExpDataConnections {

    private DataConnectionCollection m_datas;
    private XmlTextWriter m_writer;

    ExpDataConnections(DataConnectionCollection datas, XmlTextWriter writer) {
        this.m_datas = datas;
        this.m_writer = writer;
    }

    void write() {
        // Write start of document (no standalone declaration)
        m_writer.writeStartDocument(false);
        // Write the DataConnections element
        m_writer.writeStartElement(DiagramConst.DATA_CONNECTIONS);
        // Write the NextID attribute
        m_writer.writeAttribute(DiagramConst.NEXT_ID, m_datas.getNextID());
        // Write namespace declarations
        VSDXWriterHelper.writeNameSpaceAttribute(m_writer);
        // Write each individual data connection
        for (DataConnection data : this.m_datas) {
            new ExpDataConnection(data, m_writer).write();
        }
        // Close the DataConnections element
        m_writer.writeEndElement();
    }

}
