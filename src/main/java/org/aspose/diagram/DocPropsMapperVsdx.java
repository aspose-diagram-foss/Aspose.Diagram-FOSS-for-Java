package org.aspose.diagram;

/**
 * Mapper for DocProps class (XML).
 */
class DocPropsMapperVsdx extends VsdxMapper {

    private DocProps m_DocProps;
    private DocumentSheet m_DocumentSheet;

    DocPropsMapperVsdx(DocumentSheet documentSheet, VsdxXmlHelper xmlHelper) {
        super(documentSheet.getDocProps().getNode(), xmlHelper);
        this.m_DocumentSheet = documentSheet;
        this.m_DocProps = documentSheet.getDocProps();
    }

    @Override
    protected void readChildElements() throws Exception {
        NullableString element = new NullableString();
        element.setValue("");
        while (this.getXmlHelperR().readCellElement(element, DiagramConst.DOCUMENT_SHEET)) {
            if (DGConst.DocPropsConst.OUTPUT_FORMAT.equals(element.getValue())) {
                loadOutputFormat();
            } else if (DGConst.DocPropsConst.LOCK_PREVIEW.equals(element.getValue())) {
                loadLockPreview();
            } else if (DGConst.DocPropsConst.ADD_MARKUP.equals(element.getValue())) {
                loadAddMarkup();
            } else if (DGConst.DocPropsConst.VIEW_MARKUP.equals(element.getValue())) {
                loadViewMarkup();
            } else if (DGConst.DocPropsConst.PREVIEW_QUALITY.equals(element.getValue())) {
                loadPreviewQuality();
            } else if (DGConst.DocPropsConst.PREVIEW_SCOPE.equals(element.getValue())) {
                loadPreviewScope();
            } else if (DGConst.DocPropsConst.DOC_LANG_ID.equals(element.getValue())) {
                loadDocLangID();
            } else if (DGConst.UserConst.USER.equals(element.getValue())) {
                new UsersMapperVsdx(this.m_DocumentSheet.getNode(),
                                    this.m_DocumentSheet.getUsers(),
                                    this.getXmlHelperR()).load();
            } else if (DGConst.PropConst.PROPERTY.equals(element.getValue())) {
                new PropsMapperVsdx(this.m_DocumentSheet.getNode(),
                                    this.m_DocumentSheet.getProps(),
                                    this.getXmlHelperR()).load();
            } else if (DGConst.ReviewerConst.REVIEWER.equals(element.getValue())) {
                new ReviewersMapperVsdx(this.m_DocumentSheet.getNode(),
                                        this.m_DocumentSheet.getReviewers(),
                                        this.getXmlHelperR()).load();
            }
        }
    }

    // -----------------------------------------------------------------
    // Load methods
    // -----------------------------------------------------------------
    void loadOutputFormat() {
        loadValue(this.m_DocProps.getOutputFormat().getUfe());
        this.m_DocProps.getOutputFormat().setValue(this.getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }

    void loadLockPreview() {
        loadValue(this.m_DocProps.getLockPreview());
    }

    void loadAddMarkup() {
        loadValue(this.m_DocProps.getAddMarkup());
    }

    void loadViewMarkup() {
        loadValue(this.m_DocProps.getViewMarkup());
    }

    void loadPreviewQuality() {
        loadValue(this.m_DocProps.getPreviewQuality());
    }

    void loadPreviewScope() {
        loadValue(this.m_DocProps.getPreviewScope().getUfe());
        this.m_DocProps.getPreviewScope().setValue(this.getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }

    void loadDocLangID() {
        loadValue(this.m_DocProps.getDocLangID().getUfe());
        String cultureName = this.getXmlHelperR().readAttribute(VsdxConst.V, "");
        this.m_DocProps.getDocLangID().setValue(VsdxUtils.cultureNameToLangID(cultureName));
        Diagram.DiagramNode diagramNode =
                (Diagram.DiagramNode) this.getNode().getParent().getParent();
        Diagram d = (Diagram) diagramNode.getObj();
        if (d != null && d.getDocLangID() < 0) {
            d.setDocLangID(this.m_DocProps.getDocLangID().getValue());
        }
    }

}
