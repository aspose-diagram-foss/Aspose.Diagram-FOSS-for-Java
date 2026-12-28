package org.aspose.diagram;

/**
 * Mapper for Window class (Vsdx).
 */
class CommentMapperVsdx extends VsdxMapper {

    // Private fields
    private Diagram m_Diagram;
    private Annotation m_an;

    /**
     * Constructor.
     *
     * @param diagram   the diagram instance
     * @param xmlHelper the XML helper
     */
    CommentMapperVsdx(Diagram diagram, VsdxXmlHelper xmlHelper) {
        super(diagram.getNode(), xmlHelper);
        this.m_Diagram = diagram;
    }

    /**
     * Reads child elements from the VSDX XML.
     */
    @Override
    protected void readChildElements() {
        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readElement(element, getNode().getNodeName())) {
            switch (element.getValue()) {
                case "AuthorEntry":
                    newAuthor();
                    break;
                case "CommentEntry":
                    newComment();
                    break;
                default:
                    // no action for other elements
                    break;
            }
        }
    }

    /**
     * Creates a new author (reviewer) entry.
     */
    void newAuthor() {
        Reviewer reviewer = new Reviewer(m_Diagram.getDocumentSheet().getNode());

        reviewer.getName().setValue(getXmlHelperR().readAttribute(DGConst.NAME, reviewer.getName().getValue()));

        reviewer.getReviewerID().setValue(getXmlHelperR().readAttributeInt(DGConst.ID, reviewer.getReviewerID().getValue()));

        reviewer.getInitials().setValue(getXmlHelperR().readAttribute(DGConst.ReviewerConst.INITIALS, reviewer.getInitials().getValue()));

        reviewer.setIX(m_Diagram.getDocumentSheet().getReviewers().getCount());

        if (m_Diagram.getDocumentSheet().getReviewers().getReviewer(reviewer.getReviewerID().getValue()) == null) {
            m_Diagram.getDocumentSheet().getReviewers().add(reviewer);
        }
    }

    /**
     * Creates a new comment entry.
     */
    void newComment() {
        int pageid = getXmlHelperR().readAttributeInt(VsdxConst.Comments.PAGE_ID, 0);
        Page page = m_Diagram.getPages().getPage(pageid);
        if (page == null) {
            return;
        }

        Annotation an = new Annotation(page.getPageSheet().getNode());
        this.m_an = an;

        try {
            an.getDate().setValue(getXmlHelperR().readAttributeDateTime(VsdxConst.Comments.DATE, an.getDate().getValue()));

            an.getEditDate().setValue(getXmlHelperR().readAttributeDateTime(VsdxConst.Comments.EDIT_DATE, an.getEditDate().getValue()));
        } catch (Exception e) {
            // ignored
        }

        an.getMarkerIndex().setValue(getXmlHelperR().readAttributeInt(VsdxConst.Comments.COMMENT_ID, an.getIX()));

        an.getReviewerID().setValue(getXmlHelperR().readAttributeInt(VsdxConst.Comments.AUTHOR_ID, an.getReviewerID().getValue()));

        an.setIX(an.getMarkerIndex().getValue() - 1);

        an.setShapeID(getXmlHelperR().readAttributeInt(VsdxConst.Comments.SHAPE_ID, an.getShapeID()));

        if (an.getShapeID() > 0) {
            Shape shape = page.getShapes().getShape(an.getShapeID());
            if (shape != null) {
                an.getX().setValue(shape.getXForm().getPinX().getValue() + shape.getXForm().getLocPinX().getValue());

                an.getY().setValue(shape.getXForm().getPinY().getValue() + shape.getXForm().getLocPinY().getValue());
            }
        } else {
            an.getX().setValue(page.getPageSheet().getPrintProps().getPageLeftMargin().getValue());

            an.getY().setValue(page.getPageSheet().getPrintProps().getPageTopMargin().getValue());
        }

        page.getPageSheet().getAnnotations().add(an);

        m_an.getComment().setValue(getXmlHelperR().readTextValue());
    }

}
