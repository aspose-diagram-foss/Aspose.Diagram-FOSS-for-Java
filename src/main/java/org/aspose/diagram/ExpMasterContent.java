package org.aspose.diagram;

/**
 */
class ExpMasterContent {
    private Master m_master;
    private XmlTextWriter m_writer;

    ExpMasterContent(Master master, XmlTextWriter writer) {
        this.m_master = master;
        this.m_writer = writer;
    }

    void write() {
        m_writer.writeStartDocument(false);
        m_writer.writeStartElement("MasterContents");
        VSDXWriterHelper.writeNameSpaceAttribute(m_writer);
        writeShapes();
        m_writer.writeEndElement();
    }

    private void writeShapes() {
        m_writer.writeStartElement(ShapeConst.SHAPES);
        for (Shape shape : m_master.getShapes()) {
            ExpShape expShape = new ExpShape(shape, m_writer);
            expShape.write();
        }
        m_writer.writeEndElement();
    }
}
