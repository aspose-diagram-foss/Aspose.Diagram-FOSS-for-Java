package org.aspose.diagram;

/**
 */
class ExpSolutionContent {
    private Diagram m_diagram;
    private SolutionXML m_solution;
    private XmlTextWriter m_writer;

    ExpSolutionContent(Diagram diagram, SolutionXML solution, XmlTextWriter writer) {
        this.m_diagram = diagram;
        this.m_solution = solution;
        this.m_writer = writer;
    }

    void write() {
        m_writer.writeStartElement(DGConst.SOLUTION_XML);
        m_writer.writeAttributeString(DGConst.NAME, m_solution.getName());
        m_writer.writeRaw(m_solution.getXmlValue());
        m_writer.writeEndElement();
    }
}
