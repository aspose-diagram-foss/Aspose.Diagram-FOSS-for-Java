package org.aspose.diagram;

/**
 * Type specifies a data type for the custom property value.
 */
public class TypeProp {

    // Private fields
    private int m_Value;
    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param value the initial value
     */
    public TypeProp(int value) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    /**
     *
     * @return true if the value is undefined and the UnitFormulaErr is default
     */
    boolean isDefault() {
        return this.m_Value == TypePropValue.UNDEFINED && this.m_Ufe.isDefault();
    }

    /**
     * Gets the Value property.
     *
     * @return the current value
     */
    public int getValue() {
        return this.m_Value;
    }

    /**
     * Sets the Value property.
     *
     * @param value the value to set
     */
    public void setValue(int value) {
        this.m_Value = value;
    }

    /**
     * Gets the Ufe property.
     *
     * @return the current UnitFormulaErr
     */
    public UnitFormulaErr getUfe() {
        return this.m_Ufe;
    }

    /**
     * Sets the Ufe property.
     *
     * @param ufe the UnitFormulaErr to set
     */
    public void setUfe(UnitFormulaErr ufe) {
        this.m_Ufe = ufe;
    }

    /**
     * Are objects equal.
     *
     * @param obj the object to compare with
     * @return true if equal
     */
    @Override
    public boolean equals(Object obj) {
        boolean ret = false;
        if (obj instanceof TypeProp) {
            TypeProp other = (TypeProp) obj;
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
