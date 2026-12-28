package org.aspose.diagram;

/**
 * Specifies whether the shape text should be localized (translated into another language).
 */
public class LocalizeFont implements Cloneable {
    // Private fields
    private int m_Value;
    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param value the initial value
     */
    public LocalizeFont(int value) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }


    boolean isDefault() {
        return this.m_Value == LocalizeFontValue.UNDEFINED && this.m_Ufe.isDefault();
    }

    /**
     * Gets the value.
     *
     * @return the value
     */
    public int getValue() {
        return this.m_Value;
    }

    /**
     * Sets the value.
     *
     * @param value the value to set
     */
    public void setValue(int value) {
        this.m_Value = value;
    }

    /**
     * Gets the UnitFormulaErr.
     *
     * @return the UnitFormulaErr instance
     */
    public UnitFormulaErr getUfe() {
        return this.m_Ufe;
    }

    /**
     * Sets the UnitFormulaErr.
     *
     * @param ufe the UnitFormulaErr to set
     */
    public void setUfe(UnitFormulaErr ufe) {
        this.m_Ufe = ufe;
    }

    /**
     * Determines whether this instance is equal to another object.
     *
     * @param obj the object to compare with
     * @return true if equal; false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (obj instanceof LocalizeFont) {
            LocalizeFont other = (LocalizeFont) obj;
            return (this.m_Value == other.getValue()) && (this.m_Ufe.equals(other.getUfe()));
        }
        return false;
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

    /**
     * Creates deep copy of this instance.
     *
     * @return a deep copy
     */
    @Override
    public Object clone() {
        try {
            Object copy = super.clone();
            CloneHelper.createDeepCopy(copy);
            return copy;
        } catch (CloneNotSupportedException e) {
            // This should not happen because the class implements Cloneable semantics via ICloneable
            throw new RuntimeException(e);
        }
    }
}
