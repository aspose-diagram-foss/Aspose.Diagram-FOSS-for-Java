package org.aspose.diagram;


class ExpComments {
    private Diagram m_diagram;
    private XmlTextWriter m_writer;

    ExpComments(Diagram diagram, XmlTextWriter writer) {
        this.m_diagram = diagram;
        this.m_writer = writer;
    }

    void write() {
        m_writer.writeStartDocument(true);

        m_writer.writeStartElement(VsdxConst.Comments.COMMENT);
        m_writer.writeAttributeString(DiagramConst.XMLNS,
                "http://schemas.microsoft.com/office/visio/2012/main");
        m_writer.writeBoolAttribute(VsdxConst.Comments.SHOW_COMMENT_TAGS, BOOL.TRUE);
        writeAuthor();
        writeComment();

        m_writer.writeEndElement();
        m_writer.writeEndDocument();

        m_writer.flush();
    }

    private void writeAuthor() {
        m_writer.writeStartElement(VsdxConst.Comments.AUTHOR_LIST);
        for (Reviewer v : m_diagram.getDocumentSheet().getReviewers()) {
            m_writer.writeStartElement(VsdxConst.Comments.AUTHOR_ENTRY);
            m_writer.writeAttributeString(DGConst.NAME, v.getName().getValue());
            m_writer.writeAttribute(DGConst.ID, v.getReviewerID().getValue());
            m_writer.writeEndElement();
        }
        m_writer.writeEndElement();
    }

    private void writeComment() {
        int count = 1;
        m_writer.writeStartElement(VsdxConst.Comments.COMMENT_LIST);
        for (Page page : m_diagram.getPages()) {
            for (Annotation an : page.getPageSheet().getAnnotations()) {
                m_writer.writeStartElement(VsdxConst.COMMENT_ENTRY);
                m_writer.writeAttribute(VsdxConst.Comments.AUTHOR_ID,
                        an.getReviewerID().getValue());
                m_writer.writeAttribute(VsdxConst.Comments.PAGE_ID, page.getID());
                if (an.getShapeID() >= 0) {
                    m_writer.writeAttribute(VsdxConst.Comments.SHAPE_ID, an.getShapeID());
                }
                m_writer.writeAttributeDate(VsdxConst.Comments.DATE,
                        an.getDate().getValue());
                m_writer.writeAttributeDate(VsdxConst.Comments.EDIT_DATE,
                        an.getEditDate().getValue());
                m_writer.writeAttribute(VsdxConst.Comments.COMMENT_ID, count);
                count++;
                m_writer.writeString(an.getComment().getValue());
                m_writer.writeEndElement();
            }
        }
        m_writer.writeEndElement();
    }
}
