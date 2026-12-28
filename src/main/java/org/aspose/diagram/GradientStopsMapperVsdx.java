package org.aspose.diagram;

/**
 * Mapper for Para class (Vsdx).
 */
class GradientStopsMapperVsdx extends VsdxMapperSection {

    // Private fields
    private GradientStopCollection m_Stops;
    private GradientStop m_stop;

    /**
     * Constructor.
     *
     * @param parentNode the parent node
     * @param stops      the gradient stop collection
     * @param xmlHelper  the XML helper
     */
    GradientStopsMapperVsdx(Node parentNode,
                                   GradientStopCollection stops,
                                   VsdxXmlHelper xmlHelper) {
        super(parentNode, xmlHelper);
        this.m_Stops = stops;
    }

    /**
     * Reads child elements from the VSDX XML.
     * Overrides VsdxMapperSection.readChildElements().
     */
    @Override
    protected void readChildElements() {
        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readSectionElement(element, VsdxConst.SECTION)) {
            switch (element.getValue()) {
                case VsdxConst.ROW:
                    newGradientStop();
                    break;
                case DGConst.GradientStopConst.GRADIENT_STOP_COLOR:
                    loadGradientStopColor();
                    break;
                case DGConst.GradientStopConst.GRADIENT_STOP_COLOR_TRANS:
                    loadGradientStopColorTrans();
                    break;
                case DGConst.GradientStopConst.GRADIENT_STOP_POSITION:
                    loadGradientStopPosition();
                    break;
                default:
                    // No action for other elements
                    break;
            }
        }
    }

    /**
     * Creates a new gradient stop or reuses an existing one.
     */
    void newGradientStop() {
        int ix = getXmlHelperR().readAttributeInt(DGConst.IX, ShareConst.INT_DEFAULT);

        if (m_Stops.isExist(ix)) {
            m_stop = m_Stops.get(ix);
        } else {
            m_stop = new GradientStop(getNode());
            m_stop.setIX(ix);
            m_Stops.add(m_stop);
        }
    }

    /**
     * Loads the color of the current gradient stop.
     */
    void loadGradientStopColor() {
        loadValue(m_stop.getColor());
    }

    /**
     * Loads the transparency of the current gradient stop.
     */
    void loadGradientStopColorTrans() {
        loadValue(m_stop.getTransparency());
    }

    /**
     * Loads the position of the current gradient stop.
     */
    void loadGradientStopPosition() {
        loadValue(m_stop.getPosition());
    }
}
