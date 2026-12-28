package org.aspose.diagram;

/**
 * Mapper for Window class (Vsdx).
 */
class WindowMapperVsdx extends VsdxMapper {

    // Private fields
    private Window m_Window;
    private Diagram m_Diagram;

    // Public constructor
    WindowMapperVsdx(Diagram diagram, Window window, VsdxXmlHelper xmlHelper) {
        super(window.getNode(), xmlHelper);
        this.m_Diagram = diagram;
        this.m_Window = window;
    }

    // Protected overridden methods
    @Override
    protected void readChildElements() {
        NullableString element = new NullableString();
        element.setValue("");
        while (this.m_vsdxXmlHelperR.readElement(element, getNode().getNodeName())) {
            switch (element.getValue()) {
                case WindowConst.STENCIL_GROUP:
                    loadStencilGroup();
                    break;
                case WindowConst.STENCIL_GROUP_POS:
                    loadStencilGroupPos();
                    break;
                case WindowConst.SHOW_RULERS:
                    loadShowRulers();
                    break;
                case WindowConst.SHOW_GRID:
                    loadShowGrid();
                    break;
                case WindowConst.SHOW_PAGE_BREAKS:
                    loadShowPageBreaks();
                    break;
                case WindowConst.SHOW_GUIDES:
                    loadShowGuides();
                    break;
                case WindowConst.SHOW_CONNECTION_POINTS:
                    loadShowConnectionPoints();
                    break;
                case WindowConst.GLUE_SETTINGS:
                    loadGlueSettings();
                    break;
                case WindowConst.SNAP_SETTINGS:
                    loadSnapSettings();
                    break;
                case WindowConst.SNAP_EXTENSIONS:
                    loadSnapExtensions();
                    break;
                case WindowConst.SNAP_ANGLE:
                    loadSnapAngle();
                    break;
                case WindowConst.DYNAMIC_GRID_ENABLED:
                    loadDynamicGridEnabled();
                    break;
                case WindowConst.TAB_SPLITTER_POS:
                    loadTabSplitterPos();
                    break;
                default:
                    // No action for unhandled elements
                    break;
            }
        }
    }

    @Override
    protected void readAttributes() {
        m_Window.setID(getXmlHelperR().readAttributeInt(WindowConst.ID, m_Window.getID()));
        String windowType = getXmlHelperR().readAttribute(WindowConst.WINDOW_TYPE,
                MiscUtils.windowTypeValueToString(m_Window.getWindowType()));
        m_Window.setWindowType(MiscUtils.windowTypeValueFromString(windowType));

        m_Window.setWindowState(getXmlHelperR().readAttributeInt(WindowConst.WINDOW_STATE,
                m_Window.getWindowState()));
        m_Window.setDocument(getXmlHelperR().readAttribute(WindowConst.DOCUMENT, m_Window.getDocument()));
        m_Window.setWindowLeft(getXmlHelperR().readAttributeInt(WindowConst.WINDOW_LEFT,
                m_Window.getWindowLeft()));
        m_Window.setWindowTop(getXmlHelperR().readAttributeInt(WindowConst.WINDOW_TOP,
                m_Window.getWindowTop()));
        m_Window.setWindowWidth(getXmlHelperR().readAttributeLong(WindowConst.WINDOW_WIDTH,
                m_Window.getWindowWidth()));
        m_Window.setWindowHeight(getXmlHelperR().readAttributeLong(WindowConst.WINDOW_HEIGHT,
                m_Window.getWindowHeight()));
        m_Window.setMaster(m_Diagram.getMasters()
                .getMaster(getXmlHelperR().readAttributeInt(WindowConst.MASTER, ShareConst.INT_DEFAULT_)));

        String containerType = getXmlHelperR().readAttribute(WindowConst.CONTAINER_TYPE,
                MiscUtils.containerTypeValueToString(m_Window.getContainerType()));
        m_Window.setContainerType(MiscUtils.containerTypeValueFromString(containerType));

        m_Window.setContainer(getXmlHelperR().readAttributeInt(WindowConst.CONTAINER,
                m_Window.getContainer()));
        m_Window.setSheet(getXmlHelperR().readAttributeInt(WindowConst.SHEET,
                m_Window.getSheet()));
        m_Window.setReadOnly(getXmlHelperR().readAttributeBool(WindowConst.READ_ONLY,
                m_Window.getReadOnly()));
        m_Window.setParentWindow(getXmlHelperR().readAttributeInt(WindowConst.PARENT_WINDOW,
                m_Window.getParentWindow()));
        m_Window.setPage(m_Diagram.getPages()
                .getPage(getXmlHelperR().readAttributeInt(WindowConst.PAGE, ShareConst.INT_DEFAULT_)));
        m_Window.setViewScale(getXmlHelperR().readAttributeDouble(WindowConst.VIEW_SCALE,
                m_Window.getViewScale()));
        m_Window.setViewCenterX(getXmlHelperR().readAttributeDouble(WindowConst.VIEW_CENTER_X,
                m_Window.getViewCenterX()));
        m_Window.setViewCenterY(getXmlHelperR().readAttributeDouble(WindowConst.VIEW_CENTER_Y,
                m_Window.getViewCenterY()));
    }



    void loadStencilGroup() {
        m_Window.setStencilGroup(getXmlHelperR().readTextValue());
    }

    void loadStencilGroupPos() {
        m_Window.setStencilGroupPos(getXmlHelperR().readIntValue());
    }

    void loadShowRulers() {
        m_Window.setShowRulers(getXmlHelperR().readBoolValue());
    }

    void loadShowGrid() {
        m_Window.setShowGrid(getXmlHelperR().readBoolValue());
    }

    void loadShowPageBreaks() {
        m_Window.setShowPageBreaks(getXmlHelperR().readBoolValue());
    }

    void loadShowGuides() {
        m_Window.setShowGuides(getXmlHelperR().readBoolValue());
    }

    void loadShowConnectionPoints() {
        m_Window.setShowConnectionPoints(getXmlHelperR().readBoolValue());
    }

    void loadGlueSettings() {
        m_Window.setGlueSettings(getXmlHelperR().readIntValue());
    }

    void loadSnapSettings() {
        m_Window.setSnapSettings(getXmlHelperR().readIntValue());
    }

    void loadSnapExtensions() {
        m_Window.setSnapExtensions(getXmlHelperR().readIntValue());
    }

    void loadSnapAngles() {
        // No implementation in original source
    }

    void loadSnapAngle() {
        double value = getXmlHelperR().readDoubleValue();
        m_Window.getSnapAngles().add(value);
    }

    void loadDynamicGridEnabled() {
        m_Window.setDynamicGridEnabled(getXmlHelperR().readBoolValue());
    }

    void loadTabSplitterPos() {
        m_Window.setTabSplitterPos(getXmlHelperR().readDoubleValue());
    }
}
