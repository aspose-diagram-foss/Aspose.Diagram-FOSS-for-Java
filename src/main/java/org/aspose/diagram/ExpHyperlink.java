package org.aspose.diagram;

/**
 */
class ExpHyperlink {
    private Hyperlink m_link;
    private XmlTextWriter m_writer;
    private VSDXWriterHelper m_helper;

    ExpHyperlink(Hyperlink link, XmlTextWriter writer) {
        this.m_link = link;
        this.m_writer = writer;
        this.m_helper = new VSDXWriterHelper(writer);
    }

    void write() {
        m_writer.writeStartElement(VsdxConst.ROW);
        m_writer.writeAttributeString(VsdxConst.N, m_link.getName());
        m_writer.writeBoolAttribute(DGConst.DEL, m_link.getDel());
        writeDescription();
        writeAddress();
        writeSubAddress();
        writeExtraInfo();
        writeFrame();
        writeNewWindow();
        writeDefault();
        writeInvisible();
        writeSortKey();
        m_writer.writeEndElement();
    }

    void writeDescription() {
        m_writer.saveValue(DGConst.HyperlinkConst.DESCRIPTION, m_link.getDescription());
    }

    void writeAddress() {
        m_writer.saveValue(DGConst.HyperlinkConst.ADDRESS, m_link.getAddress());
    }

    void writeSubAddress() {
        m_writer.saveValue(DGConst.HyperlinkConst.SUB_ADDRESS, m_link.getSubAddress());
    }

    void writeExtraInfo() {
        m_writer.saveValue(DGConst.HyperlinkConst.EXTRA_INFO, m_link.getExtraInfo());
    }

    void writeFrame() {
        m_writer.saveValue(DGConst.HyperlinkConst.FRAME, m_link.getFrame());
    }

    void writeNewWindow() {
        m_writer.saveValue(DGConst.HyperlinkConst.NEW_WINDOW, m_link.getNewWindow());
    }

    void writeDefault() {
        m_writer.saveValue(DGConst.HyperlinkConst.DEFAULT, m_link.getDefault());
    }

    void writeInvisible() {
        m_writer.saveValue(DGConst.HyperlinkConst.INVISIBLE, m_link.getInvisible());
    }

    void writeSortKey() {
        m_writer.saveValue(DGConst.HyperlinkConst.SORT_KEY, m_link.getSortKey());
    }
}
