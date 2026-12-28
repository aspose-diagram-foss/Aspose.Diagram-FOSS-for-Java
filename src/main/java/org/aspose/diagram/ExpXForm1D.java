package org.aspose.diagram;

class ExpXForm1D {
    private XForm1D m_XForm1D;
    private XmlTextWriter m_writer;

    ExpXForm1D(XForm1D xForm1D, XmlTextWriter writer) {
        this.m_XForm1D = xForm1D;
        this.m_writer = writer;
    }

    void write() {
        writeBeginX();
        writeBeginY();
        writeEndX();
        writeEndY();
    }

    void writeBeginX() {
        m_writer.saveValue(DGConst.XForm1DConst.BEGIN_X, m_XForm1D.getBeginX());
    }

    void writeBeginY() {
        m_writer.saveValue(DGConst.XForm1DConst.BEGIN_Y, m_XForm1D.getBeginY());
    }

    void writeEndX() {
        m_writer.saveValue(DGConst.XForm1DConst.END_X, m_XForm1D.getEndX());
    }

    void writeEndY() {
        m_writer.saveValue(DGConst.XForm1DConst.END_Y, m_XForm1D.getEndY());
    }
}
