package org.aspose.diagram;

/**
 * Integer value
 */
public class IntValue implements Cloneable {

    // Private fields
    private boolean m_isThemed;
    private int m_Value;

    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param value integer value
     * @param unit the unit of measure
     */
    public IntValue(int value, int unit) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(unit, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    boolean isDefault() {
        return (m_Value == ShareConst.INT_DEFAULT) && m_Ufe.isDefault() && !m_isThemed;
    }

    /**
     * Integer value.
     *
     * @return integer value.
     */
    public int getValue() {
        return m_Value;
    }

    /**
     * Sets the value.
     *
     * @param value the new value.
     */
    public void setValue(int value) {
        this.m_Value = value;
    }


    boolean isValueThemed() {
        return m_isThemed;
    }

    /**
     * Indicates whether the value is themed.
     *
     * @return true if the value is themed.
     */
    public boolean isThemed() {
        return m_isThemed || "THEMEVAL()".equals(m_Ufe.getF());
    }

    /**
     * Sets whether the value is themed.
     *
     * @param themed true if the value is themed.
     */
    public void setThemed(boolean themed) {
        this.m_isThemed = themed;
    }

    /**
     * Attributes of an element.
     *
     * @return attributes of an element.
     */
    public UnitFormulaErr getUfe() {
        return m_Ufe;
    }

    /**
     * Sets the ufe.
     *
     * @param ufe the new ufe.
     */
    public void setUfe(UnitFormulaErr ufe) {
        this.m_Ufe = ufe;
    }

    /**
     * Are objects equal.
     *
     * @param obj object to compare
     * @return true if equal
     */
    @Override
    public boolean equals(Object obj) {
        if (obj instanceof IntValue) {
            IntValue intValue = (IntValue) obj;
            return (this.m_Value == intValue.m_Value) && this.m_Ufe.equals(intValue.m_Ufe);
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
     * @return deep copy
     */
    @Override
    public Object clone() {
        try {
            IntValue copy = (IntValue) super.clone();
            CloneHelper.createDeepCopy(copy);
            return copy;
        } catch (CloneNotSupportedException e) {
            // This should never happen because we implement Cloneable
            throw new AssertionError(e);
        }
    }
}
