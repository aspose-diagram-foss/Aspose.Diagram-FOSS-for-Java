package org.aspose.diagram;

/**
 * Mapper for Pages Collection class (Vsdx).
 */
class PageContentMapperVsdx extends VsdxMapper {
    // Private fields
    private Diagram m_diagram;
    private Page m_page;

    // Public constructor
    PageContentMapperVsdx(Diagram diagram, Page page, VsdxXmlHelper xmlHelper) {
        super(page.getNode(), xmlHelper);
        this.m_diagram = diagram;
        this.m_page = page;
    }

    // Protected overridden method
    @Override
    protected void readChildElements() {
        try {
            NullableString element = new NullableString();
            element.setValue("");
            while (m_vsdxXmlHelperR.readElement(element, getNode().getNodeName())) {
                if (element.getValue().equals(ShapeConst.SHAPES)) {
                    loadShapes();
                } else if (element.getValue().equals(ConnectConst.CONNECT)) {
                    loadConnect();
                }
            }
        } catch (Exception e) {
            // ignored
        }
    }

    // Load methods
    void loadShapes() throws Exception {
        new ShapesMapperVsdx(null, m_diagram, m_page.getShapes(), getXmlHelperR()).load();
    }

    void loadConnects() {
        // No implementation in original source
    }

    void loadConnect() throws Exception {
        Connect connect = new Connect(m_page.getConnects().getNode());
        new ConnectMapperVsdx(connect, getXmlHelperR()).load();
        m_page.getConnects().add(connect);
    }
}
