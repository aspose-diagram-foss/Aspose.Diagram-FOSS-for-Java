package org.aspose.diagram;

/**
 * Mapper for Reviewers class (Vsdx).
 */
class ReviewersMapperVsdx extends VsdxMapperSection {

    // Private fields
    private Reviewer m_Reviewer;
    private ReviewerCollection m_Reviewers;

    // Public constructor
    ReviewersMapperVsdx(Node parentNode, ReviewerCollection res, VsdxXmlHelper xmlHelper) {
        super(parentNode, xmlHelper);
        this.m_Reviewers = res;
    }

    // Protected overridden methods
    @Override
    protected void readChildElements() {
        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readSectionElement(element, VsdxConst.SECTION)) {
            if (element.getValue().equals(VsdxConst.ROW)) {
                newReviewer();
            } else if (element.getValue().equals(DGConst.ReviewerConst.REVIEWER_ID)) {
                loadReviewerID();
            } else if (element.getValue().equals(DGConst.ReviewerConst.NAME)) {
                loadName();
            } else if (element.getValue().equals(DGConst.ReviewerConst.INITIALS)) {
                loadInitials();
            } else if (element.getValue().equals(DGConst.ReviewerConst.COLOR)) {
                loadColor();
            } else if (element.getValue().equals(DGConst.ReviewerConst.CURRENT_INDEX)) {
                loadCurrentIndex();
            }
        }
    }

    @Override
    protected void readAttributes() {
    }

    // Public methods
    void newReviewer() {
        int ix = getXmlHelperR().readAttributeInt(DGConst.IX, ShareConst.INT_DEFAULT);

        m_Reviewer = new Reviewer(getNode());
        m_Reviewer.setIX(ix);
        m_Reviewers.add(m_Reviewer);
    }

    void loadReviewerID() {
        loadValue(m_Reviewer.getReviewerID());
    }

    void loadName() {
        loadValue(m_Reviewer.getName());
    }

    void loadInitials() {
        loadValue(m_Reviewer.getInitials());
    }

    void loadColor() {
        loadValue(m_Reviewer.getColor());
    }

    void loadCurrentIndex() {
        loadValue(m_Reviewer.getCurrentIndex());
    }
}
