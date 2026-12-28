package org.aspose.diagram;

/**
 * Determines the line jump style for line jumps on a dynamic connector.
 */
public class ConLineJumpStyle {

    // Private fields
    private int m_Value;
    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param value the line jump style value
     */
    public ConLineJumpStyle(int value) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    /**
     * Indicates whether this instance has the default value.
     *
     * @return true if the value is undefined and the UnitFormulaErr is default
     */
    boolean isDefault() {
        return this.m_Value == ConLineJumpStyleValue.UNDEFINED && this.m_Ufe.isDefault();
    }

    /**
     * Determines the line jump style for line jumps on a dynamic connector.
     *
     * @return the line jump style for line jumps on a dynamic connector.
     */
    public int getValue() {
        return this.m_Value;
    }

    /**
     * Sets the line jump style value.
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
     * Sets the UnitFormulaErr associated with this style.
     *
     * @param ufe the new UnitFormulaErr
     */
    public void setUfe(UnitFormulaErr ufe) {
        this.m_Ufe = ufe;
    }

    /**
     * Determines whether the specified object is equal to the current object.
     *
     * @param value the object to compare with
     * @return true if equal; otherwise false
     */
    @Override
    public boolean equals(Object value) {
        boolean ret = false;
        if (value instanceof ConLineJumpStyle) {
            ConLineJumpStyle obj = (ConLineJumpStyle) value;
            ret = (this.m_Value == obj.getValue()) && (this.m_Ufe.equals(obj.getUfe()));
        }
        return ret;
    }

    /**
     * Serves as a hash function for a particular type.
     *
     * @return hash code
     */
    public int getHashCode() {
        return super.hashCode();
    }
}
