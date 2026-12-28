package org.aspose.diagram;

/**
 * Mapper for Layout class (Vsdx).
 */
class LayoutMapperVsdx extends VsdxMapper {

    // Private fields
    private Layout m_Layout;

    // Public Constructors
    LayoutMapperVsdx(Layout layout, VsdxXmlHelper xmlHelper) {
        super(layout.getNode(), xmlHelper);
        this.m_Layout = layout;
    }

    // Protected methods
    void loadChildElements(String value) {
        switch (value) {
            case DGConst.LayoutConst.SHAPE_PERMEABLE_X:
                loadShapePermeableX();
                break;
            case DGConst.LayoutConst.SHAPE_PERMEABLE_Y:
                loadShapePermeableY();
                break;
            case DGConst.LayoutConst.SHAPE_PERMEABLE_PLACE:
                loadShapePermeablePlace();
                break;
            case DGConst.LayoutConst.SHAPE_FIXED_CODE:
                loadShapeFixedCode();
                break;
            case DGConst.LayoutConst.SHAPE_PLOW_CODE:
                loadShapePlowCode();
                break;
            case DGConst.LayoutConst.SHAPE_ROUTE_STYLE:
                loadShapeRouteStyle();
                break;
            case DGConst.LayoutConst.CON_FIXED_CODE:
                loadConFixedCode();
                break;
            case DGConst.LayoutConst.CON_LINE_JUMP_CODE:
                loadConLineJumpCode();
                break;
            case DGConst.LayoutConst.CON_LINE_JUMP_STYLE:
                loadConLineJumpStyle();
                break;
            case DGConst.LayoutConst.CON_LINE_JUMP_DIR_X:
                loadConLineJumpDirX();
                break;
            case DGConst.LayoutConst.CON_LINE_JUMP_DIR_Y:
                loadConLineJumpDirY();
                break;
            case DGConst.LayoutConst.SHAPE_PLACE_FLIP:
                loadShapePlaceFlip();
                break;
            case DGConst.LayoutConst.CON_LINE_ROUTE_EXT:
                loadConLineRouteExt();
                break;
            case DGConst.LayoutConst.SHAPE_SPLIT:
                loadShapeSplit();
                break;
            case DGConst.LayoutConst.SHAPE_SPLITTABLE:
                loadShapeSplittable();
                break;
            case DGConst.LayoutConst.SHAPE_PLACE_STYLE:
                loadShapePlaceStyle();
                break;
            case DGConst.LayoutConst.RELATIONSHIPS:
                loadRelationships();
                break;
            case DGConst.LayoutConst.DISPLAY_LEVEL:
                loadDisplayLevel();
                break;
        }
    }

    void loadShapePermeableX() {
        loadValue(m_Layout.getShapePermeableX());
    }

    void loadShapePermeableY() {
        loadValue(m_Layout.getShapePermeableY());
    }

    void loadShapePermeablePlace() {
        loadValue(m_Layout.getShapePermeablePlace());
    }

    void loadShapeFixedCode() {
        loadValue(m_Layout.getShapeFixedCode().getUfe());
        m_Layout.getShapeFixedCode().setValue(getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }

    void loadShapePlowCode() {
        loadValue(m_Layout.getShapePlowCode().getUfe());
        m_Layout.getShapePlowCode().setValue(getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }

    void loadShapeRouteStyle() {
        loadValue(m_Layout.getShapeRouteStyle().getUfe());
        m_Layout.getShapeRouteStyle().setValue(getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }

    void loadConFixedCode() {
        loadValue(m_Layout.getConFixedCode().getUfe());
        m_Layout.getConFixedCode().setValue(getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }

    void loadConLineJumpCode() {
        loadValue(m_Layout.getConLineJumpCode().getUfe());
        m_Layout.getConLineJumpCode().setValue(getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }

    void loadConLineJumpStyle() {
        loadValue(m_Layout.getConLineJumpStyle().getUfe());
        m_Layout.getConLineJumpStyle().setValue(getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }

    void loadConLineJumpDirX() {
        loadValue(m_Layout.getConLineJumpDirX().getUfe());
        m_Layout.getConLineJumpDirX().setValue(getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }

    void loadConLineJumpDirY() {
        loadValue(m_Layout.getConLineJumpDirY().getUfe());
        m_Layout.getConLineJumpDirY().setValue(getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }

    void loadShapePlaceFlip() {
        loadValue(m_Layout.getShapePlaceFlip().getUfe());
        m_Layout.getShapePlaceFlip().setValue(getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }

    void loadConLineRouteExt() {
        loadValue(m_Layout.getConLineRouteExt().getUfe());
        m_Layout.getConLineRouteExt().setValue(getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }

    void loadShapeSplit() {
        loadValue(m_Layout.getShapeSplit());
    }

    void loadShapeSplittable() {
        loadValue(m_Layout.getShapeSplittable());
    }

    void loadShapePlaceStyle() {
        loadValue(m_Layout.getShapePlaceStyle().getUfe());
        m_Layout.getShapePlaceStyle().setValue(getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }

    void loadRelationships() {
        loadValue(m_Layout.getRelationships());
    }

    void loadDisplayLevel() {
        loadValue(m_Layout.getDisplayLevel());
    }

}
