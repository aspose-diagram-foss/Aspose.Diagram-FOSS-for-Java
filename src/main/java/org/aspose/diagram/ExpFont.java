package org.aspose.diagram;

/**
 */
class ExpFont {
    private Font m_font;
    private XmlTextWriter m_writer;

    ExpFont(Font font, XmlTextWriter writer) {
        this.m_font = font;
        this.m_writer = writer;
    }

    void write() {
        m_writer.writeStartElement(DiagramConst.FACE_NAME);
        saveAttributes();
        m_writer.writeEndElement();
    }

    private void saveAttributes() {
        m_writer.writeAttribute(DiagramConst.ID, m_font.getID());
        m_writer.writeAttributeString(DiagramConst.NAME_U, m_font.getName());
        m_writer.writeAttributeString(DiagramConst.NAME, m_font.getName());
        m_writer.writeAttributeString(DiagramConst.UNICODE_RANGES, m_font.getUnicodeRanges());
        m_writer.writeAttributeString(DiagramConst.CHAR_SETS, m_font.getCharSets());
        m_writer.writeAttributeString(DiagramConst.PANOS, m_font.getPanos());
        m_writer.writeAttribute(DiagramConst.FLAGS, m_font.getFlags());
    }
}
