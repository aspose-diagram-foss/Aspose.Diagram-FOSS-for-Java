package org.aspose.diagram;

/**
 * Mapper for PageLayout class (Vsdx).
 */
class PageLayoutMapperVsdx extends VsdxMapper {

    private PageLayout m_PageLayout;

    PageLayoutMapperVsdx(PageLayout pageLayout, VsdxXmlHelper xmlHelper) {
        super(pageLayout.getNode(), xmlHelper);
        this.m_PageLayout = pageLayout;
    }

    void loadChildElements(String value) {
        switch (value) {
            case DGConst.PageLayoutConst.RESIZE_PAGE:
                loadResizePage();
                break;
            case DGConst.PageLayoutConst.ENABLE_GRID:
                loadEnableGrid();
                break;
            case DGConst.PageLayoutConst.DYNAMICS_OFF:
                loadDynamicsOff();
                break;
            case DGConst.PageLayoutConst.CTRL_AS_INPUT:
                loadCtrlAsInput();
                break;
            case DGConst.PageLayoutConst.PLACE_STYLE:
                loadPlaceStyle();
                break;
            case DGConst.PageLayoutConst.ROUTE_STYLE:
                loadRouteStyle();
                break;
            case DGConst.PageLayoutConst.PLACE_DEPTH:
                loadPlaceDepth();
                break;
            case DGConst.PageLayoutConst.PLOW_CODE:
                loadPlowCode();
                break;
            case DGConst.PageLayoutConst.LINE_JUMP_CODE:
                loadLineJumpCode();
                break;
            case DGConst.PageLayoutConst.LINE_JUMP_STYLE:
                loadLineJumpStyle();
                break;
            case DGConst.PageLayoutConst.PAGE_LINE_JUMP_DIR_X:
                loadPageLineJumpDirX();
                break;
            case DGConst.PageLayoutConst.PAGE_LINE_JUMP_DIR_Y:
                loadPageLineJumpDirY();
                break;
            case DGConst.PageLayoutConst.LINE_TO_NODE_X:
                loadLineToNodeX();
                break;
            case DGConst.PageLayoutConst.LINE_TO_NODE_Y:
                loadLineToNodeY();
                break;
            case DGConst.PageLayoutConst.BLOCK_SIZE_X:
                loadBlockSizeX();
                break;
            case DGConst.PageLayoutConst.BLOCK_SIZE_Y:
                loadBlockSizeY();
                break;
            case DGConst.PageLayoutConst.AVENUE_SIZE_X:
                loadAvenueSizeX();
                break;
            case DGConst.PageLayoutConst.AVENUE_SIZE_Y:
                loadAvenueSizeY();
                break;
            case DGConst.PageLayoutConst.LINE_TO_LINE_X:
                loadLineToLineX();
                break;
            case DGConst.PageLayoutConst.LINE_TO_LINE_Y:
                loadLineToLineY();
                break;
            case DGConst.PageLayoutConst.LINE_JUMP_FACTOR_X:
                loadLineJumpFactorX();
                break;
            case DGConst.PageLayoutConst.LINE_JUMP_FACTOR_Y:
                loadLineJumpFactorY();
                break;
            case DGConst.PageLayoutConst.LINE_ADJUST_FROM:
                loadLineAdjustFrom();
                break;
            case DGConst.PageLayoutConst.LINE_ADJUST_TO:
                loadLineAdjustTo();
                break;
            case DGConst.PageLayoutConst.PLACE_FLIP:
                loadPlaceFlip();
                break;
            case DGConst.PageLayoutConst.LINE_ROUTE_EXT:
                loadLineRouteExt();
                break;
            case DGConst.PageLayoutConst.PAGE_SHAPE_SPLIT:
                loadPageShapeSplit();
                break;
            case DGConst.PageLayoutConst.AVOID_PAGE_BREAKS:
                loadAvoidPageBreaks();
                break;
            default:
                // No action for unknown keys
                break;
        }
    }

