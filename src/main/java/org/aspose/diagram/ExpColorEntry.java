package org.aspose.diagram;


class ExpColorEntry {
    private ColorEntry m_colorEntry;
    private XmlTextWriter m_writer;

    ExpColorEntry(ColorEntry colorEntry, XmlTextWriter writer) {
        this.m_colorEntry = colorEntry;
        this.m_writer = writer;
    }

    void write() {
        m_writer.writeStartElement(DiagramConst.COLOR_ENTRY);
        saveAttributes();
        m_writer.writeEndElement();
    }

    private void saveAttributes() {
        m_writer.writeAttribute(DiagramConst.IX, m_colorEntry.getIX());
        m_writer.writeAttributeString(DiagramConst.RGB,
                MiscUtils.colorToString(m_colorEntry.getColor()));
    }
}
