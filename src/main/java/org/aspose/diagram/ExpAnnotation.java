package org.aspose.diagram;

class ExpAnnotation {
    private Annotation m_an;
    private XmlTextWriter m_writer;
    private VSDXWriterHelper m_helper;

    ExpAnnotation(Annotation an, XmlTextWriter writer) {
        this.m_an = an;
        this.m_writer = writer;
        this.m_helper = new VSDXWriterHelper(writer);
    }

    void write() {
        m_writer.writeStartElement(VsdxConst.ROW);
        m_writer.writeAttribute(DGConst.IX, m_an.getIX());
        writeX();
        writeY();
        writeReviewerID();
        writeMarkerIndex();
        writeComment();
        writeLangID();
        m_writer.writeEndElement();
    }

    void writeX() {
        m_writer.saveValue(DGConst.AnnotationConst.X, m_an.getX());
    }

    void writeY() {
        m_writer.saveValue(DGConst.AnnotationConst.Y, m_an.getY());
    }

    void writeReviewerID() {
        m_writer.saveValue(DGConst.AnnotationConst.REVIEWER_ID, m_an.getReviewerID());
    }

    void writeMarkerIndex() {
        m_writer.saveValue(DGConst.AnnotationConst.MARKER_INDEX, m_an.getMarkerIndex());
    }

    void writeDate() {
        m_writer.saveValue(DGConst.AnnotationConst.DATE, m_an.getDate());
    }

    void writeComment() {
        m_writer.saveValue(DGConst.AnnotationConst.COMMENT, m_an.getComment());
    }

    void writeLangID() {
        m_writer.saveValue(DGConst.AnnotationConst.LANG_ID, m_an.getLangID());
    }
}