    // -----------------------------------------------------------------
    // Load methods
    // -----------------------------------------------------------------

    void loadResizePage() {
        loadValue(m_PageLayout.getResizePage());
    }

    void loadEnableGrid() {
        loadValue(m_PageLayout.getEnableGrid());
    }

    void loadDynamicsOff() {
        loadValue(m_PageLayout.getDynamicsOff());
    }

    void loadCtrlAsInput() {
        loadValue(m_PageLayout.getCtrlAsInput());
    }

    void loadPlaceStyle() {
        loadValue(m_PageLayout.getPlaceStyle().getUfe());
        m_PageLayout.getPlaceStyle().setValue(
                getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }

    void loadRouteStyle() {
        loadValue(m_PageLayout.getRouteStyle().getUfe());
        m_PageLayout.getRouteStyle().setValue(
                getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }

    void loadPlaceDepth() {
        loadValue(m_PageLayout.getPlaceDepth().getUfe());
        m_PageLayout.getPlaceDepth().setValue(
                getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }

    void loadPlowCode() {
        loadValue(m_PageLayout.getPlowCode());
    }

    void loadLineJumpCode() {
        loadValue(m_PageLayout.getLineJumpCode().getUfe());
        m_PageLayout.getLineJumpCode().setValue(
                getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }

    void loadLineJumpStyle() {
        loadValue(m_PageLayout.getLineJumpStyle().getUfe());
        m_PageLayout.getLineJumpStyle().setValue(
                getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }

    void loadPageLineJumpDirX() {
        loadValue(m_PageLayout.getPageLineJumpDirX().getUfe());
        m_PageLayout.getPageLineJumpDirX().setValue(
                getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }

    void loadPageLineJumpDirY() {
        loadValue(m_PageLayout.getPageLineJumpDirY().getUfe());
        m_PageLayout.getPageLineJumpDirY().setValue(
                getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }

    void loadLineToNodeX() {
        loadValue(m_PageLayout.getLineToNodeX());
    }

    void loadLineToNodeY() {
        loadValue(m_PageLayout.getLineToNodeY());
    }

    void loadBlockSizeX() {
        loadValue(m_PageLayout.getBlockSizeX());
    }

    void loadBlockSizeY() {
        loadValue(m_PageLayout.getBlockSizeY());
    }

    void loadAvenueSizeX() {
        loadValue(m_PageLayout.getAvenueSizeX());
    }

    void loadAvenueSizeY() {
        loadValue(m_PageLayout.getAvenueSizeY());
    }

    void loadLineToLineX() {
        loadValue(m_PageLayout.getLineToLineX());
    }

    void loadLineToLineY() {
        loadValue(m_PageLayout.getLineToLineY());
    }

    void loadLineJumpFactorX() {
        loadValue(m_PageLayout.getLineJumpFactorX());
    }

    void loadLineJumpFactorY() {
        loadValue(m_PageLayout.getLineJumpFactorY());
    }

    void loadLineAdjustFrom() {
        loadValue(m_PageLayout.getLineAdjustFrom().getUfe());
        m_PageLayout.getLineAdjustFrom().setValue(
                getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }

    void loadLineAdjustTo() {
        loadValue(m_PageLayout.getLineAdjustTo().getUfe());
        m_PageLayout.getLineAdjustTo().setValue(
                getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }

    void loadPlaceFlip() {
        loadValue(m_PageLayout.getPlaceFlip().getUfe());
        m_PageLayout.getPlaceFlip().setValue(getXmlHelperR().readIntValue());
        m_PageLayout.getPlaceFlip().setValue(
                getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }

    void loadLineRouteExt() {
        loadValue(m_PageLayout.getLineRouteExt().getUfe());
        m_PageLayout.getLineRouteExt().setValue(
                getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }

    void loadPageShapeSplit() {
        loadValue(m_PageLayout.getPageShapeSplit());
    }

    void loadAvoidPageBreaks() {
        loadValue(m_PageLayout.getAvoidPageBreaks());
    }

}
