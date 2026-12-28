package org.aspose.diagram;

/**
 * Mapper for Page object.
 */
class SolutionXMLMapperVsdx extends VsdxMapper {
    private SolutionXML m_solution;
    private Diagram m_diagram;

    /**
     * Mapper for Page object.
     */
    SolutionXMLMapperVsdx(Diagram diagram, SolutionXML solution, VsdxXmlHelper xmlHelper) {
        super(solution.getNode(), xmlHelper);
        this.m_diagram = diagram;
        this.m_solution = solution;
    }

    @Override
    protected void readChildElements() {
        NullableString element = new NullableString();
        element.setValue("");
        // some element exist
        while (m_vsdxXmlHelperR.readElement(element, getNode().getNodeName())) {
            if (element.getValue().equals(VsdxConst.REL)) {
                loadRelId();
            }
        }
    }

    @Override
    protected void readAttributes() {
        m_solution.setName(getXmlHelperR().readAttribute(DGConst.NAME, m_solution.getName()));
    }

    void loadRelId() {
        m_solution.setRelId(getXmlHelperR().readAttribute(VsdxConst.REL_ID, ""));
    }
}
