package org.aspose.diagram;

/**
 * Abstracts communication between one or more DataRecordset elements and a non-XML data source.
 */
public class DataConnection {

    // Private fields
    private long m_Id = ShareConst.UINT_DEFAUL;
    private String m_FileName = null;
    private String m_ConnectionString = ShareConst.EMPTY;
    private String m_Command = ShareConst.EMPTY;
    private long m_Timeout = ShareConst.LONG_DEFAULT;
    private int m_AlwaysUseConnectionFile = ShareConst.BOOL_DEFAULT;
    private Node m_Node;

    DataConnection(Node parent) {
        m_Node = new DataConnectionNode(this, parent);
    }

    /**
     * Constructor.
     */
    public DataConnection() {
        this(null);
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return DataConnectionConst.DATA_CONNECTION;
    }

    /**
     * Is default state of object
     */
    boolean isDefault() {
        return m_Id == ShareConst.UINT_DEFAUL &&
               m_FileName == null &&
               m_ConnectionString.equals(ShareConst.EMPTY) &&
               m_Command.equals(ShareConst.EMPTY) &&
               m_Timeout == ShareConst.LONG_DEFAULT &&
               m_AlwaysUseConnectionFile == ShareConst.BOOL_DEFAULT;
    }

    /**
     * The ID assigned by Visio for a given connection, unique within the document.
     *
     * @return the ID assigned by Visio for a given connection, unique within the document.
     */
    public long getID() {
        return m_Id;
    }

    /**
     * Sets the ID assigned by Visio for a given connection, unique within the document.
     *
     * @param value the new ID assigned by Visio for a given connection, unique within the document.
     */
    public void setID(int value) {
        m_Id = value;
    }

    /**
     * The name of the connection file. See Remarks for more information.
     *
     * @return the name of the connection file. See Remarks for more information.
     */
    public String getFileName() {
        return m_FileName;
    }

    /**
     * Sets the name of the connection file. See Remarks for more information.
     *
     * @param value the new name of the connection file. See Remarks for more information.
     */
    public void setFileName(String value) {
        m_FileName = value;
    }

    /**
     * The connection string that defines the parameters necessary to connect to a data source.
     *
     * @return the connection string that defines the parameters necessary to connect to a data source.
     */
    public String getConnectionString() {
        return m_ConnectionString;
    }

    /**
     * Sets the connection string that defines the parameters necessary to connect to a data source.
     *
     * @param value the new connection string that defines the parameters necessary to connect to a data source.
     */
    public void setConnectionString(String value) {
        m_ConnectionString = value;
    }

    /**
     * The command string used to query the data source.
     *
     * @return the command string used to query the data source.
     */
    public String getCommand() {
        return m_Command;
    }

    /**
     * Sets the command string used to query the data source.
     *
     * @param value the new command string used to query the data source.
     */
    public void setCommand(String value) {
        m_Command = value;
    }

    /**
     * wait time in minutes while trying to establish a connection before terminating the attempt.
     *
     * @return wait time in minutes while trying to establish a connection before terminating the attempt.
     */
    public long getTimeout() {
        return m_Timeout;
    }

    /**
     * Sets the timeout.
     *
     * @param value the new timeout.
     */
    public void setTimeout(long value) {
        m_Timeout = value;
    }

    /**
     * The default value is false. See Remarks for more information.
     *
     * @return the default value is false. See Remarks for more information.
     */
    public int getAlwaysUseConnectionFile() {
        return m_AlwaysUseConnectionFile;
    }

    /**
     * Sets the default value is false. See Remarks for more information.
     *
     * @param value the new default value is false. See Remarks for more information.
     */
    public void setAlwaysUseConnectionFile(int value) {
        m_AlwaysUseConnectionFile = value;
    }

    // ------------------------------------------------------------------------
    // Nested class DataConnectionNode
    // ------------------------------------------------------------------------
    static class DataConnectionNode extends Node {
        private DataConnection m_obj;

        DataConnectionNode(DataConnection obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        DataConnectionNode(DataConnection obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }

        @Override
        protected String getInternalPath() {
            return super.getInternalPath() + String.format(ShareConst.INDEX, m_obj.getID());
        }
    }
}
