package org.aspose.diagram;

class ExpMasters {
    private MasterCollection m_masters;
    private XmlTextWriter m_writer;

    ExpMasters(MasterCollection masters, XmlTextWriter writer) {
        this.m_masters = masters;
        this.m_writer = writer;
    }

    void write() {
        m_writer.writeStartDocument(false);
        m_writer.writeStartElement(DiagramConst.MASTERS);
        VSDXWriterHelper.writeNameSpaceAttribute(m_writer);
        for (Master master : this.m_masters) {
            new ExpMaster(master, m_writer).write();
        }
        m_writer.writeEndElement();
    }

}
