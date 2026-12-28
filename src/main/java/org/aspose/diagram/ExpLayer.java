package org.aspose.diagram;

class ExpLayer {
    private Layer m_layer;
    private XmlTextWriter m_writer;

    ExpLayer(Layer layer, XmlTextWriter writer) {
        this.m_layer = layer;
        this.m_writer = writer;
    }

    void write() {
        m_writer.writeStartElement(VsdxConst.ROW);
        m_writer.writeAttribute(DGConst.IX, m_layer.getIX());

        writeName();
        writeColor();
        writeStatus();
        writeVisible();
        writePrint();
        writeActive();
        writeLock();
        writeSnap();
        writeGlue();
        writeNameUniv();
        writeColorTrans();

        m_writer.writeEndElement();
    }

    void writeName() {
        m_writer.saveValue(DGConst.LayerConst.NAME, m_layer.getName());
    }

    void writeColor() {
        m_writer.saveValue(DGConst.LayerConst.COLOR, m_layer.getColor());
    }

    void writeStatus() {
        m_writer.saveValue(DGConst.LayerConst.STATUS, m_layer.getStatus());
    }

    void writeVisible() {
        m_writer.saveValue(DGConst.LayerConst.VISIBLE, m_layer.getVisible());
    }

    void writePrint() {
        m_writer.saveValue(DGConst.LayerConst.PRINT, m_layer.getPrint());
    }

    void writeActive() {
        m_writer.saveValue(DGConst.LayerConst.ACTIVE, m_layer.getActive());
    }

    void writeLock() {
        m_writer.saveValue(DGConst.LayerConst.LOCK, m_layer.getLock());
    }

    void writeSnap() {
        m_writer.saveValue(DGConst.LayerConst.SNAP, m_layer.getSnap());
    }

    void writeGlue() {
        m_writer.saveValue(DGConst.LayerConst.GLUE, m_layer.getGlue());
    }

    void writeNameUniv() {
        m_writer.saveValue(DGConst.LayerConst.NAME_UNIV, m_layer.getNameUniv());
    }

    void writeColorTrans() {
        m_writer.saveValue(DGConst.LayerConst.COLOR_TRANS, m_layer.getColorTrans());
    }
}
