package org.aspose.diagram;

/**
 * Mapper for Pages Collection class (Vsdx).
 */
class PagesMapperVsdx extends VsdxMapper {
    // Private fields
    private Diagram m_diagram;

    // Public Constructors
    PagesMapperVsdx(Diagram diagram, VsdxXmlHelper xmlHelper) {
        super(diagram.getPages().getNode(), xmlHelper);
        this.m_diagram = diagram;
    }

    // Protected methods
    @Override
    protected void readChildElements() throws Exception {
        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readElement(element, getNode().getNodeName())) {
            if (element.getValue().equals(PageConst.PAGE)) {
                newPage();
            }
        }
    }

    // Load
    void newPage() throws Exception {
        Page newPage = new Page(getNode());
        new PageMapperVsdx(this.m_diagram, newPage, getXmlHelperR()).load();
        this.m_diagram.getPages().add(newPage);
    }
}
