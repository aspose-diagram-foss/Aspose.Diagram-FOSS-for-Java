package org.aspose.diagram;

/**
 */
class ExpDocProps {
    private DocProps m_docProps;
    private XmlTextWriter m_writer;

    ExpDocProps(DocProps doc, XmlTextWriter writer) {
        this.m_docProps = doc;
        this.m_writer = writer;
    }

    void write() {
        writeOutputFormat();
        writeLockPreview();
        writeAddMarkup();
        writeViewMarkup();
        writePreviewQuality();
        writePreviewScope();
        writeDocLangID();
    }

    void writeOutputFormat() {
        m_writer.saveValue(DGConst.DocPropsConst.OUTPUT_FORMAT,
                m_docProps.getOutputFormat().getUfe(),
                (int) m_docProps.getOutputFormat().getValue());
    }

    void writeLockPreview() {
        m_writer.saveValue(DGConst.DocPropsConst.LOCK_PREVIEW,
                m_docProps.getLockPreview());
    }

    void writeAddMarkup() {
        m_writer.saveValue(DGConst.DocPropsConst.ADD_MARKUP,
                m_docProps.getAddMarkup());
    }

    void writeViewMarkup() {
        m_writer.saveValue(DGConst.DocPropsConst.VIEW_MARKUP,
                m_docProps.getViewMarkup());
    }

    void writePreviewQuality() {
        m_writer.saveValue(DGConst.DocPropsConst.PREVIEW_QUALITY,
                m_docProps.getPreviewQuality());
    }

    void writePreviewScope() {
        m_writer.saveValue(DGConst.DocPropsConst.PREVIEW_SCOPE,
                m_docProps.getPreviewScope().getUfe(),
                (int) m_docProps.getPreviewScope().getValue());
    }

    void writeDocLangID() {
        m_writer.saveValue(DGConst.DocPropsConst.DOC_LANG_ID,
                VsdxUtils.cultureNameFromLangID(m_docProps.getDocLangID().getValue()));
    }
}
