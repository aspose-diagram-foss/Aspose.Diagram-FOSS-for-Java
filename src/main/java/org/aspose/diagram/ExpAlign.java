package org.aspose.diagram;

/**
 */
class ExpAlign {
    private Align m_Align;
    private XmlTextWriter m_writer;

    ExpAlign(Align align, XmlTextWriter writer) {
        this.m_Align = align;
        this.m_writer = writer;
    }

    void write() {
        writeAlignLeft();
        writeAlignCenter();
        writeAlignRight();
        writeAlignTop();
        writeAlignMiddle();
        writeAlignBottom();
    }

    void writeAlignLeft() {
        m_writer.saveValue(DGConst.AlignConst.ALIGN_LEFT, m_Align.getAlignLeft());
    }

    void writeAlignCenter() {
        m_writer.saveValue(DGConst.AlignConst.ALIGN_CENTER, m_Align.getAlignCenter());
    }

    void writeAlignRight() {
        m_writer.saveValue(DGConst.AlignConst.ALIGN_RIGHT, m_Align.getAlignRight());
    }

    void writeAlignTop() {
        m_writer.saveValue(DGConst.AlignConst.ALIGN_TOP, m_Align.getAlignTop());
    }

    void writeAlignMiddle() {
        m_writer.saveValue(DGConst.AlignConst.ALIGN_MIDDLE, m_Align.getAlignMiddle());
    }

    void writeAlignBottom() {
        m_writer.saveValue(DGConst.AlignConst.ALIGN_BOTTOM, m_Align.getAlignBottom());
    }
}
