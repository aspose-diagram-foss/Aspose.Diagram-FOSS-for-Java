package org.aspose.diagram;

/**
 * Mapper for Pages Collection class (Vsdx).
 */
class SolutionMapperVsdx extends VsdxMapper {
    private Diagram m_diagram;
    private SolutionXML m_solution;

    /**
     * Mapper for Pages Collection class (Vsdx).
     *
     * @param diagram     the diagram
     * @param solutionXml the solution XML
     * @param xmlHelper   the XML helper
     */
    SolutionMapperVsdx(Diagram diagram, SolutionXML solutionXml, VsdxXmlHelper xmlHelper) {
        super(solutionXml.getNode(), xmlHelper);
        this.m_diagram = diagram;
        this.m_solution = solutionXml;
    }

    @Override
    protected void readChildElements() {
        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readElement(element, getNode().getNodeName())) {
            if (element.getValue().equals(DGConst.SOLUTION_XML)) {
                loadName();
            }
        }
    }

    /**
     * Loads the solution name.
     */
    void loadName() {
        m_solution.setXmlValue(getXmlHelperR().readXmlValue(DGConst.SOLUTION_XML));
    }
}
