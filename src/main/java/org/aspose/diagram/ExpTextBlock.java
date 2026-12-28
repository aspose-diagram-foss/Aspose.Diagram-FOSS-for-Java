package org.aspose.diagram;

class ExpTextBlock {
    private TextBlock m_TextBlock;
    private XmlTextWriter m_writer;

    ExpTextBlock(TextBlock textBlock, XmlTextWriter writer) {
        this.m_TextBlock = textBlock;
        this.m_writer = writer;
    }

    void write() {
        writeLeftMargin();
        writeRightMargin();
        writeTopMargin();
        writeBottomMargin();
        writeVerticalAlign();
        writeTextBkgnd();
        writeDefaultTabStop();
        writeTextDirection();
        writeTextBkgndTrans();
    }

    void writeLeftMargin() {
        m_writer.saveValue(DGConst.TextBlockConst.LEFT_MARGIN, m_TextBlock.getLeftMargin());
    }

    void writeRightMargin() {
        m_writer.saveValue(DGConst.TextBlockConst.RIGHT_MARGIN, m_TextBlock.getRightMargin());
    }

    void writeTopMargin() {
        m_writer.saveValue(DGConst.TextBlockConst.TOP_MARGIN, m_TextBlock.getTopMargin());
    }

    void writeBottomMargin() {
        m_writer.saveValue(DGConst.TextBlockConst.BOTTOM_MARGIN, m_TextBlock.getBottomMargin());
    }

    void writeVerticalAlign() {
        m_writer.saveValue(
                DGConst.TextBlockConst.VERTICAL_ALIGN,
                m_TextBlock.getVerticalAlign().getUfe(),
                (int) m_TextBlock.getVerticalAlign().getValue()
        );
    }

    void writeTextBkgnd() {
        m_writer.saveValue(DGConst.TextBlockConst.TEXT_BKGND, m_TextBlock.getTextBkgnd());
    }

    void writeDefaultTabStop() {
        m_writer.saveValue(DGConst.TextBlockConst.DEFAULT_TAB_STOP, m_TextBlock.getDefaultTabStop());
    }

    void writeTextDirection() {
        m_writer.saveValue(
                DGConst.TextBlockConst.TEXT_DIRECTION,
                m_TextBlock.getTextDirection().getUfe(),
                (int) m_TextBlock.getTextDirection().getValue()
        );
    }

    void writeTextBkgndTrans() {
        m_writer.saveValue(DGConst.TextBlockConst.TEXT_BKGND_TRANS, m_TextBlock.getTextBkgndTrans());
    }
}
