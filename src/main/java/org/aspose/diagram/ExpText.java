package org.aspose.diagram;

/**
 */
class ExpText {
    private Text m_text;
    private XmlTextWriter m_writer;

    ExpText(Text text, XmlTextWriter writer) {
        this.m_text = text;
        this.m_writer = writer;
    }

    void write() {
        m_writer.writeStartElement(DGConst.TextConst.TEXT);
        m_writer.writeRaw(m_text.getValue().getText());
        m_writer.writeEndElement();
    }
}
