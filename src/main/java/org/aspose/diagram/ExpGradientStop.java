package org.aspose.diagram;


class ExpGradientStop {
    private GradientStop m_stop;
    private XmlTextWriter m_writer;

    ExpGradientStop(GradientStop stop, XmlTextWriter writer) {
        this.m_stop = stop;
        this.m_writer = writer;
    }

    void write() {
        m_writer.writeStartElement(VsdxConst.ROW);
        m_writer.writeAttribute(DGConst.IX, m_stop.getIX());
        writeGradientStopColor();
        writeGradientStopColorTrans();
        writeGradientStopPosition();
        m_writer.writeEndElement();
    }

    // Write gradient stop color
    void writeGradientStopColor() {
        m_writer.saveValue(DGConst.GradientStopConst.GRADIENT_STOP_COLOR, m_stop.getColor());
    }

    // Write gradient stop color transparency
    void writeGradientStopColorTrans() {
        m_writer.saveValue(DGConst.GradientStopConst.GRADIENT_STOP_COLOR_TRANS, m_stop.getTransparency());
    }

    // Write gradient stop position
    void writeGradientStopPosition() {
        m_writer.saveValue(DGConst.GradientStopConst.GRADIENT_STOP_POSITION, m_stop.getPosition());
    }
}
