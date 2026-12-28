package org.aspose.diagram;

class ExpDocPropsApp {
    private Diagram m_diagram;
    private XmlTextWriter m_writer;

    ExpDocPropsApp(Diagram diagram, XmlTextWriter writer) {
        this.m_diagram = diagram;
        this.m_writer = writer;
    }

    void write() {
        DocumentProperties dps = m_diagram.getDocumentProps();
        m_writer.writeStartDocument(true);
        m_writer.writeStartElement("Properties");
        m_writer.writeAttributeString("xmlns", null, "http://schemas.openxmlformats.org/officeDocument/2006/extended-properties");
        m_writer.writeAttributeString("xmlns", "vt", null, "http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes");
        m_writer.writeElementString("Application", "Microsoft Visio");
        m_writer.writeElementString("AppVersion", "15.0000");
        m_writer.writeElementString("Template", dps.getTemplate());
        m_writer.writeElementString("Manager", dps.getManager());
        m_writer.writeElementString("Company", dps.getCompany());
        m_writer.writeElementString("HyperlinkBase", dps.getHyperlinkBase());
        m_writer.writeEndElement(); // end of root element
        m_writer.writeEndDocument();
        m_writer.flush();
    }
}
