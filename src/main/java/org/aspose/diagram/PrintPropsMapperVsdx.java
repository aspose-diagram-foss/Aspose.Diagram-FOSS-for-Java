package org.aspose.diagram;

/**
 * Mapper for PrintProps class (Vsdx).
 */
class PrintPropsMapperVsdx extends VsdxMapper {

    // Private fields
    private PrintProps m_PrintProps;

    /**
     * Constructor.
     *
     * @param printprops   the PrintProps instance
     * @param xmlHelper    the VsdxXmlHelper instance
     */
    PrintPropsMapperVsdx(PrintProps printprops, VsdxXmlHelper xmlHelper) {
        super(printprops.getNode(), xmlHelper);
        this.m_PrintProps = printprops;
    }

    /**
     * Loads child elements based on the provided key.
     *
     * @param value the key identifying which child element to load
     */
    void loadChildElements(String value) {
        switch (value) {
            case DGConst.PrintPropsConst.PAGE_LEFT_MARGIN:
                loadPageLeftMargin();
                break;
            case DGConst.PrintPropsConst.PAGE_RIGHT_MARGIN:
                loadPageRightMargin();
                break;
            case DGConst.PrintPropsConst.PAGE_TOP_MARGIN:
                loadPageTopMargin();
                break;
            case DGConst.PrintPropsConst.PAGE_BOTTOM_MARGIN:
                loadPageBottomMargin();
                break;
            case DGConst.PrintPropsConst.SCALE_X:
                loadScaleX();
                break;
            case DGConst.PrintPropsConst.SCALE_Y:
                loadScaleY();
                break;
            case DGConst.PrintPropsConst.PAGES_X:
                loadPagesX();
                break;
            case DGConst.PrintPropsConst.PAGES_Y:
                loadPagesY();
                break;
            case DGConst.PrintPropsConst.CENTER_X:
                loadCenterX();
                break;
            case DGConst.PrintPropsConst.CENTER_Y:
                loadCenterY();
                break;
            case DGConst.PrintPropsConst.ON_PAGE:
                loadOnPage();
                break;
            case DGConst.PrintPropsConst.PRINT_GRID:
                loadPrintGrid();
                break;
            case DGConst.PrintPropsConst.PRINT_PAGE_ORIENTATION:
                loadPrintPageOrientation();
                break;
            case DGConst.PrintPropsConst.PAPER_KIND:
                loadPaperKind();
                break;
            case DGConst.PrintPropsConst.PAPER_SOURCE:
                loadPaperSource();
                break;
            default:
                // No action for unrecognized keys
                break;
        }
    }

    // ------------------------------------------------------------------------
    // Load methods
    // ------------------------------------------------------------------------

    void loadPageLeftMargin() {
        loadValue(m_PrintProps.getPageLeftMargin());
    }

    void loadPageRightMargin() {
        loadValue(m_PrintProps.getPageRightMargin());
    }

    void loadPageTopMargin() {
        loadValue(m_PrintProps.getPageTopMargin());
    }

    void loadPageBottomMargin() {
        loadValue(m_PrintProps.getPageBottomMargin());
    }

    void loadScaleX() {
        loadValue(m_PrintProps.getScaleX());
    }

    void loadScaleY() {
        loadValue(m_PrintProps.getScaleY());
    }

    void loadPagesX() {
        loadValue(m_PrintProps.getPagesX());
    }

    void loadPagesY() {
        loadValue(m_PrintProps.getPagesY());
    }

    void loadCenterX() {
        loadValue(m_PrintProps.getCenterX());
    }

    void loadCenterY() {
        loadValue(m_PrintProps.getCenterY());
    }

    void loadOnPage() {
        loadValue(m_PrintProps.getOnPage());
    }

    void loadPrintGrid() {
        loadValue(m_PrintProps.getPrintGrid());
    }

    void loadPrintPageOrientation() {
        // Load the Ufe value
        loadValue(m_PrintProps.getPrintPageOrientation().getUfe());

        // Load the orientation value from XML
        m_PrintProps.getPrintPageOrientation()
                .setPrintPageOrientationValue(
                        getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }

    void loadPaperKind() {
        loadValue(m_PrintProps.getPaperKind());
    }

    void loadPaperSource() {
        loadValue(m_PrintProps.getPaperSource());
    }

}
