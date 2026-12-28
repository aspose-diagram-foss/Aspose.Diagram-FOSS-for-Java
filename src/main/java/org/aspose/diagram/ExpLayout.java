package org.aspose.diagram;

class ExpLayout {

    private Layout m_layout;
    private XmlTextWriter m_writer;

    ExpLayout(Layout layout, XmlTextWriter writer) {
        this.m_layout = layout;
        this.m_writer = writer;
    }

    void write() {
        writeShapePermeableX();
        writeShapePermeableY();
        writeShapePermeablePlace();
        writeShapeFixedCode();
        writeShapePlowCode();
        writeShapeRouteStyle();
        writeConFixedCode();
        writeConLineJumpCode();
        writeConLineJumpStyle();
        writeConLineJumpDirX();
        writeConLineJumpDirY();
        writeShapePlaceFlip();
        writeConLineRouteExt();
        writeShapeSplit();
        writeShapeSplittable();
        writeRelationships();
    }

    void writeShapePermeableX() {
        m_writer.saveValue(DGConst.LayoutConst.SHAPE_PERMEABLE_X, m_layout.getShapePermeableX());
    }

    void writeShapePermeableY() {
        m_writer.saveValue(DGConst.LayoutConst.SHAPE_PERMEABLE_Y, m_layout.getShapePermeableY());
    }

    void writeShapePermeablePlace() {
        m_writer.saveValue(DGConst.LayoutConst.SHAPE_PERMEABLE_PLACE, m_layout.getShapePermeablePlace());
    }

    void writeShapeFixedCode() {
        m_writer.saveValue(DGConst.LayoutConst.SHAPE_FIXED_CODE,
                m_layout.getShapeFixedCode().getUfe(),
                (int) m_layout.getShapeFixedCode().getValue());
    }

    void writeShapePlowCode() {
        m_writer.saveValue(DGConst.LayoutConst.SHAPE_PLOW_CODE,
                m_layout.getShapePlowCode().getUfe(),
                (int) m_layout.getShapePlowCode().getValue());
    }

    void writeShapeRouteStyle() {
        m_writer.saveValue(DGConst.LayoutConst.SHAPE_ROUTE_STYLE,
                m_layout.getShapeRouteStyle().getUfe(),
                (int) m_layout.getShapeRouteStyle().getValue());
    }

    void writeConFixedCode() {
        m_writer.saveValue(DGConst.LayoutConst.CON_FIXED_CODE,
                m_layout.getConFixedCode().getUfe(),
                (int) m_layout.getConFixedCode().getValue());
    }

    void writeConLineJumpCode() {
        m_writer.saveValue(DGConst.LayoutConst.CON_LINE_JUMP_CODE,
                m_layout.getConLineJumpCode().getUfe(),
                (int) m_layout.getConLineJumpCode().getValue());
    }

    void writeConLineJumpStyle() {
        m_writer.saveValue(DGConst.LayoutConst.CON_LINE_JUMP_STYLE,
                m_layout.getConLineJumpStyle().getUfe(),
                (int) m_layout.getConLineJumpStyle().getValue());
    }

    void writeConLineJumpDirX() {
        m_writer.saveValue(DGConst.LayoutConst.CON_LINE_JUMP_DIR_X,
                m_layout.getConLineJumpDirX().getUfe(),
                (int) m_layout.getConLineJumpDirX().getValue());
    }

    void writeConLineJumpDirY() {
        m_writer.saveValue(DGConst.LayoutConst.CON_LINE_JUMP_DIR_Y,
                m_layout.getConLineJumpDirY().getUfe(),
                (int) m_layout.getConLineJumpDirY().getValue());
    }

    void writeShapePlaceFlip() {
        m_writer.saveValue(DGConst.LayoutConst.SHAPE_PLACE_FLIP,
                m_layout.getShapePlaceFlip().getUfe(),
                (int) m_layout.getShapePlaceFlip().getValue());
    }

    void writeConLineRouteExt() {
        m_writer.saveValue(DGConst.LayoutConst.CON_LINE_ROUTE_EXT,
                m_layout.getConLineRouteExt().getUfe(),
                (int) m_layout.getConLineRouteExt().getValue());
    }

    void writeShapeSplit() {
        m_writer.saveValue(DGConst.LayoutConst.SHAPE_SPLIT, m_layout.getShapeSplit());
    }

    void writeShapeSplittable() {
        m_writer.saveValue(DGConst.LayoutConst.SHAPE_SPLITTABLE, m_layout.getShapeSplittable());
    }

    void writeRelationships() {
        m_writer.saveValue(DGConst.LayoutConst.RELATIONSHIPS, m_layout.getRelationships());
    }
}
