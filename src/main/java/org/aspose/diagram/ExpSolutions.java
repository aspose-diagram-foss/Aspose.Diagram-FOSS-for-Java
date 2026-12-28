package org.aspose.diagram;

class ExpSolutions {
    private Diagram m_diagram;
    private XmlTextWriter m_writer;
    private VSDXWriterHelper m_helper;

    ExpSolutions(Diagram diagram, XmlTextWriter writer) {
        this.m_diagram = diagram;
        this.m_writer = writer;
        this.m_helper = new VSDXWriterHelper(writer);
    }

    void write() {
        m_writer.writeStartDocument(false);
        m_writer.writeStartElement(DGConst.SOLUTIONS);
        VSDXWriterHelper.writeNameSpaceAttribute(m_writer);
        writeSolutions();
        m_writer.writeEndElement();
    }

    private void writeSolutions() {
        for (int i = 0; i < m_diagram.getSolutionXMLs().size(); i++) {
            SolutionXML solution = m_diagram.getSolutionXMLs().get(i);
            writeSolution(solution, i);
        }
    }

    private void writeSolution(SolutionXML solution, int num) {
        m_writer.writeStartElement(DGConst.SOLUTION);
        saveAttributes(solution);
        writeRel(solution, num);
        m_writer.writeEndElement();
    }

    private void saveAttributes(SolutionXML solution) {
        m_writer.writeAttributeString(DGConst.NAME, solution.getName());
    }

    private void writeRel(SolutionXML solution, int num) {
        m_writer.writeStartElement(VsdxConst.REL);
        if (solution.getRelId() == null) {
            solution.setRelId("rId" + (num + 1));
        }
        m_writer.writeAttributeString(VsdxConst.REL_ID, solution.getRelId());
        m_writer.writeEndElement();
    }
}
