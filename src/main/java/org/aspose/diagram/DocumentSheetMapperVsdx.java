package org.aspose.diagram;

/**
 * Mapper for DocumentSheetMapperXML class (Vsdx).
 */
class DocumentSheetMapperVsdx extends VsdxMapperDiagram {

    // Private fields
    private Diagram m_diagram;
    private DocumentSheet m_DocumentSheet;

    /**
     * Public constructor.
     *
     * @param diagram   the diagram instance
     * @param xmlHelper the VSDX XML helper
     */
    DocumentSheetMapperVsdx(Diagram diagram, VsdxXmlHelper xmlHelper) {
        super(diagram.getDocumentSheet().getNode(), xmlHelper);
        this.m_diagram = diagram;
        this.m_DocumentSheet = diagram.getDocumentSheet();
    }

    // ------------------------------------------------------------------------
    // Protected overridden methods
    // ------------------------------------------------------------------------

    @Override
    protected void readChildElements() throws Exception {
        new DocPropsMapperVsdx(m_DocumentSheet, m_vsdxXmlHelperR).load();
    }

    @Override
    protected void readAttributes() {
        m_DocumentSheet.setName(
                getXmlHelperR().readAttribute(DocumentSheetConst.NAME, m_DocumentSheet.getName()));

        m_DocumentSheet.setNameU(
                getXmlHelperR().readAttribute(DocumentSheetConst.NAME_U, m_DocumentSheet.getNameU()));

        m_DocumentSheet.setUniqueID(
                getXmlHelperR().readAttributeGuid(DocumentSheetConst.UNIQUE_ID, m_DocumentSheet.getUniqueID()));

        int fillStyleID = getXmlHelperR().readAttributeInt(DocumentSheetConst.FILL_STYLE,
                ShareConst.INT_DEFAULT_);
        int lineStyleID = getXmlHelperR().readAttributeInt(DocumentSheetConst.LINE_STYLE,
                ShareConst.INT_DEFAULT_);
        int textStyleID = getXmlHelperR().readAttributeInt(DocumentSheetConst.TEXT_STYLE,
                ShareConst.INT_DEFAULT_);

        m_DocumentSheet.setFillStyle(
                m_diagram.getStyleSheets().getStyleSheet(fillStyleID));

        m_DocumentSheet.setLineStyle(
                m_diagram.getStyleSheets().getStyleSheet(lineStyleID));

        m_DocumentSheet.setTextStyle(
                m_diagram.getStyleSheets().getStyleSheet(textStyleID));
    }

    
}
