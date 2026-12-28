package org.aspose.diagram;

/**
 * Defines how a data column appears in the External Data window in the Visio user interface
 * and qualifies the data in the column by defining its data type and formatting.
 */
public class DataColumn {

    // Private fields
    private String m_ColumnNameID = ShareConst.EMPTY;
    private String m_Name = ShareConst.EMPTY;
    private String m_Label = ShareConst.EMPTY;
    private String m_OrigLabel = ShareConst.EMPTY;
    private long m_LangID = ShareConst.LONG_DEFAULT;
    private int m_Calendar = ShareConst.USHORT_DEFAULT;
    private int m_DataType = ShareConst.USHORT_DEFAULT;
    private String m_UnitType = ShareConst.EMPTY;
    private int m_Currency = ShareConst.USHORT_DEFAULT;
    private long m_Degree = ShareConst.LONG_DEFAULT;
    private long m_DisplayWidth = ShareConst.LONG_DEFAULT;
    private long m_DisplayOrder = ShareConst.LONG_DEFAULT;
    private int m_Mapped = ShareConst.BOOL_DEFAULT;
    private int m_Hyperlink = ShareConst.BOOL_DEFAULT;
    private Node m_Node;

    DataColumn(Node parent) {
        m_Node = new DataColumnNode(this, parent);
    }

    /**
     * Constructor.
     */
    public DataColumn() {
        this(null);
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return DataRecordSetConst.DATA_COLUMN;
    }

    /**
     * Is default state of object
     */
    boolean isDefault() {
        return m_ColumnNameID.equals(ShareConst.EMPTY) &&
               m_Name.equals(ShareConst.EMPTY) &&
               m_Label.equals(ShareConst.EMPTY) &&
               m_OrigLabel.equals(ShareConst.EMPTY) &&
               m_LangID == ShareConst.LONG_DEFAULT &&
               m_Calendar == ShareConst.USHORT_DEFAULT &&
               m_DataType == ShareConst.USHORT_DEFAULT &&
               m_UnitType.equals(ShareConst.EMPTY) &&
               m_Currency == ShareConst.USHORT_DEFAULT &&
               m_Degree == ShareConst.LONG_DEFAULT &&
               m_DisplayWidth == ShareConst.LONG_DEFAULT &&
               m_DisplayOrder == ShareConst.LONG_DEFAULT &&
               m_Mapped == ShareConst.BOOL_DEFAULT &&
               m_Hyperlink == ShareConst.BOOL_DEFAULT;
    }

    // Public properties with getters/setters

    /**
     * External name of the data column. Appears in the headings in the External Data window and in labels in data graphics.
     *
     * @return external name of the data column. Appears in the headings in the External Data window and in labels in data graphics.
     */
    public String getColumnNameID() {
        return m_ColumnNameID;
    }

    /**
     * Sets the column name id.
     *
     * @param value the new column name id.
     */
    public void setColumnNameID(String value) {
        m_ColumnNameID = value;
    }

    /**
     * Internal name of the data column. Used as the row name for the shape-data item (custom property) added to a shape when the shape is linked to a data row.
     *
     * @return internal name of the data column. Used as the row name for the shape-data item (custom property) added to a shape when the shape is linked to a data row.
     */
    public String getName() {
        return m_Name;
    }

    /**
     * Sets the name.
     *
     * @param value the new name.
     */
    public void setName(String value) {
        m_Name = value;
    }

    /**
     * Label of the data column.
     *
     * @return label of the data column.
     */
    public String getLabel() {
        return m_Label;
    }

    /**
     * Sets the label.
     *
     * @param value the new label.
     */
    public void setLabel(String value) {
        m_Label = value;
    }

    /**
     * Column label returned to Visio by the underlying ADO interface.
     *
     * @return column label returned to Visio by the underlying ADO interface.
     */
    public String getOrigLabel() {
        return m_OrigLabel;
    }

    /**
     * Sets the orig label.
     *
     * @param value the new orig label.
     */
    public void setOrigLabel(String value) {
        m_OrigLabel = value;
    }

    /**
     * The language ID of the data column
     *
     * @return the language ID of the data column.
     */
    public long getLangID() {
        return m_LangID;
    }

    /**
     * Sets the language ID of the data column.
     *
     * @param value the new language ID of the data column.
     */
    public void setLangID(long value) {
        m_LangID = value;
    }

    /**
     * Calendar ID of the data column.
     *
     * @return calendar ID of the data column.
     */
    public int getCalendar() {
        return m_Calendar;
    }

