package org.aspose.diagram;

/**
 */
class ExpForeign {
    private Foreign m_foreign;
    private XmlTextWriter m_writer;

    ExpForeign(Foreign foreign, XmlTextWriter writer) {
        this.m_foreign = foreign;
        this.m_writer = writer;
    }

    void write() {
        writeImgOffsetX();
        writeImgOffsetY();
        writeImgWidth();
        writeImgHeight();
    }

    void writeImgOffsetX() {
        m_writer.saveValue(DGConst.ForeignConst.IMG_OFFSET_X, m_foreign.getImgOffsetX());
    }

    void writeImgOffsetY() {
        m_writer.saveValue(DGConst.ForeignConst.IMG_OFFSET_Y, m_foreign.getImgOffsetY());
    }

    void writeImgWidth() {
        m_writer.saveValue(DGConst.ForeignConst.IMG_WIDTH, m_foreign.getImgWidth());
    }

    void writeImgHeight() {
        m_writer.saveValue(DGConst.ForeignConst.IMG_HEIGHT, m_foreign.getImgHeight());
    }
}
