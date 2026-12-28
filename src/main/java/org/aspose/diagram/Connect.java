package org.aspose.diagram;

/**
 * Represents a connection between two shapes in a drawing, such as a line and a box in an organization chart.
 */
public class Connect {

    // Private fields
    private long m_FromSheet = ShareConst.LONG_DEFAULT;
    private long m_ToSheet = ShareConst.LONG_DEFAULT;
    private String m_FromCell = ShareConst.EMPTY;
    private String m_ToCell = ShareConst.EMPTY;
    private int m_FromPart = FromPartValue.UNDEFINED;
    private int m_ToPart = ToPartValue.UNDEFINED;
    private int m_ConnectionIX = ShareConst.INT_DEFAULT;
    private Node m_Node;

    // Public Constructors
    /**
     * Constructor.
     */
    public Connect() {
        this(null);
    }

    Connect(Node parent) {
        m_Node = new ConnectNode(this, parent);
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return ConnectConst.CONNECT;
    }

    /**
     * Is default state of object
     */
    boolean isDefault() {
        return m_FromSheet == ShareConst.INT_DEFAULT &&
               m_ToSheet == ShareConst.INT_DEFAULT &&
               m_FromCell.equals(ShareConst.EMPTY) &&
               m_ToCell.equals(ShareConst.EMPTY) &&
               m_FromPart == FromPartValue.UNDEFINED &&
               m_ToPart == ToPartValue.UNDEFINED;
    }

    /**
     * The ID of the shape from which a connection or connections originate.
     */
    int getConnectionIX() {
        return m_ConnectionIX;
    }

    void setConnectionIX(int value) {
        m_ConnectionIX = value;
    }

    /**
     * The ID of the shape from which a connection or connections originate.
     *
     * @return the ID of the shape from which a connection or connections originate.
     */
    public long getFromSheet() {
        return m_FromSheet;
    }

    /**
     * Sets the ID of the shape from which a connection or connections originate.
     *
     * @param value the new ID of the shape from which a connection or connections originate.
     */
    public void setFromSheet(long value) {
        m_FromSheet = value;
    }

    /**
     * The ID of the shape to which one or more connections are made
     *
     * @return the ID of the shape to which one or more connections are made.
     */
    public long getToSheet() {
        return m_ToSheet;
    }

    /**
     * Sets the ID of the shape to which one or more connections are made.
     *
     * @param value the new ID of the shape to which one or more connections are made.
     */
    public void setToSheet(long value) {
        m_ToSheet = value;
    }

    /**
     * The cell from which a connection is made.
     *
     * @return the cell from which a connection is made.
     */
    public String getFromCell() {
        return m_FromCell;
    }

    /**
     * Sets the cell from which a connection is made.
     *
     * @param value the new cell from which a connection is made.
     */
    public void setFromCell(String value) {
        m_FromCell = value;
    }

    /**
     * The cell to which a connection is made.
     *
     * @return the cell to which a connection is made.
     */
    public String getToCell() {
        return m_ToCell;
    }

    /**
     * Sets the cell to which a connection is made.
     *
     * @param value the new cell to which a connection is made.
     */
    public void setToCell(String value) {
        m_ToCell = value;
    }

    /**
     * The cell from which a connection originates.
     *
     * @return the cell from which a connection originates.
     */
    public int getFromPart() {
        return m_FromPart;
    }

    /**
     * Sets the cell from which a connection originates.
     *
     * @param value the new cell from which a connection originates.
     */
    public void setFromPart(int value) {
        m_FromPart = value;
    }

    /**
     * The part of a shape to which a connection is made.
     *
     * @return the part of a shape to which a connection is made.
     */
    public int getToPart() {
        return m_ToPart;
    }

    /**
     * Sets the part of a shape to which a connection is made.
     *
     * @param value the new part of a shape to which a connection is made.
     */
    public void setToPart(int value) {
        m_ToPart = value;
    }

    // Clone method
    /**
     * Creates deep copy of this instance.
     */
    @Override
    public Object clone() {
        Connect copy = new Connect();
        copy.m_FromCell = this.m_FromCell;
        copy.m_FromPart = this.m_FromPart;
        copy.m_FromSheet = this.m_FromSheet;
        copy.m_ToCell = this.m_ToCell;
        copy.m_ToPart = this.m_ToPart;
        copy.m_ToSheet = this.m_ToSheet;
        return copy;
    }

    static class ConnectNode extends Node {
        private Connect m_obj;

        ConnectNode(Connect obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        ConnectNode(Connect obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }

        @Override
        protected String getInternalPath() {
            return super.getInternalPath() + String.format("[%d-%d]", m_obj.m_FromSheet, m_obj.m_ToSheet);
        }
    }
}
