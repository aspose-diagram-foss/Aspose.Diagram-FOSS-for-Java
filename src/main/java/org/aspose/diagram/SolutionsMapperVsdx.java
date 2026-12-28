package org.aspose.diagram;

/**
 * Mapper for Pages Collection class (Vsdx).
 */
class SolutionsMapperVsdx extends VsdxMapper {
    // Private fields
    private Diagram m_diagram;

    /**
     * Mapper for Pages Collection class (Vsdx).
     *
     * @param diagram   the diagram instance
     * @param xmlHelper the XML helper
     */
    SolutionsMapperVsdx(Diagram diagram, VsdxXmlHelper xmlHelper) {
        super(diagram.getSolutionXMLs().getNode(), xmlHelper);
        this.m_diagram = diagram;
    }

    /**
     * Reads child elements from the VSDX XML.
     * @throws Exception 
     */
    @Override
    protected void readChildElements() throws Exception {
        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readElement(element, getNode().getNodeName())) {
            if (DGConst.SOLUTION.equals(element.getValue())) {
                newSolution();
            }
        }
    }

    /**
     * Creates a new solution and adds it to the diagram.
     * @throws Exception 
     */
    void newSolution() throws Exception {
        SolutionXML newSolution = new SolutionXML(getNode());
        new SolutionXMLMapperVsdx(m_diagram, newSolution, getXmlHelperR()).load();
        m_diagram.getSolutionXMLs().add(newSolution);
    }
}
