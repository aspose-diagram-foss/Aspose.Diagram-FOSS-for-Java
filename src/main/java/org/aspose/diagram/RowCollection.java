package org.aspose.diagram;

/**
 * Row collection.
 */
public class RowCollection extends Collection<Row> {
    // Private field
    private Node m_parent;

    RowCollection(Node parent) {
        this.m_parent = parent;
    }

    /**
     * Add the row in the collection.
     *
     * @param row the row to add
     * @return the index at which the row was added
     */
    public int add(Row row) {
        row.getNode().setParent(this.m_parent);
        getInnerList().add(row);
        int index = getInnerList().size() - 1;
        return index;
    }

    /**
     * Remove the row from the collection.
     *
     * @param row the row to remove
     */
    public void remove(Row row) {
        getInnerList().remove(row);
    }
}
