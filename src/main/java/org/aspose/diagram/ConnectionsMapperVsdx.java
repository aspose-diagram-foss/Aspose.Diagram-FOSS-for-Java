package org.aspose.diagram;

/**
 * Mapper for Connection class (Vsdx).
 */
class ConnectionsMapperVsdx extends VsdxMapperSection {

    // Private fields
    private ConnectionCollection m_Connections;
    private Connection m_Connection;

    /**
     * Constructor.
     *
     * @param parentNode   the parent node
     * @param connections  the collection of connections
     * @param xmlHelper    the XML helper
     */
    ConnectionsMapperVsdx(Node parentNode, ConnectionCollection connections, VsdxXmlHelper xmlHelper) {
        super(parentNode, xmlHelper);
        this.m_Connections = connections;
    }

    /**
     * Reads child elements of the Connections section.
     */
    @Override
    protected void readChildElements() {
        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readSectionElement(element, VsdxConst.SECTION)) {
            String value = element.getValue();
            if (VsdxConst.ROW.equals(value)) {
                newConnection();
            } else if (DGConst.ConnectionConst.X.equals(value)) {
                loadX();
            } else if (DGConst.ConnectionConst.Y.equals(value)) {
                loadY();
            } else if (DGConst.ConnectionConst.DIR_X.equals(value)) {
                loadDirX();
            } else if (DGConst.ConnectionConst.DIR_Y.equals(value)) {
                loadDirY();
            } else if (DGConst.ConnectionConst.TYPE.equals(value)) {
                loadType();
            } else if (DGConst.ConnectionConst.AUTO_GEN.equals(value)) {
                loadAutoGen();
            } else if (DGConst.ConnectionConst.PROMPT.equals(value)) {
                loadPrompt();
            }
        }
    }

    /**
     * Creates a new connection or reuses an existing one.
     */
    void newConnection() {
        int ix = getXmlHelperR().readAttributeInt(DGConst.IX, ShareConst.INT_DEFAULT);

        if (m_Connections.isExist(ix)) {
            m_Connection = m_Connections.get(ix);
        } else {
            m_Connection = new Connection(this.getNode());
            m_Connection.setIX(ix);
            m_Connections.add(m_Connection);
        }
        m_Connection.setName(getXmlHelperR().readAttribute(VsdxConst.N, m_Connection.getName()));
        m_Connection.setNameU(getXmlHelperR().readAttribute(VsdxConst.N, m_Connection.getNameU()));
    }

    void loadX() {
        loadValue(m_Connection.getX());
    }

    void loadY() {
        loadValue(m_Connection.getY());
    }

    void loadDirX() {
        loadValue(m_Connection.getDirX());
    }

    void loadDirY() {
        loadValue(m_Connection.getDirY());
    }

    void loadType() {
        loadValue(m_Connection.getType().getUfe());
        m_Connection.getType().setValue(
                getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }

    void loadAutoGen() {
        loadValue(m_Connection.getAutoGen());
    }

    void loadPrompt() {
        loadValue(m_Connection.getPrompt());
    }

    
}
