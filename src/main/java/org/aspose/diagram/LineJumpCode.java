package org.aspose.diagram;

/**
 * Determines the dynamic connectors to which you want to add jumps.
 */
public class LineJumpCode {

    // Private fields
    private int m_Value;
    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param value the line jump code value
     */
    public LineJumpCode(int value) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    /**
     *
     * @return true if default
     */
    boolean isDefault() {
        return this.m_Value == LineJumpCodeValue.UNDEFINED && this.m_Ufe.isDefault();
    }

    /**
     * Determines the dynamic connectors to which you want to add jumps.
     *
     * @return the value
     */
    public int getValue() {
        return this.m_Value;
    }

    /**
     * Sets the line jump code value.
     *
     * @param value the value to set
     */
    public void setValue(int value) {
        this.m_Value = value;
    }

    /**
     * Specifies attributes of an element.
     *
     * @return the unit formula error object
     */
    public UnitFormulaErr getUfe() {
        return this.m_Ufe;
    }

    /**
     * Determines whether this object is equal to another.
     *
     * @param obj the object to compare
     * @return true if equal
     */
    @Override
    public boolean equals(Object obj) {
        boolean ret = false;
        if (obj instanceof LineJumpCode) {
            LineJumpCode other = (LineJumpCode) obj;
            ret = (this.m_Value == other.getValue()) && (this.m_Ufe.equals(other.getUfe()));
        }
        return ret;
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
