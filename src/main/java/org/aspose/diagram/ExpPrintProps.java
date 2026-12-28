package org.aspose.diagram;

/**
 */
class ExpPrintProps {
    private PrintProps m_PrintProps;
    private XmlTextWriter m_writer;

    ExpPrintProps(PrintProps printProps, XmlTextWriter writer) {
        this.m_PrintProps = printProps;
        this.m_writer = writer;
    }

    void write() {
        writePageLeftMargin();
        writePageRightMargin();
        writePageTopMargin();
        writePageBottomMargin();
        writeScaleX();
        writeScaleY();
        writePagesX();
        writePagesY();
        writeCenterX();
        writeCenterY();
        writeOnPage();
        writePrintGrid();
        writPrintPageOrientation();
        writePaperKind();
        writePaperSource();
    }

    private void saveAttributes() {
        // Assuming Del is a boolean property on PrintProps
        m_writer.writeBoolAttribute(DGConst.DEL, m_PrintProps.getDel());
    }

    void writePageLeftMargin() {
        m_writer.saveValue(DGConst.PrintPropsConst.PAGE_LEFT_MARGIN, m_PrintProps.getPageLeftMargin());
    }

    void writePageRightMargin() {
        m_writer.saveValue(DGConst.PrintPropsConst.PAGE_RIGHT_MARGIN, m_PrintProps.getPageRightMargin());
    }

    void writePageTopMargin() {
        m_writer.saveValue(DGConst.PrintPropsConst.PAGE_TOP_MARGIN, m_PrintProps.getPageTopMargin());
    }

    void writePageBottomMargin() {
        m_writer.saveValue(DGConst.PrintPropsConst.PAGE_BOTTOM_MARGIN, m_PrintProps.getPageBottomMargin());
    }

    void writeScaleX() {
        m_writer.saveValue(DGConst.PrintPropsConst.SCALE_X, m_PrintProps.getScaleX());
    }

    void writeScaleY() {
        m_writer.saveValue(DGConst.PrintPropsConst.SCALE_Y, m_PrintProps.getScaleY());
    }

    void writePagesX() {
        m_writer.saveValue(DGConst.PrintPropsConst.PAGES_X, m_PrintProps.getPagesX());
    }

    void writePagesY() {
        m_writer.saveValue(DGConst.PrintPropsConst.PAGES_Y, m_PrintProps.getPagesY());
    }

    void writeCenterX() {
        m_writer.saveValue(DGConst.PrintPropsConst.CENTER_X, m_PrintProps.getCenterX());
    }

    void writeCenterY() {
        m_writer.saveValue(DGConst.PrintPropsConst.CENTER_Y, m_PrintProps.getCenterY());
    }

    void writeOnPage() {
        m_writer.saveValue(DGConst.PrintPropsConst.ON_PAGE, m_PrintProps.getOnPage());
    }

    void writePrintGrid() {
        m_writer.saveValue(DGConst.PrintPropsConst.PRINT_GRID, m_PrintProps.getPrintGrid());
    }

    void writPrintPageOrientation() {
        // Assuming PrintPageOrientation has properties Ufe (boolean) and Value (numeric)
        m_writer.saveValue(
                DGConst.PrintPropsConst.PRINT_PAGE_ORIENTATION,
                m_PrintProps.getPrintPageOrientation().getUfe(),
                (int) m_PrintProps.getPrintPageOrientation().getValue()
        );
    }

    void writePaperKind() {
        m_writer.saveValue(DGConst.PrintPropsConst.PAPER_KIND, m_PrintProps.getPaperKind());
    }

    void writePaperSource() {
        m_writer.saveValue(DGConst.PrintPropsConst.PAPER_SOURCE, m_PrintProps.getPaperSource());
    }
}