    /**
     * Sets the calendar.
     *
     * @param value the new calendar.
     */
    public void setCalendar(int value) {
        m_Calendar = value;
    }

    /**
     * Type of the data in the data column.
     *
     * @return type of the data in the data column.
     */
    public int getDataType() {
        return m_DataType;
    }

    /**
     * Sets the data type.
     *
     * @param value the new data type.
     */
    public void setDataType(int value) {
        m_DataType = value;
    }

    /**
     * Unit type of the data in the data column.
     *
     * @return unit type of the data in the data column.
     */
    public String getUnitType() {
        return m_UnitType;
    }

    /**
     * Sets the unit type.
     *
     * @param value the new unit type.
     */
    public void setUnitType(String value) {
        m_UnitType = value;
    }

    /**
     * Currency ID of the data column.
     *
     * @return currency ID of the data column.
     */
    public int getCurrency() {
        return m_Currency;
    }

    /**
     * Sets the currency.
     *
     * @param value the new currency.
     */
    public void setCurrency(int value) {
        m_Currency = value;
    }

    /**
     * Specifies the degree (power) of the units, for example squared, or cubed. The default (attribute absent) is 1.
     *
     * @return the degree (power) of the units, for example squared, or cubed. The default (attribute absent) is 1.
     */
    public long getDegree() {
        return m_Degree;
    }

    /**
     * Sets the degree (power) of the units, for example squared, or cubed. The default (attribute absent) is 1.
     *
     * @param value the new degree (power) of the units, for example squared, or cubed. The default (attribute absent) is 1.
     */
    public void setDegree(long value) {
        m_Degree = value;
    }

    /**
     * Width of the data column in the External Data window.
     *
     * @return width of the data column in the External Data window.
     */
    public long getDisplayWidth() {
        return m_DisplayWidth;
    }

    /**
     * Sets the display width.
     *
     * @param value the new display width.
     */
    public void setDisplayWidth(long value) {
        m_DisplayWidth = value;
    }

    /**
     * Defines the display position of the data column in the External Data window, from the left-most column (0) to the right-most column (largest value).
     *
     * @return the display position of the data column in the External Data window, from the left-most column (0) to the right-most column (largest value).
     */
    public long getDisplayOrder() {
        return m_DisplayOrder;
    }

    /**
     * Sets the display position of the data column in the External Data window, from the left-most column (0) to the right-most column (largest value).
     *
     * @param value the new display position of the data column in the External Data window, from the left-most column (0) to the right-most column (largest value).
     */
    public void setDisplayOrder(long value) {
        m_DisplayOrder = value;
    }

    /**
     * Specifies whether the column is visible in the External Data window. True (1) for the column to be visible; false (0) for the column not to be visible. The default (attribute absent) is for the column to be visible.
     *
     * @return the column is visible in the External Data window. True (1) for the column to be visible; false (0) for the column not to be visible. The default (attribute absent) is for the column to be visible.
     */
    public int getMapped() {
        return m_Mapped;
    }

    /**
     * Sets whether the column is visible in the External Data window. True (1) for the column to be visible; false (0) for the column not to be visible. The default (attribute absent) is for the column to be visible.
     *
     * @param value the new column is visible in the External Data window. True (1) for the column to be visible; false (0) for the column not to be visible. The default (attribute absent) is for the column to be visible.
     */
    public void setMapped(int value) {
        m_Mapped = value;
    }

    /**
     * Whether the data column creates a hyperlink in a shape when the shape is linked to data.
     *
     * @return whether the data column creates a hyperlink in a shape when the shape is linked to data.
     */
    public int getHyperlink() {
        return m_Hyperlink;
    }

    /**
     * Sets whether the data column creates a hyperlink in a shape when the shape is linked to data.
     *
     * @param value whether the data column creates a hyperlink in a shape when the shape is linked to data.
     */
    public void setHyperlink(int value) {
        m_Hyperlink = value;
    }

    // -----------------------------------------------------------------
    // Nested class DataColumnNode
    // -----------------------------------------------------------------
    static class DataColumnNode extends Node {

        private DataColumn m_obj;

        DataColumnNode(DataColumn obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        DataColumnNode(DataColumn obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }

        // Override of GetInternalPath method
        @Override
        protected String getInternalPath() {
            return super.getInternalPath() + String.format(ShareConst.INDEX, m_obj.getColumnNameID());
        }
    }
}
