package org.aspose.diagram;

/**
 */
class ExpLine {
    private Line m_line;
    private XmlTextWriter m_writer;

    ExpLine(Line line, XmlTextWriter writer) {
        this.m_line = line;
        this.m_writer = writer;
    }

    void write() {
        writeLineWeight();
        writeCompoundType();
        writeLineColor();
        writeLinePattern();
        writeLineRounding();
        writeEndArrowSize();
        writeBeginArrow();
        writeEndArrow();
        writeLineCap();
        writeBeginArrowSize();
        writeLineColorTrans();
    }

    void writeLineWeight() {
        m_writer.saveValue(DGConst.LineConst.LINE_WEIGHT, m_line.getLineWeight());
    }

    void writeCompoundType() {
        m_writer.saveValue(DGConst.LineConst.COMPOUND_TYPE,
                m_line.getCompoundType().getUfe(),
                (int) m_line.getCompoundType().getValue());
    }

    void writeLineColor() {
        m_writer.saveValue(DGConst.LineConst.LINE_COLOR, m_line.getLineColor());
    }

    void writeLinePattern() {
        m_writer.saveValue(DGConst.LineConst.LINE_PATTERN, m_line.getLinePattern());
    }

    void writeLineRounding() {
        m_writer.saveValue(DGConst.LineConst.ROUNDING, m_line.getRounding());
    }

    void writeEndArrowSize() {
        m_writer.saveValue(DGConst.LineConst.END_ARROW_SIZE, m_line.getEndArrowSize());
    }

    void writeBeginArrow() {
        m_writer.saveValue(DGConst.LineConst.BEGIN_ARROW, m_line.getBeginArrow());
    }

    void writeEndArrow() {
        m_writer.saveValue(DGConst.LineConst.END_ARROW, m_line.getEndArrow());
    }

    void writeLineCap() {
        m_writer.saveValue(DGConst.LineConst.LINE_CAP, m_line.getLineCap());
    }

    void writeBeginArrowSize() {
        m_writer.saveValue(DGConst.LineConst.BEGIN_ARROW_SIZE, m_line.getBeginArrowSize());
    }

    void writeLineColorTrans() {
        m_writer.saveValue(DGConst.LineConst.LINE_COLOR_TRANS, m_line.getLineColorTrans());
    }
}
