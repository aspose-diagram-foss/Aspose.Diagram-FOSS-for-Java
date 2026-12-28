package org.aspose.diagram;

/**
 * Specifies how the user selects a group shape and its members.
 */
public class SelectMode {

    // Private fields
    private int m_Value;
    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param value the select mode value
     */
    public SelectMode(int value) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    /**
     * Indicates whether this instance is the default.
     *
     * @return true if default, false otherwise
     */
    boolean isDefault() {
        return this.m_Value == SelectModeValue.UNDEFINED && this.m_Ufe.isDefault();
    }

    /**
     * Specifies how the user selects a group shape and its members.
     *
     * @return how the user selects a group shape and its members.
     */
    public int getValue() {
        return this.m_Value;
    }

    /**
     * Sets the select mode value.
     *
     * @param value the new value
     */
    public void setValue(int value) {
        this.m_Value = value;
    }

    /**
     * Specifies attributes of an element.
     *
     * @return attributes of an element.
     */
    public UnitFormulaErr getUfe() {
        return this.m_Ufe;
    }

    /**
     * Are objects equal.
     */
    @Override
    public boolean equals(Object obj) {
        if (obj instanceof SelectMode) {
            SelectMode other = (SelectMode) obj;
            return (this.m_Value == other.getValue()) && (this.m_Ufe.equals(other.getUfe()));
        }
        return false;
    }

    /**
     * Serves as a hash function for a particular type.
     */
    @Override
    public int hashCode() {
        return super.hashCode();
    }
}
