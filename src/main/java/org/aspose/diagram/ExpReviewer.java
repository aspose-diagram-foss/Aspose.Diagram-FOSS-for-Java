package org.aspose.diagram;

/**
 */
class ExpReviewer {
    private Reviewer m_rev;
    private XmlTextWriter m_writer;
    private VSDXWriterHelper m_helper;

    ExpReviewer(Reviewer rev, XmlTextWriter writer) {
        this.m_rev = rev;
        this.m_writer = writer;
        this.m_helper = new VSDXWriterHelper(writer);
    }

    void write() {
        m_writer.writeStartElement(VsdxConst.ROW);
        m_writer.writeAttribute(DGConst.IX, m_rev.getIX());
        writeName();
        writeInitials();
        writeColor();
        writeReviewerID();
        writeCurrentIndex();
        m_writer.writeEndElement();
    }

    void writeName() {
        m_writer.saveValue(DGConst.ReviewerConst.NAME, m_rev.getName());
    }

    void writeInitials() {
        m_writer.saveValue(DGConst.ReviewerConst.INITIALS, m_rev.getInitials());
    }

    void writeColor() {
        m_writer.saveValue(DGConst.ReviewerConst.COLOR, m_rev.getColor());
    }

    void writeReviewerID() {
        m_writer.saveValue(DGConst.ReviewerConst.REVIEWER_ID, m_rev.getReviewerID());
    }

    void writeCurrentIndex() {
        m_writer.saveValue(DGConst.ReviewerConst.CURRENT_INDEX, m_rev.getCurrentIndex());
    }
}
