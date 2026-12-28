package org.aspose.diagram;

class ExpPages {

    private Diagram m_diagram;
    private XmlTextWriter m_writer;
    private VSDXWriterHelper m_helper;

    ExpPages(Diagram diagram, XmlTextWriter writer) {
        this.m_diagram = diagram;
        this.m_writer = writer;
        this.m_helper = new VSDXWriterHelper(writer);
    }

    void write() {
        m_writer.writeStartDocument(false);
        m_writer.writeStartElement(DiagramConst.PAGES);
        VSDXWriterHelper.writeNameSpaceAttribute(m_writer);
        writePages();
        m_writer.writeEndElement();
    }

    private void writePages() {
        for (int i = 0; i < m_diagram.getPages().size(); i++) {
            Page page = m_diagram.getPages().get(i);
            writePage(page);
        }
    }

    private void writePage(Page page) {
        m_writer.writeStartElement(PageConst.PAGE);
        saveAttributes(page);

        writePageSheet(page.getPageSheet());
        writeRel(page);
        m_writer.writeEndElement();
    }

    private void saveAttributes(Page page) {
        m_writer.writeAttribute(PageConst.ID, page.getID());
        m_writer.writeAttributeString(PageConst.NAME, page.getName());
        m_writer.writeAttributeString(PageConst.NAME_U, page.getNameU());
        m_writer.writeBoolAttribute(PageConst.BACKGROUND, page.getBackground());
        if (page.getBackPage() != null) {
            m_writer.writeAttribute(PageConst.BACK_PAGE, page.getBackPage().getID());
        }
        m_writer.writeAttribute(PageConst.VIEW_SCALE, page.getViewScale());
        m_writer.writeAttribute(PageConst.VIEW_CENTER_X, page.getViewCenterX());
        m_writer.writeAttribute(PageConst.VIEW_CENTER_Y, page.getViewCenterY());
        if (page.getReviewerID() != ShareConst.IntDefault_) {
            m_writer.writeAttribute(PageConst.REVIEWER_ID, page.getReviewerID());
        }
        if (page.getAssociatedPage() != null) {
            m_writer.writeAttribute(PageConst.ASSOCIATED_PAGE, page.getAssociatedPage().getID());
        }
    }

    private void writePageSheet(PageSheet ps) {
        ExpPageSheet expPageSheet = new ExpPageSheet(ps, m_writer);
        expPageSheet.write();
    }

    private void writeRel(Page page) {
        m_writer.writeStartElement(VsdxConst.REL);

        String relId = "rId" + (page.getIndex() + 1);

        m_writer.writeAttributeString(VsdxConst.REL_ID, relId);
        m_writer.writeEndElement();
    }
}
