package org.aspose.diagram;

class ExpPageContent {
    private Diagram m_diagram;
    private Page m_page;
    private XmlTextWriter m_writer;

    ExpPageContent(Diagram diagram, Page page, XmlTextWriter writer) {
        this.m_diagram = diagram;
        this.m_page = page;
        this.m_writer = writer;
    }

    void write() {
        m_writer.writeStartDocument(false);
        m_writer.writeStartElement("PageContents");
        VSDXWriterHelper.writeNameSpaceAttribute(m_writer);
        writeShapes();
        writeConnects();
        m_writer.writeEndElement();
    }

    private void writeConnects() {
        if (m_page.getConnects().getCount() == 0) {
            return;
        }
        m_writer.writeStartElement(ConnectConst.CONNECTS);
        for (Connect connect : m_page.getConnects()) {
            ExpConnect expConnect = new ExpConnect(connect, m_writer);
            expConnect.write();
        }
        m_writer.writeEndElement();
    }

    private void writeShapes() {
        int count = m_page.getShapes().getCount();

        m_writer.writeStartElement(ShapeConst.SHAPES);
        for (int i = 0; i < count; i++) {
            ExpShape expShape = new ExpShape(m_page.getShapes().get(i), m_writer);
            expShape.write();
        }
        m_writer.writeEndElement();
    }
}
