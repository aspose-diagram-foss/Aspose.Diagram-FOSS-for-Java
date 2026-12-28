package org.aspose.diagram;

/**
 * Write Document for vsdx
 */
class ExpDocument {
    private Diagram m_diagram;
    private XmlTextWriter m_writer;

    ExpDocument(Diagram diagram, XmlTextWriter writer) {
        this.m_diagram = diagram;
        this.m_writer = writer;
    }

    void write() {
        m_writer.writeStartDocument(false);

        m_writer.writeStartElement(DiagramConst.DOCUMENT);
        writeRootAttr();

        writeDocumentSettings();
        writeColors();
        writeFaceNames();
        writeStyleSheets();
        writeDocumentSheet();
        writeHeaderFooter();
        writeEventItems();
        m_writer.writeEndElement(); // end of root element
        m_writer.writeEndDocument();

        m_writer.flush();
    }

    private void writeRootAttr() {
        VSDXWriterHelper.writeNameSpaceAttribute(m_writer);
    }

    private void writeDocumentSheet() {
        ExpDocumentSheet expDoc = new ExpDocumentSheet(m_diagram.getDocumentSheet(), m_writer);
        expDoc.write();
    }

    private void writeDocumentSettings() {
        ExpDocumentSettings expDcs = new ExpDocumentSettings(m_diagram.getDocumentSettings(), m_writer);
        expDcs.write();
    }

    private void writeColors() {
        m_writer.writeStartElement(DiagramConst.COLORS);
        for (ColorEntry colorEntry : m_diagram.getColors()) {
            ExpColorEntry expColorEntry = new ExpColorEntry(colorEntry, m_writer);
            expColorEntry.write();
        }
        m_writer.writeEndElement();
    }

    private void writeEventItems() {
        if (m_diagram.getEventItems().size() == 0) {
            return;
        }
        m_writer.writeStartElement(DiagramConst.EVENT_LIST);
        for (EventItem item : m_diagram.getEventItems()) {
            ExpEventItem expItem = new ExpEventItem(item, m_writer);
            expItem.write();
        }
        m_writer.writeEndElement();
    }

    private void writeHeaderFooter() {
        if (m_diagram.getHeaderFooter().isDefault()) {
            return;
        }
        ExpHeaderFooter exphf = new ExpHeaderFooter(m_diagram.getHeaderFooter(), m_writer);
        exphf.write();
    }

    private void writeFaceNames() {
        m_writer.writeStartElement(DiagramConst.FACE_NAMES);
        for (Font font : m_diagram.getFonts()) {
            ExpFont expFont = new ExpFont(font, m_writer);
            expFont.write();
        }
        m_writer.writeEndElement();
    }

    private void writeStyleSheets() {
        m_writer.writeStartElement(DiagramConst.STYLE_SHEETS);
        for (StyleSheet styleSheet : m_diagram.getStyleSheets()) {
            ExpStyleSheet expStyleSheet = new ExpStyleSheet(styleSheet, m_writer);
            expStyleSheet.write();
        }
        m_writer.writeEndElement();
    }
}
