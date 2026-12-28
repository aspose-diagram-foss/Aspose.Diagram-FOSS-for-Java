package org.aspose.diagram;

import java.io.IOException;

/**
 * Mapper for Window class (Vsdx).
 */
class DataConnectionsContentMapperVsdx extends VsdxMapper {

    // Private fields
    private Diagram m_Diagram;
    private DataConnectionCollection m_dcs;

    /**
     * Constructor.
     *
     * @param diagram        the diagram
     * @param dataConnections the data connection collection
     * @param xmlHelper      the XML helper
     */
    DataConnectionsContentMapperVsdx(Diagram diagram,
                                            DataConnectionCollection dataConnections,
                                            VsdxXmlHelper xmlHelper) {
        super(diagram.getNode(), xmlHelper);
        this.m_Diagram = diagram;
        this.m_dcs = dataConnections;
    }

    /**
     * Reads child elements.
     * @throws Exception 
     */
    @Override
    protected void readChildElements() throws Exception {
        NullableString element = new NullableString();
        element.setValue("");
        while (this.m_vsdxXmlHelperR.readElement(element, this.getNode().getNodeName())) {
            if ("DataConnection".equals(element.getValue())) {
                loadDataConnection();
            }
        }
    }

    /**
     * Reads attributes.
     */
    @Override
    protected void readAttributes() {
        this.m_dcs.setNextID(
                this.getXmlHelperR().readAttributeLong(DiagramConst.NEXT_ID, this.m_dcs.getNextID()));
    }

    /**
     * Loads a single data connection.
     * @throws Exception 
     */
    void loadDataConnection() throws Exception {
        DataConnection dataConnection = new DataConnection(this.m_dcs.getNode());
        new DataConnectionMapperVsdx(this.m_Diagram, dataConnection, this.getXmlHelperR()).load();
        this.m_dcs.add(dataConnection);
    }
}
