package org.aspose.diagram;

/**
 */
class ExpFill {
    private Fill m_fill;
    private XmlTextWriter m_writer;

    ExpFill(Fill fill, XmlTextWriter writer) {
        this.m_fill = fill;
        this.m_writer = writer;
    }

    void write() {
        writeFillForegnd();
        writeFillBkgnd();
        writeFillPattern();
        writeShdwForegnd();
        writeShdwBkgnd();
        writeShdwPattern();
        writeFillForegndTrans();
        writeFillBkgndTrans();
        writeShdwForegndTrans();
        writeShdwBkgndTrans();
        writeShapeShdwType();
        writeShapeShdwOffsetX();
        writeShapeShdwOffsetY();
        writeShapeShdwObliqueAngle();
        writeShapeShdwScaleFactor();
        writeShapeShdwShow();
        writeShapeShdwBlur();
    }

    void writeFillForegnd() {
        m_writer.saveValue(DGConst.FillConst.FILL_FOREGND, m_fill.getFillForegnd());
    }

    void writeFillBkgnd() {
        m_writer.saveValue(DGConst.FillConst.FILL_BKGND, m_fill.getFillBkgnd());
    }

    void writeFillPattern() {
        m_writer.saveValue(DGConst.FillConst.FILL_PATTERN, m_fill.getFillPattern());
    }

    void writeShdwForegnd() {
        m_writer.saveValue(DGConst.FillConst.SHDW_FOREGND, m_fill.getShdwForegnd());
    }

    void writeShdwBkgnd() {
        m_writer.saveValue(DGConst.FillConst.SHDW_BKGND, m_fill.getShdwBkgnd());
    }

    void writeShdwPattern() {
        m_writer.saveValue(DGConst.FillConst.SHDW_PATTERN, m_fill.getShdwPattern());
    }

    void writeFillForegndTrans() {
        m_writer.saveValue(DGConst.FillConst.FILL_FOREGND_TRANS, m_fill.getFillForegndTrans());
    }

    void writeFillBkgndTrans() {
        m_writer.saveValue(DGConst.FillConst.FILL_BKGND_TRANS, m_fill.getFillBkgndTrans());
    }

    void writeShdwForegndTrans() {
        m_writer.saveValue(DGConst.FillConst.SHDW_FOREGND_TRANS, m_fill.getShdwForegndTrans());
    }

    void writeShdwBkgndTrans() {
        m_writer.saveValue(DGConst.FillConst.SHDW_BKGND_TRANS, m_fill.getShdwBkgndTrans());
    }

    void writeShapeShdwType() {
        m_writer.saveValue(DGConst.FillConst.SHAPE_SHDW_TYPE,
                m_fill.getShapeShdwType().getUfe(),
                (int) m_fill.getShapeShdwType().getValue());
    }

    void writeShapeShdwOffsetX() {
        m_writer.saveValue(DGConst.FillConst.SHAPE_SHDW_OFFSET_X, m_fill.getShapeShdwOffsetX());
    }

    void writeShapeShdwOffsetY() {
        m_writer.saveValue(DGConst.FillConst.SHAPE_SHDW_OFFSET_Y, m_fill.getShapeShdwOffsetY());
    }

    void writeShapeShdwObliqueAngle() {
        m_writer.saveValue(DGConst.FillConst.SHAPE_SHDW_OBLIQUE_ANGLE, m_fill.getShapeShdwObliqueAngle());
    }

    void writeShapeShdwScaleFactor() {
        m_writer.saveValue(DGConst.FillConst.SHAPE_SHDW_SCALE_FACTOR, m_fill.getShapeShdwScaleFactor());
    }

    void writeShapeShdwShow() {
        m_writer.saveValue(DGConst.FillConst.SHAPE_SHDW_SHOW,
                m_fill.getShapeShdwShow().getUfe(),
                (int) m_fill.getShapeShdwShow().getValue());
    }

    void writeShapeShdwBlur() {
        m_writer.saveValue(DGConst.FillConst.SHAPE_SHDW_BLUR, m_fill.getShapeShdwBlur());
    }
}
