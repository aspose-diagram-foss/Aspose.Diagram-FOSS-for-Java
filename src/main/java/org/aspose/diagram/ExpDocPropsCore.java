package org.aspose.diagram;


class ExpDocPropsCore {

    private Diagram m_diagram;
    private XmlTextWriter m_writer;

    ExpDocPropsCore(Diagram diagram, XmlTextWriter writer) {
        this.m_diagram = diagram;
        this.m_writer = writer;
    }

    void write() {
        // start document (standalone = true)
        m_writer.writeStartDocument(true);

        // root element and namespace declarations
        m_writer.writeStartElement("cp:coreProperties");
        m_writer.writeAttributeString("xmlns", "cp", null, "http://schemas.openxmlformats.org/package/2006/metadata/core-properties");
        m_writer.writeAttributeString("xmlns", "dc", null, "http://purl.org/dc/elements/1.1/");
        m_writer.writeAttributeString("xmlns", "dcterms", null, "http://purl.org/dc/terms/");
        m_writer.writeAttributeString("xmlns", "dcmitype", null, "http://purl.org/dc/dcmitype/");
        m_writer.writeAttributeString("xmlns", "xsi", null, "http://www.w3.org/2001/XMLSchema-instance");

        DocumentProperties dps = m_diagram.getDocumentProps();

        m_writer.writeElementString("dc:title", dps.getTitle());
        m_writer.writeElementString("dc:subject", dps.getSubject());
        m_writer.writeElementString("dc:creator", dps.getCreator());
        m_writer.writeElementString("cp:keywords", dps.getKeywords());
        m_writer.writeElementString("dc:description", dps.getDesc());

        if (dps.getTimePrinted().compareTo(DateTime.MIN_VALUE) > 0) {
            m_writer.writeStartElement("cp:lastPrinted", null);
            m_writer.writeString(MiscUtils.toUTCString(dps.getTimePrinted()));
            m_writer.writeEndElement();
        }

        if (dps.getTimeCreated().compareTo(DateTime.MIN_VALUE) > 0) {
            m_writer.writeStartElement("dcterms:created", null);
            m_writer.writeAttributeString("xsi:type", null, "dcterms:W3CDTF");
            m_writer.writeString(MiscUtils.toUTCString(dps.getTimeCreated()));
            m_writer.writeEndElement();
        }

        // always write the modified time as now
        m_writer.writeStartElement("dcterms:modified", null);
        m_writer.writeAttributeString("xsi:type", null, "dcterms:W3CDTF");
        m_writer.writeString(MiscUtils.toUTCString(DateTime.now()));
        m_writer.writeEndElement();

        m_writer.writeElementString("cp:category", dps.getCategory());

        // default language handling
        if (dps.getLanguage() != null && dps.getLanguage().length() > 0) {
            m_writer.writeElementString("dc:language", dps.getLanguage());
        } else {
            m_writer.writeElementString("dc:language", "en-US");
        }

        // close root element and document
        m_writer.writeEndElement(); // end of root element
        m_writer.writeEndDocument();
        m_writer.flush(); // flush the writer
    }
}
