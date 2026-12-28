package org.aspose.diagram;

/**
 * Mapper for PageSheetMapperVsdx class (Vsdx).
 */
class PageSheetMapperVsdx extends VsdxMapperDiagram {

    private Diagram m_Diagram;
    private PageSheet m_PageSheet;

    PageSheetMapperVsdx(Diagram diagram, PageSheet pageSheet, VsdxXmlHelper xmlHelper) {
        super(pageSheet.getNode(), xmlHelper);
        this.m_PageSheet = pageSheet;
        this.m_Diagram = diagram;
    }

    @Override
    protected void readChildElements() throws Exception {
        PagePropsMapperVsdx pagePropv = new PagePropsMapperVsdx(m_PageSheet.getPageProps(), getXmlHelperR());
        PageLayoutMapperVsdx pageLayoutv = new PageLayoutMapperVsdx(m_PageSheet.getPageLayout(), getXmlHelperR());
        PrintPropsMapperVsdx printv = new PrintPropsMapperVsdx(m_PageSheet.getPrintProps(), getXmlHelperR());
        ThemePropsMapperVsdx themev = new ThemePropsMapperVsdx(m_PageSheet.getThemeProps(), getXmlHelperR());
        RulerGridMapperVsdx rulerv = new RulerGridMapperVsdx(m_PageSheet.getRulerGrid(), getXmlHelperR());

        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readCellElement(element, getNode().getNodeName())) {
            pagePropv.loadChildElements(element.getValue());
            pageLayoutv.loadChildElements(element.getValue());
            printv.loadChildElements(element.getValue());
            themev.loadChildElements(element.getValue());
            rulerv.loadChildElements(element.getValue());
            switch (element.getValue()) {
                case DGConst.UserConst.USER:
                    loadUsers();
                    break;
                case DGConst.LayerConst.LAYER:
                    loadLayers();
                    break;
                case DGConst.PropConst.PROPERTY:
                    loadProps();
                    break;
                case DGConst.SmartTagDefConst.SMART_TAG_DEF:
                    loadSmartTagDefs();
                    break;
                default:
                    // no action
            }
        }
    }

    @Override
    protected void readAttributes() {
        m_PageSheet.setUniqueID(getXmlHelperR().readAttributeGuid(PageSheetConst.UNIQUE_ID, m_PageSheet.getUniqueID()));
        int fillStyleID = getXmlHelperR().readAttributeInt(PageSheetConst.FILL_STYLE, ShareConst.INT_DEFAULT_);
        int lineStyleID = getXmlHelperR().readAttributeInt(PageSheetConst.LINE_STYLE, ShareConst.INT_DEFAULT_);
        int textStyleID = getXmlHelperR().readAttributeInt(PageSheetConst.TEXT_STYLE, ShareConst.INT_DEFAULT_);

        m_PageSheet.setFillStyle(m_Diagram.getStyleSheets().getStyleSheet(fillStyleID));
        m_PageSheet.setLineStyle(m_Diagram.getStyleSheets().getStyleSheet(lineStyleID));
        m_PageSheet.setTextStyle(m_Diagram.getStyleSheets().getStyleSheet(textStyleID));
    }

    // -------------------------------------------------------------------------
    // Load methods
    // -------------------------------------------------------------------------

    void loadUsers() throws Exception {
        new UsersMapperVsdx(this.getNode(), m_PageSheet.getUsers(), getXmlHelperR()).load();
    }

    void loadSmartTagDefs() throws Exception {
        new SmartTagDefsMapperVsdx(this.getNode(), m_PageSheet.getSmartTagDefs(), getXmlHelperR()).load();
    }

    void loadProps() throws Exception {
        new PropsMapperVsdx(this.getNode(), m_PageSheet.getProps(), getXmlHelperR()).load();
    }

    void loadLayers() throws Exception {
        new LayersMapperVsdx(this.getNode(), m_PageSheet.getLayers(), getXmlHelperR()).load();
    }

    void loadPageWidth() {
        loadValue(m_PageSheet.getPageProps().getPageWidth());
    }

    void loadPageHeight() {
        loadValue(m_PageSheet.getPageProps().getPageHeight());
    }

    void loadShdwOffsetX() {
        loadValue(m_PageSheet.getPageProps().getShdwOffsetX());
    }

    void loadShdwOffsetY() {
        loadValue(m_PageSheet.getPageProps().getShdwOffsetY());
    }

    void loadPageScale() {
        loadValue(m_PageSheet.getPageProps().getPageScale());
    }

    void loadDrawingScale() {
        loadValue(m_PageSheet.getPageProps().getDrawingScale());
    }

    void loadDrawingSizeType() {
        loadValue(m_PageSheet.getPageProps().getDrawingSizeType().getUfe());
        m_PageSheet.getPageProps().getDrawingSizeType().setValue(
                getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT_));
    }

    void loadDrawingScaleType() {
        loadValue(m_PageSheet.getPageProps().getDrawingScaleType().getUfe());
        m_PageSheet.getPageProps().getDrawingScaleType().setValue(
                getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT_));
    }

    void loadInhibitSnap() {
        loadValue(m_PageSheet.getPageProps().getInhibitSnap());
    }

    void loadUIVisibility() {
        loadValue(m_PageSheet.getPageProps().getUIVisibility().getUfe());
        m_PageSheet.getPageProps().getUIVisibility().setValue(
                getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT_));
    }

    void loadShdwType() {
        loadValue(m_PageSheet.getPageProps().getShdwType().getUfe());
        m_PageSheet.getPageProps().getShdwType().setValue(
                getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT_));
    }

    void loadShdwObliqueAngle() {
        loadValue(m_PageSheet.getPageProps().getShdwObliqueAngle());
    }

    void loadShdwScaleFactor() {
        loadValue(m_PageSheet.getPageProps().getShdwScaleFactor());
    }

    void loadDrawingResizeType() {
        loadValue(m_PageSheet.getPageProps().getDrawingResizeType().getUfe());
        m_PageSheet.getPageProps().getDrawingResizeType().setValue(
                getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT_));
    }

    void loadResizePage() {
        loadValue(m_PageSheet.getPageLayout().getResizePage());
    }

    void loadEnableGrid() {
        loadValue(m_PageSheet.getPageLayout().getEnableGrid());
    }

    void loadDynamicsOff() {
        loadValue(m_PageSheet.getPageLayout().getDynamicsOff());
    }

    void loadCtrlAsInput() {
        loadValue(m_PageSheet.getPageLayout().getCtrlAsInput());
    }

    void loadPlaceStyle() {
        loadValue(m_PageSheet.getPageLayout().getPlaceStyle().getUfe());
        m_PageSheet.getPageLayout().getPlaceStyle().setValue(
                getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT_));
    }

    void loadRouteStyle() {
        loadValue(m_PageSheet.getPageLayout().getRouteStyle().getUfe());
        m_PageSheet.getPageLayout().getRouteStyle().setValue(
                getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT_));
    }

    void loadPlaceDepth() {
        loadValue(m_PageSheet.getPageLayout().getPlaceDepth().getUfe());
        m_PageSheet.getPageLayout().getPlaceDepth().setValue(
                getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT_));
    }

    void loadPlowCode() {
        loadValue(m_PageSheet.getPageLayout().getPlowCode());
    }

    void loadLineJumpCode() {
        loadValue(m_PageSheet.getPageLayout().getLineJumpCode().getUfe());
        m_PageSheet.getPageLayout().getLineJumpCode().setValue(
                getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT_));
    }

    void loadLineJumpStyle() {
        loadValue(m_PageSheet.getPageLayout().getLineJumpStyle().getUfe());
        m_PageSheet.getPageLayout().getLineJumpStyle().setValue(
                getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT_));
    }

    void loadPageLineJumpDirX() {
        loadValue(m_PageSheet.getPageLayout().getPageLineJumpDirX().getUfe());
        m_PageSheet.getPageLayout().getPageLineJumpDirX().setValue(
                getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT_));
    }

    void loadPageLineJumpDirY() {
        loadValue(m_PageSheet.getPageLayout().getPageLineJumpDirY().getUfe());
        m_PageSheet.getPageLayout().getPageLineJumpDirY().setValue(
                getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT_));
    }

    void loadLineToNodeX() {
        loadValue(m_PageSheet.getPageLayout().getLineToNodeX());
    }

    void loadLineToNodeY() {
        loadValue(m_PageSheet.getPageLayout().getLineToNodeY());
    }

    void loadBlockSizeX() {
        loadValue(m_PageSheet.getPageLayout().getBlockSizeX());
    }

    void loadBlockSizeY() {
        loadValue(m_PageSheet.getPageLayout().getBlockSizeY());
    }

    void loadAvenueSizeX() {
        loadValue(m_PageSheet.getPageLayout().getAvenueSizeX());
    }

    void loadAvenueSizeY() {
        loadValue(m_PageSheet.getPageLayout().getAvenueSizeY());
    }

    void loadLineToLineX() {
        loadValue(m_PageSheet.getPageLayout().getLineToLineX());
    }

    void loadLineToLineY() {
        loadValue(m_PageSheet.getPageLayout().getLineToLineY());
    }

    void loadLineJumpFactorX() {
        loadValue(m_PageSheet.getPageLayout().getLineJumpFactorX());
    }

    void loadLineJumpFactorY() {
        loadValue(m_PageSheet.getPageLayout().getLineJumpFactorY());
    }

    void loadLineAdjustFrom() {
        loadValue(m_PageSheet.getPageLayout().getLineAdjustFrom().getUfe());
        m_PageSheet.getPageLayout().getLineAdjustFrom().setValue(
                getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT_));
    }

    void loadLineAdjustTo() {
        loadValue(m_PageSheet.getPageLayout().getLineAdjustTo().getUfe());
        m_PageSheet.getPageLayout().getLineAdjustTo().setValue(
                getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT_));
    }

    void loadPlaceFlip() {
        loadValue(m_PageSheet.getPageLayout().getPlaceFlip().getUfe());
        // First read int value (original code reads twice; keep both calls)
        m_PageSheet.getPageLayout().getPlaceFlip().setValue(
                getXmlHelperR().readIntValue());
        m_PageSheet.getPageLayout().getPlaceFlip().setValue(
                getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT_));
    }

    void loadLineRouteExt() {
        loadValue(m_PageSheet.getPageLayout().getLineRouteExt().getUfe());
        m_PageSheet.getPageLayout().getLineRouteExt().setValue(
                getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT_));
    }

    void loadPageShapeSplit() {
        loadValue(m_PageSheet.getPageLayout().getPageShapeSplit());
    }

    void loadAvoidPageBreaks() {
        loadValue(m_PageSheet.getPageLayout().getAvoidPageBreaks());
    }

    // Print properties

    void loadPageLeftMargin() {
        loadValue(m_PageSheet.getPrintProps().getPageLeftMargin());
    }

    void loadPageRightMargin() {
        loadValue(m_PageSheet.getPrintProps().getPageRightMargin());
    }

    void loadPageTopMargin() {
        loadValue(m_PageSheet.getPrintProps().getPageTopMargin());
    }

    void loadPageBottomMargin() {
        loadValue(m_PageSheet.getPrintProps().getPageBottomMargin());
    }

    void loadScaleX() {
        loadValue(m_PageSheet.getPrintProps().getScaleX());
    }

    void loadScaleY() {
        loadValue(m_PageSheet.getPrintProps().getScaleY());
    }

    void loadPagesX() {
        loadValue(m_PageSheet.getPrintProps().getPagesX());
    }

    void loadPagesY() {
        loadValue(m_PageSheet.getPrintProps().getPagesY());
    }

    void loadCenterX() {
        loadValue(m_PageSheet.getPrintProps().getCenterX());
    }

    void loadCenterY() {
        loadValue(m_PageSheet.getPrintProps().getCenterY());
    }

    void loadOnPage() {
        loadValue(m_PageSheet.getPrintProps().getOnPage());
    }

    void loadPrintGrid() {
        loadValue(m_PageSheet.getPrintProps().getPrintGrid());
    }

    void loadPrintPageOrientation() {
        loadValue(m_PageSheet.getPrintProps().getPrintPageOrientation().getUfe());
        m_PageSheet.getPrintProps().getPrintPageOrientation()
                .setPrintPageOrientationValue(getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT_));
    }

    void loadPaperKind() {
        loadValue(m_PageSheet.getPrintProps().getPaperKind());
    }

    void loadPaperSource() {
        loadValue(m_PageSheet.getPrintProps().getPaperSource());
    }
}
