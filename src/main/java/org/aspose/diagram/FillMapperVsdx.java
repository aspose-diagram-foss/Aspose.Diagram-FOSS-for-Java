package org.aspose.diagram;

/**
 * Mapper for FillMapperXML class (Vsdx).
 */
class FillMapperVsdx extends VsdxMapper {

    // Private fields
    private Fill m_Fill;

    /**
     * Constructs a FillMapperVsdx.
     *
     * @param fill      the Fill instance
     * @param xmlHelper the VsdxXmlHelper instance
     */
    FillMapperVsdx(Fill fill, VsdxXmlHelper xmlHelper) {
        super(fill.getNode(), xmlHelper);
        this.m_Fill = fill;
    }

    /**
     * Loads child elements based on the provided value.
     *
     * @param value the element name
     */
    void loadChildElements(String value) {
        switch (value) {
            case DGConst.FillConst.FILL_FOREGND:
                loadFillForegnd();
                break;
            case DGConst.FillConst.FILL_BKGND:
                loadFillBkgnd();
                break;
            case DGConst.FillConst.FILL_PATTERN:
                loadFillPattern();
                break;
            case DGConst.FillConst.SHDW_FOREGND:
                loadShdwForegnd();
                break;
            case DGConst.FillConst.SHDW_BKGND:
                loadShdwBkgnd();
                break;
            case DGConst.FillConst.SHDW_PATTERN:
                loadShdwPattern();
                break;
            case DGConst.FillConst.FILL_FOREGND_TRANS:
                loadFillForegndTrans();
                break;
            case DGConst.FillConst.FILL_BKGND_TRANS:
                loadFillBkgndTrans();
                break;
            case DGConst.FillConst.SHDW_FOREGND_TRANS:
                loadShdwForegndTrans();
                break;
            case DGConst.FillConst.SHDW_BKGND_TRANS:
                loadShdwBkgndTrans();
                break;
            case DGConst.FillConst.SHAPE_SHDW_TYPE:
                loadShapeShdwType();
                break;
            case DGConst.FillConst.SHAPE_SHDW_SHOW:
                loadShapeShdwShow();
                break;
            case DGConst.FillConst.SHAPE_SHDW_OFFSET_X:
                loadShapeShdwOffsetX();
                break;
            case DGConst.FillConst.SHAPE_SHDW_OFFSET_Y:
                loadShapeShdwOffsetY();
                break;
            case DGConst.FillConst.SHAPE_SHDW_OBLIQUE_ANGLE:
                loadShapeShdwObliqueAngle();
                break;
            case DGConst.FillConst.SHAPE_SHDW_SCALE_FACTOR:
                loadShapeShdwScaleFactor();
                break;
            case DGConst.FillConst.SHAPE_SHDW_BLUR:
                loadShapeShdwBlur();
                break;
            default:
                // No action for unrecognized values
                break;
        }
    }

    // -------------------------------------------------------------------------
    // Load methods
    // -------------------------------------------------------------------------

    void loadFillForegnd() {
        loadValue(m_Fill.getFillForegnd());
    }

    void loadFillBkgnd() {
        loadValue(m_Fill.getFillBkgnd());
    }

    void loadFillPattern() {
        loadValue(m_Fill.getFillPattern());
    }

    void loadShdwForegnd() {
        loadValue(m_Fill.getShdwForegnd());
    }

    void loadShdwBkgnd() {
        loadValue(m_Fill.getShdwBkgnd());
    }

    void loadShdwPattern() {
        loadValue(m_Fill.getShdwPattern());
    }

    void loadFillForegndTrans() {
        loadValue(m_Fill.getFillForegndTrans());
    }

    void loadFillBkgndTrans() {
        loadValue(m_Fill.getFillBkgndTrans());
    }

    void loadShdwForegndTrans() {
        loadValue(m_Fill.getShdwForegndTrans());
    }

    void loadShdwBkgndTrans() {
        loadValue(m_Fill.getShdwBkgndTrans());
    }

    void loadShapeShdwType() {
        // Load the Ufe part
        loadValue(m_Fill.getShapeShdwType().getUfe());
        // Load the Value part
        int value = getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT);
        m_Fill.getShapeShdwType().setValue(value);
    }

    void loadShapeShdwShow() {
        // Load the Ufe part
        loadValue(m_Fill.getShapeShdwShow().getUfe());
        // Load the Value part
        int value = getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT);
        m_Fill.getShapeShdwShow().setValue(value);
    }

    void loadShapeShdwOffsetX() {
        loadValue(m_Fill.getShapeShdwOffsetX());
    }

    void loadShapeShdwOffsetY() {
        loadValue(m_Fill.getShapeShdwOffsetY());
    }

    void loadShapeShdwObliqueAngle() {
        loadValue(m_Fill.getShapeShdwObliqueAngle());
    }

    void loadShapeShdwScaleFactor() {
        loadValue(m_Fill.getShapeShdwScaleFactor());
    }

    void loadShapeShdwBlur() {
        loadValue(m_Fill.getShapeShdwBlur());
    }

    
}
