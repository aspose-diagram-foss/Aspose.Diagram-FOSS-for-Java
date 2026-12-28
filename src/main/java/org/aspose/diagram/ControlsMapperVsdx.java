package org.aspose.diagram;

/**
 * Mapper for Control class (Vsdx).
 */
class ControlsMapperVsdx extends VsdxMapperSection {

    // Private fields
    private ControlCollection m_Controls;
    private Control m_Control;

    /**
     * Public constructor.
     *
     * @param parentNode the parent node
     * @param controls   the control collection
     * @param xmlHelper  the XML helper
     */
    ControlsMapperVsdx(Node parentNode, ControlCollection controls, VsdxXmlHelper xmlHelper) {
        super(parentNode, xmlHelper);
        this.m_Controls = controls;
    }

    /**
     * Reads child elements of the VSDX section.
     */
    @Override
    protected void readChildElements() {
        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readSectionElement(element, VsdxConst.SECTION)) {
            switch (element.getValue()) {
                case VsdxConst.ROW:
                    newControl();
                    break;
                case DGConst.ControlConst.X:
                    loadX();
                    break;
                case DGConst.ControlConst.Y:
                    loadY();
                    break;
                case DGConst.ControlConst.X_DYN:
                    loadXDyn();
                    break;
                case DGConst.ControlConst.Y_DYN:
                    loadYDyn();
                    break;
                case DGConst.ControlConst.X_CON:
                    loadXCon();
                    break;
                case DGConst.ControlConst.Y_CON:
                    loadYCon();
                    break;
                case DGConst.ControlConst.CAN_GLUE:
                    loadCanGlue();
                    break;
                case DGConst.ControlConst.PROMPT:
                    loadPrompt();
                    break;
                default:
                    // No action for other elements
                    break;
            }
        }
    }

    // ------------------------------------------------------------------------
    // Load methods
    // ------------------------------------------------------------------------

    /**
     * Creates a new Control instance and registers it.
     */
    void newControl() {
        m_Control = new Control(getNode());
        m_Control.setName(getXmlHelperR().readAttribute(VsdxConst.N, m_Control.getName()));
        m_Control.setNameU(getXmlHelperR().readAttribute(VsdxConst.N, m_Control.getNameU()));
        m_Control.setID(m_Controls.add(m_Control) + 1);
    }

    void loadX() {
        loadValue(m_Control.getX());
    }

    void loadY() {
        loadValue(m_Control.getY());
    }

    void loadXDyn() {
        loadValue(m_Control.getXDyn());
    }

    void loadYDyn() {
        loadValue(m_Control.getYDyn());
    }

    void loadXCon() {
        loadValue(m_Control.getXCon().getUfe());
        m_Control.getXCon().setValue(getXmlHelperR().readIntValue());
    }

    void loadYCon() {
        loadValue(m_Control.getYCon().getUfe());
        m_Control.getYCon().setValue(getXmlHelperR().readIntValue());
    }

    void loadCanGlue() {
        loadValue(m_Control.getCanGlue());
    }

    void loadPrompt() {
        loadValue(m_Control.getPrompt());
    }

    
}
