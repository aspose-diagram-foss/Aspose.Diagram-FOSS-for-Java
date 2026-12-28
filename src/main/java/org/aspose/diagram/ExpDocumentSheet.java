package org.aspose.diagram;

class ExpDocumentSheet {
    private DocumentSheet m_doc;
    private XmlTextWriter m_writer;
    private VSDXWriterHelper m_helper;

    ExpDocumentSheet(DocumentSheet doc, XmlTextWriter writer) {
        this.m_doc = doc;
        this.m_writer = writer;
        this.m_helper = new VSDXWriterHelper(writer);
    }

    void write() {
        m_writer.writeStartElement(DocumentSheetConst.DOCUMENT_SHEET);
        saveAttributes();

        writeDocProps();
        writeScratchs();
        writeConnections();
        writeConnectionABCDs();
        writeUsers();
        writeProps();
        writeHyperlinks();
        writeReviewers();
        writeAnnotations();
        m_writer.writeEndElement();
    }

    private void saveAttributes() {
        m_writer.writeAttributeString(DocumentSheetConst.NAME, m_doc.getName());
        m_writer.writeAttributeString(DocumentSheetConst.NAME_U, m_doc.getNameU());
        m_writer.writeAttribute(DocumentSheetConst.UNIQUE_ID, m_doc.getUniqueID());
        if (m_doc.getLineStyle() != null) {
            m_writer.writeAttribute(DocumentSheetConst.LINE_STYLE, m_doc.getLineStyle().getID());
        }
        if (m_doc.getFillStyle() != null) {
            m_writer.writeAttribute(DocumentSheetConst.FILL_STYLE, m_doc.getFillStyle().getID());
        }
        if (m_doc.getTextStyle() != null) {
            m_writer.writeAttribute(DocumentSheetConst.TEXT_STYLE, m_doc.getTextStyle().getID());
        }
    }

    void writeDocProps() {
        ExpDocProps expDoc = new ExpDocProps(m_doc.getDocProps(), m_writer);
        expDoc.write();
    }

    void writeScratchs() {
        if (m_doc.getScratchs().size() == 0) {
            return;
        }
        m_helper.writeStartElement(DGConst.ScratchConst.SCRATCH);
        for (Scratch scratch : m_doc.getScratchs()) {
            ExpScratch expDoc = new ExpScratch(scratch, m_writer);
            expDoc.write();
        }
        m_writer.writeEndElement();
    }

    void writeConnections() {
        if (m_doc.getConnections().size() == 0) {
            return;
        }
        m_helper.writeStartElement(DGConst.ConnectionConst.CONNECTION);
        for (Connection con : m_doc.getConnections()) {
            ExpConnection expCon = new ExpConnection(con, m_writer);
            expCon.write();
        }
        m_writer.writeEndElement();
    }

    void writeConnectionABCDs() {
        if (m_doc.getConnectionABCDs().size() == 0) {
            return;
        }
        m_helper.writeStartElement(DGConst.ConnectionABCDConst.CONNECTION_ABCD);
        for (ConnectionABCD con : m_doc.getConnectionABCDs()) {
            ExpConnectionABCD expCon = new ExpConnectionABCD(con, m_writer);
            expCon.write();
        }
        m_writer.writeEndElement();
    }

    void writeUsers() {
        if (m_doc.getUsers().size() == 0) {
            return;
        }
        m_helper.writeStartElement(DGConst.UserConst.USER);
        for (User user : m_doc.getUsers()) {
            ExpUser expUser = new ExpUser(user, m_writer, null);
            expUser.write();
        }
        m_writer.writeEndElement();
    }

    void writeProps() {
        if (m_doc.getProps().size() == 0) {
            return;
        }
        m_helper.writeStartElement(DGConst.PropConst.PROPERTY);
        for (Prop prop : m_doc.getProps()) {
            ExpProp expProp = new ExpProp(prop, m_writer, null);
            expProp.write();
        }
        m_writer.writeEndElement();
    }

    void writeHyperlinks() {
        if (m_doc.getHyperlinks().size() == 0) {
            return;
        }
        m_helper.writeStartElement(DGConst.HyperlinkConst.HYPERLINK);
        for (Hyperlink link : m_doc.getHyperlinks()) {
            ExpHyperlink expHyperlink = new ExpHyperlink(link, m_writer);
            expHyperlink.write();
        }
        m_writer.writeEndElement();
    }

    void writeReviewers() {
        if (m_doc.getReviewers().size() == 0) {
            return;
        }
        m_helper.writeStartElement(DGConst.ReviewerConst.REVIEWER);
        for (Reviewer rev : m_doc.getReviewers()) {
            ExpReviewer expReviewer = new ExpReviewer(rev, m_writer);
            expReviewer.write();
        }
        m_writer.writeEndElement();
    }

    void writeAnnotations() {
        if (m_doc.getAnnotations().size() == 0) {
            return;
        }
        m_helper.writeStartElement(DGConst.AnnotationConst.ANNOTATION);
        for (Annotation an : m_doc.getAnnotations()) {
            ExpAnnotation expAn = new ExpAnnotation(an, m_writer);
            expAn.write();
        }
        m_writer.writeEndElement();
    }
}
