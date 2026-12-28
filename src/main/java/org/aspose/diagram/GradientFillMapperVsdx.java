package org.aspose.diagram;

/**
 * Mapper for GradientFillMapperVsdx class (Vsdx).
 */
class GradientFillMapperVsdx extends VsdxMapper {

    // Private fields
    private Fill m_fill;
    private GradientFill m_GradFill;

    /**
     * Constructor.
     *
     * @param fill      the Fill instance
     * @param xmlHelper the VsdxXmlHelper instance
     */
    GradientFillMapperVsdx(Fill fill, VsdxXmlHelper xmlHelper) {
        super(fill.getNode(), xmlHelper);
        this.m_fill = fill;
        this.m_GradFill = fill.getGradientFill();
    }

    /**
     * Loads child elements based on the provided value.
     *
     * @param value the element name
     * @throws Exception 
     */
    void loadChildElements(String value) throws Exception {
        switch (value) {
            case DGConst.FillConst.FILL_GRADIENT_DIR:
                loadGradientDir();
                break;
            case DGConst.FillConst.FILL_GRADIENT_ANGLE:
                loadGradientAngle();
                break;
            case DGConst.FillConst.FILL_GRADIENT_ENABLED:
                loadGradientEnabled();
                break;
            case DGConst.FillConst.FILL_GRADIENT:
                loadFillGradientStops();
                break;
            default:
                // No action for other values
                break;
        }
    }

    // -----------------------------------------------------------------
    // Load methods
    // -----------------------------------------------------------------

    void loadGradientDir() {
        loadValue(m_GradFill.getGradientDir());
    }

    void loadGradientAngle() {
        loadValue(m_GradFill.getGradientAngle());
    }

    void loadGradientEnabled() {
        loadValue(m_GradFill.getGradientEnabled());
    }

    void loadFillGradientStops() throws Exception {
        // Set the fill type to Gradient
        m_fill.setFillType(FillType.GRADIENT);
        // Load gradient stops
        new GradientStopsMapperVsdx(
                m_GradFill.getNode(),
                m_GradFill.getGradientStops(),
                getXmlHelperR()
        ).load();
    }
}
