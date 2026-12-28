package org.aspose.diagram;

/**
 * Indicates a row in the data recordset.
 */
public class Row {

    // Private fields
    private long m_RowID = ShareConst.LONG_DEFAULT;
    private long m_ShapeID = ShareConst.LONG_DEFAULT;
    private long m_PageID = ShareConst.LONG_DEFAULT;
    private Node m_Node;

    Row(Node parent) {
        m_Node = new RowNode(this, parent);
    }

    /**
     * Constructor.
     */
    public Row() {
        this(null);
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return DataRecordSetConst.REFRESH_CONFLICT;
    }

    /** Is default state of object */
    boolean isDefault() {
        return m_RowID == ShareConst.LONG_DEFAULT &&
               m_ShapeID == ShareConst.LONG_DEFAULT &&
               m_PageID == ShareConst.LONG_DEFAULT;
    }

    /**
     * The original row ID.
     *
     * @return the original row ID.
     */
    public long getRowID() {
        return m_RowID;
    }

    /**
     * Sets the original row ID.
     *
     * @param value the new original row ID.
     */
    public void setRowID(long value) {
        m_RowID = value;
    }

    /**
     * Shape ID of the shape.
     *
     * @return shape ID of the shape.
     */
    public long getShapeID() {
        return m_ShapeID;
    }

    /**
     * Sets the shape id.
     *
     * @param value the new shape id.
     */
    public void setShapeID(long value) {
        m_ShapeID = value;
    }

    /**
     * Page ID of the shape.
     *
     * @return page ID of the shape.
     */
    public long getPageID() {
        return m_PageID;
    }

    /**
     * Sets the page id.
     *
     * @param value the new page id.
     */
    public void setPageID(long value) {
        m_PageID = value;
    }

    /**
     * Nested class representing a node for a Row.
     */
    static class RowNode extends Node {
        // Private field
        private Row m_obj;

        RowNode(Row obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        RowNode(Row obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }

        @Override
        protected String getInternalPath() {
            return super.getInternalPath() + String.format(ShareConst.INDEX, m_obj.getRowID());
        }
    }
}
