package org.aspose.diagram;

/**
 * Determines whether a connector jumps when two connectors cross.
 */
public class ConLineJumpCode {

    // Private fields
    private int m_Value;
    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param value the initial ConLineJumpCodeValue
     */
    public ConLineJumpCode(int value) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    /**
     * Determines whether this instance has the default value.
     *
     * @return true if the value is undefined and the UnitFormulaErr is default
     */
    boolean isDefault() {
        return this.m_Value == ConLineJumpCodeValue.UNDEFINED && this.m_Ufe.isDefault();
    }

    /**
     * Determines whether a connector jumps when two connectors cross.
     *
     * @return a connector jumps when two connectors cross.
     */
    public int getValue() {
        return this.m_Value;
    }

    /**
     * Sets the ConLineJumpCodeValue.
     *
     * @param value the new value as an int constant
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
     * Sets the UnitFormulaErr.
     *
     * @param ufe the new UnitFormulaErr instance
     */
    public void setUfe(UnitFormulaErr ufe) {
        this.m_Ufe = ufe;
    }

    /**
     * Determines whether the specified object is equal to this instance.
     *
     * @param value the object to compare
     * @return true if equal, false otherwise
     */
    @Override
    public boolean equals(Object value) {
        boolean ret = false;
        if (value instanceof ConLineJumpCode) {
            ConLineJumpCode obj = (ConLineJumpCode) value;
            ret = (this.m_Value == obj.getValue()) && (this.m_Ufe.equals(obj.getUfe()));
        }
        return ret;
    }

    /**
     * Serves as a hash function for this type.
     *
     * @return the hash code
     */
    @Override
    public int hashCode() {
        return super.hashCode();
    }
}
