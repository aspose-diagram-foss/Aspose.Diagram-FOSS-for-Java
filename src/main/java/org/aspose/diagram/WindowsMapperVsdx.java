package org.aspose.diagram;

/**
 * Mapper for Windows Collection class (Vsdx).
 */
class WindowsMapperVsdx extends VsdxMapper {
    // Private fields
    private Diagram m_Diagram;

    WindowsMapperVsdx(Diagram diagram, VsdxXmlHelper xmlHelper) {
        super(diagram.getWindows().getNode(), xmlHelper);
        this.m_Diagram = diagram;
    }

    @Override
    protected void readChildElements() throws Exception {
        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readElement(element, getNode().getNodeName())) {
            if (element.getValue().equals(WindowConst.WINDOW)) {
                loadWindow();
            } else if (element.getValue().equals(DiagramConst.WINDOWS)) {
                m_Diagram.getWindows().setClientWidth(getXmlHelperR().readAttributeInt(DiagramConst.CLIENT_WIDTH, m_Diagram.getWindows().getClientWidth()));
                m_Diagram.getWindows().setClientHeight(getXmlHelperR().readAttributeInt(DiagramConst.CLIENT_HEIGHT, m_Diagram.getWindows().getClientHeight()));
            }
        }
    }

    // Load
    void loadWindow() throws Exception {
        m_Diagram.checkInterrupted();
        Window window = new Window(m_Diagram.getWindows().getNode());
        new WindowMapperVsdx(m_Diagram, window, getXmlHelperR()).load();
        m_Diagram.getWindows().add(window);
    }
}
