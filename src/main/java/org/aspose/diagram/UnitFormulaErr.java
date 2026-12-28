package org.aspose.diagram;

/**
 * Specifies attributes of an element.
 */
public class UnitFormulaErr implements Cloneable {

    // Private fields
    private int m_Unit;
    private String m_F;
    private String m_Err;

    /**
     * Constructor.
     *
     * @param unit unit of measure
     * @param f    formula string
     * @param err  error string
     */
    public UnitFormulaErr(int unit, String f, String err) {
        this.m_Unit = unit;
        this.m_F = f;
        this.m_Err = err;
    }

    /**
     * Default constructor.
     */
    public UnitFormulaErr() {
    }

    /**
     * Indicates whether this instance has default values.
     *
     * @return true if default, false otherwise
     */
    boolean isDefault() {
        return this.m_Unit == MeasureConst.UNDEFINED
                && (ShareConst.EMPTY.equals(this.m_F) || "Inh".equals(this.m_F))
                && ShareConst.EMPTY.equals(this.m_Err);
    }

    /**
     * Units of measure.
     *
     * @return the unit
     */
    public int getUnit() {
        return this.m_Unit;
    }

    /**
     * Sets the units of measure.
     *
     * @param unit the unit to set
     */
    public void setUnit(int unit) {
        this.m_Unit = unit;
    }

    /**
     * Represents the element's formula.
     *
     * @return the formula string
     */
    public String getF() {
        return this.m_F;
    }

    /**
     * Sets the element's formula.
     *
     * @param f the formula string to set
     */
    public void setF(String f) {
        this.m_F = f;
    }

    /**
     * Indicates that the formula evaluates to an error.
     *
     * @return the error string
     */
    public String getErr() {
        return this.m_Err;
    }

    /**
     * Sets the error string.
     *
     * @param err the error string to set
     */
    public void setErr(String err) {
        this.m_Err = err;
    }

    /**
     * Determines whether the specified object is equal to the current object.
     *
     * @param value the object to compare with
     * @return true if equal, false otherwise
     */
    @Override
    public boolean equals(Object value) {
        boolean ret = false;
        if (value instanceof UnitFormulaErr) {
            UnitFormulaErr unitFormulaErr = (UnitFormulaErr) value;
            boolean fEqual = (this.m_F == null) ? unitFormulaErr.m_F == null
                    : this.m_F.equals(unitFormulaErr.m_F);
            boolean errEqual = (this.m_Err == null) ? unitFormulaErr.m_Err == null
                    : this.m_Err.equals(unitFormulaErr.m_Err);
            ret = (this.m_Unit == unitFormulaErr.m_Unit) && fEqual && errEqual;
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

    /**
     * Creates a deep copy of this instance.
     *
     * @return the cloned object
     */
    @Override
    public Object clone() {
        try {
            UnitFormulaErr copy = (UnitFormulaErr) super.clone();
            CloneHelper.createDeepCopy(copy);
            return copy;
        } catch (CloneNotSupportedException e) {
            // This should never happen because we implement Cloneable
            throw new RuntimeException(e);
        }
    }
}
