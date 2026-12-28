package org.aspose.diagram;

/**
 * Mapper for Window class (Vsdx).
 */
class DataConnectionMapperVsdx extends VsdxMapper {

    // Private fields
    private Diagram m_Diagram;
    private DataConnection m_dc;

    /**
     * Constructor.
     *
     * @param diagram       the diagram instance
     * @param dataConnection the data connection instance
     * @param xmlHelper     the XML helper
     */
    DataConnectionMapperVsdx(Diagram diagram, DataConnection dataConnection, VsdxXmlHelper xmlHelper) {
        super(diagram.getNode(), xmlHelper);
        this.m_Diagram = diagram;
        this.m_dc = dataConnection;
    }

    /**
     * Reads attributes from the XML helper and populates the DataConnection object.
     */
    @Override
    protected void readAttributes() {
        // ID
        m_dc.setID((int) getXmlHelperR().readAttributeInt(DiagramConst.ID, 0));

        // FileName
        m_dc.setFileName(getXmlHelperR().readAttribute(DataConnectionConst.FILE_NAME, m_dc.getFileName()));

        // ConnectionString
        m_dc.setConnectionString(getXmlHelperR().readAttribute(DataConnectionConst.CONNECTION_STRING, m_dc.getConnectionString()));

        // Command
        m_dc.setCommand(getXmlHelperR().readAttribute(DataConnectionConst.COMMAND, m_dc.getCommand()));

        // Timeout (long)
        m_dc.setTimeout(getXmlHelperR().readAttributeLong(DataConnectionConst.TIMEOUT, m_dc.getTimeout()));

        // AlwaysUseConnectionFile
        int alwaysUse = getXmlHelperR().readAttributeBool(DataConnectionConst.ALWAYS_USE_CONNECTION_FILE,
                m_dc.getAlwaysUseConnectionFile());
        m_dc.setAlwaysUseConnectionFile(alwaysUse);
    }
}
