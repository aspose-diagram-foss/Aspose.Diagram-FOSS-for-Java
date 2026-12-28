package org.aspose.diagram;

class VSDXWriterHelper {
    private XmlTextWriter m_writer;

    VSDXWriterHelper(XmlTextWriter writer) {
        this.m_writer = writer;
    }

    void writeStartElement(String element) {
        m_writer.writeStartElement(VsdxConst.SECTION);
        m_writer.writeAttributeString(VsdxConst.N, element);
    }

    void writeStartElement(int ix) {
        m_writer.writeStartElement(VsdxConst.SECTION);
        m_writer.writeAttribute(DGConst.IX, ix);
    }

    void writeStartElement(String element, int ix) {
        m_writer.writeStartElement(VsdxConst.SECTION);
        m_writer.writeAttributeString(VsdxConst.N, element);
        m_writer.writeAttribute(DGConst.IX, ix);
    }

    static void writeNameSpaceAttribute(XmlTextWriter writer) {
        writer.writeAttributeString("xmlns", "http://schemas.microsoft.com/office/visio/2012/main");
        writer.writeAttributeString("xmlns:r", "http://schemas.openxmlformats.org/officeDocument/2006/relationships");
        writer.writeAttributeString("xml:space", "preserve");
    }
}
