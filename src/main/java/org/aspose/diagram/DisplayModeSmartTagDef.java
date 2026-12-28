package org.aspose.diagram;

/**
 * DisplayMode element determines whether the smart tag appears when the user pauses the mouse over the tag,
 * when the shape is selected, or all the time.
 */
public class DisplayModeSmartTagDef {

    // Private fields
    private int m_Value;
    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param value the initial display mode value
     */
    public DisplayModeSmartTagDef(int value) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    boolean isDefault() {
        return this.m_Value == DisplayModeSmartTagDefValue.UNDEFINED && this.m_Ufe.isDefault();
    }

    /**
     * DisplayMode element determines whether the smart tag appears when the user pauses the mouse over the tag, when the shape is selected, or all the time.
     *
     * @return the current value as an int
     */
    public int getValue() {
        return this.m_Value;
    }

    /**
     * Sets the display mode value.
     *
     * @param value the new value as an int
     */
    public void setValue(int value) {
        this.m_Value = value;
    }

    /**
     * Specifies attributes of an element.
     *
     * @return the UnitFormulaErr object
     */
    public UnitFormulaErr getUfe() {
        return this.m_Ufe;
    }

    /**
     * Are objects equal.
     *
     * @param obj the object to compare with
     * @return true if equal, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        DisplayModeSmartTagDef other = (DisplayModeSmartTagDef) obj;
        return (this.m_Value == other.getValue()) && (this.m_Ufe.equals(other.getUfe()));
    }

    /**
     * Serves as a hash function for a particular type.
     *
     * @return hash code
     */
    @Override
    public int hashCode() {
        return super.hashCode();
    }
}
