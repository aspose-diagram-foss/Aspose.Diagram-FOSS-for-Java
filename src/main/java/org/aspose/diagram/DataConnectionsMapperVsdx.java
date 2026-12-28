package org.aspose.diagram;

import java.io.IOException;

/**
 * Mapper for Windows Collection class (Vsdx).
 */
class DataConnectionsMapperVsdx extends VsdxMapper {
    // Private fields
    private Diagram m_Diagram;

    // Public Constructors
    DataConnectionsMapperVsdx(Diagram diagram, VsdxXmlHelper xmlHelper) {
        super(diagram.getNode(), xmlHelper);
        this.m_Diagram = diagram;
    }

    // Protected methods
    @Override
    protected void readChildElements() throws Exception {
        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readElement(element, getNode().getNodeName())) {
            if ("DataConnections".equals(element.getValue())) {
                loadDataConnections();
            }
        }
    }

    // Load
    void loadDataConnections() throws Exception {
        new DataConnectionsContentMapperVsdx(
                m_Diagram,
                m_Diagram.getDataConnections(),
                getXmlHelperR()
        ).load();
    }
}
