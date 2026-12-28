package org.aspose.diagram;

/**
 * Determines the case of a shape's text.
 */
public class Case implements Cloneable {
    // Private fields
    private int m_Value;
    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param value the value
     */
    public Case(int value) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    /**
     *
     * @return true if the case is default
     */
    boolean isDefault() {
        return this.m_Value == CaseValue.UNDEFINED && this.m_Ufe.isDefault();
    }

    /**
     * Gets the case value.
     *
     * @return the case value (int)
     */
    public int getValue() {
        return this.m_Value;
    }

    /**
     * Sets the case value.
     *
     * @param value the new case value (int)
     */
    public void setValue(int value) {
        this.m_Value = value;
    }

    /**
     * Gets the UnitFormulaErr instance.
     *
     * @return the UnitFormulaErr
     */
    public UnitFormulaErr getUfe() {
        return this.m_Ufe;
    }

    /**
     * Sets the UnitFormulaErr instance.
     *
     * @param ufe the new UnitFormulaErr
     */
    public void setUfe(UnitFormulaErr ufe) {
        this.m_Ufe = ufe;
    }

    /**
     * Determines equality with another object.
     *
     * @param value the object to compare
     * @return true if equal
     */
    @Override
    public boolean equals(Object value) {
        boolean ret = false;
        if (value instanceof Case) {
            Case obj = (Case) value;
            ret = (this.m_Value == obj.getValue()) && (this.m_Ufe.equals(obj.getUfe()));
        }
        return ret;
    }

    /**
     * Serves as a hash function for this type.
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
     * @return the cloned object
     */
    @Override
    public Object clone() {
        try {
            Object copy = super.clone(); // uses Object.clone()
            CloneHelper.createDeepCopy(copy);
            return copy;
        } catch (CloneNotSupportedException e) {
            // This should never happen because we implement Cloneable
            throw new RuntimeException(e);
        }
    }
}
