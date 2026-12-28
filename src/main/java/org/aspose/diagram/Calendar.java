package org.aspose.diagram;

/**
 * Determines the calendar that is used for custom properties, text fields, and element formulas.
 */
public class Calendar implements Cloneable {

    // Private fields
    private int m_Value;
    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param value the calendar value
     */
    public Calendar(int value) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    /**
     * Indicates whether this calendar is the default.
     *
     * @return true if default, false otherwise
     */
    boolean isDefault() {
        return this.m_Value == CalendarValue.UNDEFINED && this.m_Ufe.isDefault();
    }

    /**
     * Gets the calendar value.
     *
     * @return the calendar value
     */
    public int getValue() {
        return this.m_Value;
    }

    /**
     * Sets the calendar value.
     *
     * @param value the new calendar value
     */
    public void setValue(int value) {
        this.m_Value = value;
    }

    /**
     * Gets the UnitFormulaErr associated with this calendar.
     *
     * @return the UnitFormulaErr instance
     */
    public UnitFormulaErr getUfe() {
        return this.m_Ufe;
    }

    /**
     * Sets the UnitFormulaErr associated with this calendar.
     *
     * @param ufe the new UnitFormulaErr instance
     */
    public void setUfe(UnitFormulaErr ufe) {
        this.m_Ufe = ufe;
    }

    /**
     * Determines whether the given object is equal to this Calendar.
     *
     * @param obj the object to compare
     * @return true if equal, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Calendar) {
            Calendar other = (Calendar) obj;
            return (this.m_Value == other.getValue()) && (this.m_Ufe.equals(other.getUfe()));
        }
        return false;
    }

    /**
     * Serves as a hash function for this Calendar.
     *
     * @return hash code
     */
    @Override
    public int hashCode() {
        return super.hashCode();
    }

    /**
     * Creates a deep copy of this instance.
     *
     * @return a cloned Calendar object
     */
    @Override
    public Object clone() {
        Calendar copy = new Calendar(CalendarValue.UNDEFINED);
        copy.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
        copy.m_Ufe = (UnitFormulaErr) this.m_Ufe.clone();
        copy.m_Value = this.m_Value;
        return copy;
    }
}
