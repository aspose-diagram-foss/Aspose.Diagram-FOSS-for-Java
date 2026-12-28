package org.aspose.diagram;

/**
 * Represents connector rule between two shapes with a connector,Including which connection point of which shape it starts from, the end shape and its connection point.
 */
public class ConnectorRule {
    // Private fields
    private long m_StartShapeId = ShareConst.LONG_DEFAULT;
    private long m_EndShapeId = ShareConst.LONG_DEFAULT;
    private Connection m_StartShapeConnection = null;
    private Connection m_EndShapeConnection = null;

    // Constructors
    /**
     * Constructor.
     */
    ConnectorRule() {
    }

    /**
     * Represents connector rule between two shapes with a connector,Including which connection point of which shape it starts from, the end shape and its connection point.
     */
    ConnectorRule(long startShapeId, Connection startShapeConnection, long endShapeId, Connection endShapeConnection) {
        this.m_StartShapeId = startShapeId;
        this.m_StartShapeConnection = startShapeConnection;
        this.m_EndShapeId = endShapeId;
        this.m_EndShapeConnection = endShapeConnection;
    }

    // Public getters
    /**
     * The shape from which a connection is made.
     *
     * @return the shape from which a connection is made.
     */
    public long getStartShapeId() {
        return m_StartShapeId;
    }

    /**
     * The shape's connection from which a connection is made.
     *
     * @return the shape's connection from which a connection is made.
     */
    public Connection getStartShapeConnection() {
        return m_StartShapeConnection;
    }

    /**
     * The shape's connection to which a connection is made.
     *
     * @return the shape's connection to which a connection is made.
     */
    public Connection getEndShapeConnection() {
        return m_EndShapeConnection;
    }

    /**
     * The shape to which a connection is made.
     *
     * @return the shape to which a connection is made.
     */
    public long getEndShapeId() {
        return m_EndShapeId;
    }

    // Internal setters
    void setInternalStartShapeId(long id) {
        this.m_StartShapeId = id;
    }

    void setInternalStartShapeConnection(Connection cn) {
        this.m_StartShapeConnection = cn;
    }

    void setInternalEndShapeConnection(Connection cn) {
        this.m_EndShapeConnection = cn;
    }

    void setInternalEndShapeId(long id) {
        this.m_EndShapeId = id;
    }
}
