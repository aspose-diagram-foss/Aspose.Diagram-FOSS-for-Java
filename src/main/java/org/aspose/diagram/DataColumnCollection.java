package org.aspose.diagram;

/**
 * DataColumn collection.
 */
public class DataColumnCollection extends Collection<DataColumn> {

    // Private Fields
    private String m_SortColumn = ShareConst.EMPTY;
    private int m_SortAsc = ShareConst.BOOL_DEFAULT;
    private Node m_Node;

    DataColumnCollection(Node parent) {
        m_Node = new DataColumnCollectionNode(this, parent);
    }

    // Public properties

    /**
     * The column on which to sort the data.
     *
     * @return the column on which to sort the data.
     */
    public String getSortColumn() {
        return m_SortColumn;
    }

    /**
     * Sets the column on which to sort the data.
     *
     * @param value the new column on which to sort the data.
     */
    public void setSortColumn(String value) {
        m_SortColumn = value;
    }

    /**
     * Whether to sort the SortColumn column in ascending (1) or descending (0) order.
     *
     * @return whether to sort the SortColumn column in ascending (1) or descending (0) order.
     */
    public int getSortAsc() {
        return m_SortAsc;
    }

    /**
     * Sets whether to sort the SortColumn column in ascending (1) or descending (0) order.
     *
     * @param value whether to sort the SortColumn column in ascending (1) or descending (0) order.
     */
    public void setSortAsc(int value) {
        m_SortAsc = value;
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return DataRecordSetConst.DATA_COLUMNS;
    }

    // Public methods

    /**
     * Add the dataColumn in the collection.
     *
     * @param dataColumn the column to add
     * @return the index at which the column was added
     */
    public int add(DataColumn dataColumn) {
        dataColumn.getNode().setParent(getNode());
        getInnerList().add(dataColumn);
        int index = getInnerList().size() - 1;
        return index;
    }

    /**
     * Remove the dataColumn from the collection.
     *
     * @param dataColumn the column to remove
     */
    public void remove(DataColumn dataColumn) {
        getInnerList().remove(dataColumn);
    }

    // ------------------------------------------------------------------------
    // Nested class: DataColumnCollectionNode
    // ------------------------------------------------------------------------
    static class DataColumnCollectionNode extends Node {

        // Private fields
        private DataColumnCollection m_obj;

        // Constructors
        DataColumnCollectionNode(DataColumnCollection obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        DataColumnCollectionNode(DataColumnCollection obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }
    }
}
