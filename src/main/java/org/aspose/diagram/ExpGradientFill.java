package org.aspose.diagram;

/**
 */
class ExpGradientFill {
    private GradientFill m_fill;
    private XmlTextWriter m_writer;

    ExpGradientFill(GradientFill fill, XmlTextWriter writer) {
        this.m_fill = fill;
        this.m_writer = writer;
    }

    void write() {
        m_writer.saveValue(DGConst.FillConst.FILL_GRADIENT_DIR, m_fill.getGradientDir());
        m_writer.saveValue(DGConst.FillConst.FILL_GRADIENT_ANGLE, m_fill.getGradientAngle());
        m_writer.saveValue(DGConst.FillConst.FILL_GRADIENT_ENABLED, m_fill.getGradientEnabled());
        writeFillGradient();
    }

    void writeFillGradient() {
        if (m_fill.getGradientStops().size() == 0) {
            return;
        }
        m_writer.writeStartElement(VsdxConst.SECTION);
        m_writer.writeAttributeString(VsdxConst.N, DGConst.FillConst.FILL_GRADIENT);
        for (GradientStop stop : m_fill.getGradientStops()) {
            writeGradientStop(stop);
        }
        m_writer.writeEndElement();
    }

    void writeGradientStop(GradientStop stop) {
        new ExpGradientStop(stop, m_writer).write();
    }
}
