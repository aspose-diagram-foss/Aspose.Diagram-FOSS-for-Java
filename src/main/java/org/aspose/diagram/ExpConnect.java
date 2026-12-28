package org.aspose.diagram;

/**
 */
class ExpConnect {
    private Connect m_Connect;
    private XmlTextWriter m_writer;

    ExpConnect(Connect connect, XmlTextWriter writer) {
        this.m_Connect = connect;
        this.m_writer = writer;
    }

    void write() {
        m_writer.writeStartElement(ConnectConst.CONNECT);
        saveAttributes();
        m_writer.writeEndElement();
    }

    private void saveAttributes() {
        m_writer.writeAttribute(ConnectConst.FROM_SHEET, m_Connect.getFromSheet());
        m_writer.writeAttributeString(ConnectConst.FROM_CELL, m_Connect.getFromCell());
        m_writer.writeAttribute(ConnectConst.FROM_PART, m_Connect.getFromPart());
        m_writer.writeAttribute(ConnectConst.TO_SHEET, m_Connect.getToSheet());
        m_writer.writeAttributeString(ConnectConst.TO_CELL, m_Connect.getToCell());
        m_writer.writeAttribute(ConnectConst.TO_PART, m_Connect.getToPart());
    }
}
