package org.aspose.diagram;

/**
 * Defines a rule that compares a column in the parent DataRecordset element with a shape data item from the last successful automatic linking action performed in the user interface.
 */
public class AutoLinkComparison {

    // Private fields
    private String m_ColumnName = ShareConst.EMPTY;
    private int m_ContextType = ContextTypeValue.UNDEFINED;
    private Node m_Node;
    private String m_ContextTypeLabel = ShareConst.EMPTY;

    /**
     * Defines a rule that compares a column in the parent DataRecordset element with a shape data item from the last successful automatic linking action performed in the user interface.
     */
    AutoLinkComparison(Node parent) {
        m_Node = new AutoLinkComparisonNode(this, parent);
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return DataRecordSetConst.AUTO_LINK_COMPARISON;
    }

    /**
     * Is default state of object.
     */
    boolean isDefault() {
        return m_ColumnName.equals(ShareConst.EMPTY) &&
               m_ContextType == ContextTypeValue.UNDEFINED &&
               m_ContextTypeLabel.equals(ShareConst.EMPTY);
    }

    /**
     * Corresponds to a column name in the ADO recordset.
     *
     * @return corresponds to a column name in the ADO recordset.
     */
    public String getColumnName() {
        return m_ColumnName;
    }

    /**
     * Sets the column name.
     *
     * @param value the new column name.
     */
    public void setColumnName(String value) {
        m_ColumnName = value;
    }

    /**
     * Specifies properties of the group or shape to use for the comparison. Possible values are shown in the following table.
     *
     * @return properties of the group or shape to use for the comparison. Possible values are shown in the following table.
     */
    public int getContextType() {
        return m_ContextType;
    }

    /**
     * Sets the properties of the group or shape to use for the comparison. Possible values are shown in the following table.
     *
     * @param value the new context type.
     */
    public void setContextType(int value) {
        m_ContextType = value;
    }

    /**
     * If the ContextType value is 2 or 3, this attribute is required to define a comparison. For ContextType = 2, ContextTypeLabel must be the shape data item label, and if ContextType = 3, ContextTypeLabel must be the local row name.
     *
     * @return if the ContextType value is 2 or 3, this attribute is required to define a comparison. For ContextType = 2, ContextTypeLabel must be the shape data item label, and if ContextType = 3, ContextTypeLabel must be the local row name.
     */
    public String getContextTypeLabel() {
        return m_ContextTypeLabel;
    }

    /**
     * Sets the context type label.
     *
     * @param value the new context type label.
     */
    public void setContextTypeLabel(String value) {
        m_ContextTypeLabel = value;
    }

    static class AutoLinkComparisonNode extends Node {

        private AutoLinkComparison m_obj;

        AutoLinkComparisonNode(AutoLinkComparison obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        AutoLinkComparisonNode(AutoLinkComparison obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }
    }
}
