package org.aspose.diagram;

class ExpPageLayout {
    private PageLayout m_layout;
    private XmlTextWriter m_writer;

    ExpPageLayout(PageLayout layout, XmlTextWriter writer) {
        this.m_layout = layout;
        this.m_writer = writer;
    }

    void write() {
        writeResizePage();
        writeEnableGrid();
        writeDynamicsOff();
        writeCtrlAsInput();
        writePlaceStyle();
        writeRouteStyle();
        writePlaceDepth();
        writePlowCode();
        writeLineJumpCode();
        writeLineJumpStyle();
        writePageLineJumpDirX();
        writePageLineJumpDirY();
        writeLineToNodeX();
        writeLineToNodeY();
        writeBlockSizeX();
        writeBlockSizeY();
        writeAvenueSizeX();
        writeAvenueSizeY();
        writeLineToLineX();
        writeLineToLineY();
        writeLineJumpFactorX();
        writeLineJumpFactorY();
        writeLineAdjustFrom();
        writeLineAdjustTo();
        writePlaceFlip();
        writeLineRouteExt();
        writePageShapeSplit();
    }

    private void saveAttributes() {
        m_writer.writeBoolAttribute(DGConst.DEL, m_layout.getDel());
    }

    void writeResizePage() {
        m_writer.saveValue(DGConst.PageLayoutConst.RESIZE_PAGE, m_layout.getResizePage());
    }

    void writeEnableGrid() {
        m_writer.saveValue(DGConst.PageLayoutConst.ENABLE_GRID, m_layout.getEnableGrid());
    }

    void writeDynamicsOff() {
        m_writer.saveValue(DGConst.PageLayoutConst.DYNAMICS_OFF, m_layout.getDynamicsOff());
    }

    void writeCtrlAsInput() {
        m_writer.saveValue(DGConst.PageLayoutConst.CTRL_AS_INPUT, m_layout.getCtrlAsInput());
    }

    void writePlaceStyle() {
        m_writer.saveValue(DGConst.PageLayoutConst.PLACE_STYLE,
                m_layout.getPlaceStyle().getUfe(),
                (int) m_layout.getPlaceStyle().getValue());
    }

    void writeRouteStyle() {
        m_writer.saveValue(DGConst.PageLayoutConst.ROUTE_STYLE,
                m_layout.getRouteStyle().getUfe(),
                (int) m_layout.getRouteStyle().getValue());
    }

    void writePlaceDepth() {
        m_writer.saveValue(DGConst.PageLayoutConst.PLACE_DEPTH,
                m_layout.getPlaceDepth().getUfe(),
                (int) m_layout.getPlaceDepth().getValue());
    }

    void writePlowCode() {
        m_writer.saveValue(DGConst.PageLayoutConst.PLOW_CODE, m_layout.getPlowCode());
    }

    void writeLineJumpCode() {
        m_writer.saveValue(DGConst.PageLayoutConst.LINE_JUMP_CODE,
                m_layout.getLineJumpCode().getUfe(),
                (int) m_layout.getLineJumpCode().getValue());
    }

    void writeLineJumpStyle() {
        m_writer.saveValue(DGConst.PageLayoutConst.LINE_JUMP_STYLE,
                m_layout.getLineJumpStyle().getUfe(),
                (int) m_layout.getLineJumpStyle().getValue());
    }

    void writePageLineJumpDirX() {
        m_writer.saveValue(DGConst.PageLayoutConst.PAGE_LINE_JUMP_DIR_X,
                m_layout.getPageLineJumpDirX().getUfe(),
                (int) m_layout.getPageLineJumpDirX().getValue());
    }

    void writePageLineJumpDirY() {
        m_writer.saveValue(DGConst.PageLayoutConst.PAGE_LINE_JUMP_DIR_Y,
                m_layout.getPageLineJumpDirY().getUfe(),
                (int) m_layout.getPageLineJumpDirY().getValue());
    }

    void writeLineToNodeX() {
        m_writer.saveValue(DGConst.PageLayoutConst.LINE_TO_NODE_X, m_layout.getLineToNodeX());
    }

    void writeLineToNodeY() {
        m_writer.saveValue(DGConst.PageLayoutConst.LINE_TO_NODE_Y, m_layout.getLineToNodeY());
    }

    void writeBlockSizeX() {
        m_writer.saveValue(DGConst.PageLayoutConst.BLOCK_SIZE_X, m_layout.getBlockSizeX());
    }

    void writeBlockSizeY() {
        m_writer.saveValue(DGConst.PageLayoutConst.BLOCK_SIZE_Y, m_layout.getBlockSizeY());
    }

    void writeAvenueSizeX() {
        m_writer.saveValue(DGConst.PageLayoutConst.AVENUE_SIZE_X, m_layout.getAvenueSizeX());
    }

    void writeAvenueSizeY() {
        m_writer.saveValue(DGConst.PageLayoutConst.AVENUE_SIZE_Y, m_layout.getAvenueSizeY());
    }

    void writeLineToLineX() {
        m_writer.saveValue(DGConst.PageLayoutConst.LINE_TO_LINE_X, m_layout.getLineToLineX());
    }

    void writeLineToLineY() {
        m_writer.saveValue(DGConst.PageLayoutConst.LINE_TO_LINE_Y, m_layout.getLineToLineY());
    }

    void writeLineJumpFactorX() {
        m_writer.saveValue(DGConst.PageLayoutConst.LINE_JUMP_FACTOR_X, m_layout.getLineJumpFactorX());
    }

    void writeLineJumpFactorY() {
        m_writer.saveValue(DGConst.PageLayoutConst.LINE_JUMP_FACTOR_Y, m_layout.getLineJumpFactorY());
    }

    void writeLineAdjustFrom() {
        m_writer.saveValue(DGConst.PageLayoutConst.LINE_ADJUST_FROM,
                m_layout.getLineAdjustFrom().getUfe(),
                (int) m_layout.getLineAdjustFrom().getValue());
    }

    void writeLineAdjustTo() {
        m_writer.saveValue(DGConst.PageLayoutConst.LINE_ADJUST_TO,
                m_layout.getLineAdjustTo().getUfe(),
                (int) m_layout.getLineAdjustTo().getValue());
    }

    void writePlaceFlip() {
        m_writer.saveValue(DGConst.PageLayoutConst.PLACE_FLIP,
                m_layout.getPlaceFlip().getUfe(),
                (int) m_layout.getPlaceFlip().getValue());
    }

    void writeLineRouteExt() {
        m_writer.saveValue(DGConst.PageLayoutConst.LINE_ROUTE_EXT,
                m_layout.getLineRouteExt().getUfe(),
                (int) m_layout.getLineRouteExt().getValue());
    }

    void writePageShapeSplit() {
        m_writer.saveValue(DGConst.PageLayoutConst.PAGE_SHAPE_SPLIT, m_layout.getPageShapeSplit());
    }
}
