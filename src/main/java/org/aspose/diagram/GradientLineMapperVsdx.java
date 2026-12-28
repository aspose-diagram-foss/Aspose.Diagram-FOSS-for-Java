package org.aspose.diagram;

/**
 * Mapper for GradientLineMapperVsdx class (Vsdx).
 */
class GradientLineMapperVsdx extends VsdxMapper {

    // Private fields
    private Line m_Line;
    private GradientFill m_GradFill;

    /**
     * Constructs a new GradientLineMapperVsdx.
     *
     * @param line      the Line instance to map
     * @param xmlHelper the VsdxXmlHelper instance
     */
    GradientLineMapperVsdx(Line line, VsdxXmlHelper xmlHelper) {
        super(line.getNode(), xmlHelper);
        this.m_Line = line;
        this.m_GradFill = line.getGradientLine();
    }

    /**
     * Loads child elements based on the provided value.
     *
     * @param value the element name
     * @throws Exception 
     */
    void loadChildElements(String value) throws Exception {
        switch (value) {
            case DGConst.LineConst.LINE_GRADIENT_DIR:
                loadGradientDir();
                break;
            case DGConst.LineConst.LINE_GRADIENT_ANGLE:
                loadGradientAngle();
                break;
            case DGConst.LineConst.LINE_GRADIENT_ENABLED:
                loadGradientEnabled();
                break;
            case DGConst.LineConst.LINE_GRADIENT:
                loadFillGradientStops();
                break;
            default:
                // No action for unrecognized values
                break;
        }
    }

    // --------------------------------------------------------------------
    // Load methods
    // --------------------------------------------------------------------

    /**
     * Loads the gradient direction value.
     */
    void loadGradientDir() {
        loadValue(m_GradFill.getGradientDir());
    }

    /**
     * Loads the gradient angle value.
     */
    void loadGradientAngle() {
        loadValue(m_GradFill.getGradientAngle());
    }

    /**
     * Loads the gradient enabled flag.
     */
    void loadGradientEnabled() {
        loadValue(m_GradFill.getGradientEnabled());
    }

    /**
     * Loads the fill gradient stops.
     * @throws Exception 
     */
    void loadFillGradientStops() throws Exception {
        // Set the line's fill type to Gradient
        m_Line.setFillType(FillType.GRADIENT);
        // Delegate loading of gradient stops to GradientStopsMapperVsdx
        new GradientStopsMapperVsdx(
                m_GradFill.getNode(),
                m_GradFill.getGradientStops(),
                getXmlHelperR()
        ).load();
    }

}
