package org.aspose.diagram;

/**
 */
class ExpPageProps {
    private PageProps m_pageProps;
    private XmlTextWriter m_writer;

    ExpPageProps(PageProps ps, XmlTextWriter writer) {
        this.m_pageProps = ps;
        this.m_writer = writer;
    }

    void write() {
        writePageWidth();
        writePageHeight();
        writeShdwOffsetX();
        writeShdwOffsetY();
        writePageScale();
        writeDrawingScale();
        writeDrawingSizeType();
        writeDrawingResizeType();
        writeDrawingScaleType();
        writShdwType();
        writeInhibitSnap();
        writeUIVisibility();
        writeShdwObliqueAngle();
        writeShdwScaleFactor();
    }

    private void writePageWidth() {
        m_writer.saveValue(DGConst.PagePropsConst.PAGE_WIDTH, m_pageProps.getPageWidth());
    }

    private void writePageHeight() {
        m_writer.saveValue(DGConst.PagePropsConst.PAGE_HEIGHT, m_pageProps.getPageHeight());
    }

    private void writeShdwOffsetX() {
        m_writer.saveValue(DGConst.PagePropsConst.SHDW_OFFSET_X, m_pageProps.getShdwOffsetX());
    }

    private void writeShdwOffsetY() {
        m_writer.saveValue(DGConst.PagePropsConst.SHDW_OFFSET_Y, m_pageProps.getShdwOffsetY());
    }

    private void writePageScale() {
        m_writer.saveValue(DGConst.PagePropsConst.PAGE_SCALE, m_pageProps.getPageScale());
    }

    private void writeDrawingScale() {
        m_writer.saveValue(DGConst.PagePropsConst.DRAWING_SCALE, m_pageProps.getDrawingScale());
    }

    private void writeDrawingSizeType() {
        m_writer.saveValue(
                DGConst.PagePropsConst.DRAWING_SIZE_TYPE,
                m_pageProps.getDrawingSizeType().getUfe(),
                (int) m_pageProps.getDrawingSizeType().getValue());
    }

    private void writeDrawingResizeType() {
        m_writer.saveValue(
                DGConst.PagePropsConst.DRAWING_RESIZE_TYPE,
                m_pageProps.getDrawingResizeType().getUfe(),
                (int) m_pageProps.getDrawingResizeType().getValue());
    }

    private void writeDrawingScaleType() {
        m_writer.saveValue(
                DGConst.PagePropsConst.DRAWING_SCALE_TYPE,
                m_pageProps.getDrawingScaleType().getUfe(),
                (int) m_pageProps.getDrawingScaleType().getValue());
    }

    private void writShdwType() {
        m_writer.saveValue(
                DGConst.PagePropsConst.SHDW_TYPE,
                m_pageProps.getShdwType().getUfe(),
                (int) m_pageProps.getShdwType().getValue());
    }

    private void writeInhibitSnap() {
        m_writer.saveValue(DGConst.PagePropsConst.INHIBIT_SNAP, m_pageProps.getInhibitSnap());
    }

    private void writeUIVisibility() {
        m_writer.saveValue(
                DGConst.PagePropsConst.UI_VISIBILITY,
                m_pageProps.getUIVisibility().getUfe(),
                (int) m_pageProps.getUIVisibility().getValue());
    }

    private void writeShdwObliqueAngle() {
        m_writer.saveValue(DGConst.PagePropsConst.SHDW_OBLIQUE_ANGLE, m_pageProps.getShdwObliqueAngle());
    }

    private void writeShdwScaleFactor() {
        m_writer.saveValue(DGConst.PagePropsConst.SHDW_SCALE_FACTOR, m_pageProps.getShdwScaleFactor());
    }
}
