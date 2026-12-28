package org.aspose.diagram;

/**
 * Determines the line jump direction for line jumps occurring on a vertical segment of a dynamic connector.
 */
public class ConLineJumpDirY {

    // Private fields
    private int m_Value;
    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param value the initial value
     */
    public ConLineJumpDirY(int value) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    /**
     * Internal property indicating whether the object is in its default state.
     *
     * @return true if default, false otherwise
     */
    boolean isDefault() {
        return this.m_Value == ConLineJumpDirYValue.UNDEFINED && this.m_Ufe.isDefault();
    }

    /**
     * Determines the line jump direction for line jumps occurring on a vertical segment of a dynamic connector.
     *
     * @return the line jump direction for line jumps occurring on a vertical segment of a dynamic connector.
     */
    public int getValue() {
        return this.m_Value;
    }

    /**
     * Sets the line jump direction value.
     *
     * @param value the new value (int representing ConLineJumpDirYValue)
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
     * Sets the UnitFormulaErr associated with this object.
     *
     * @param ufe the new UnitFormulaErr instance
     */
    public void setUfe(UnitFormulaErr ufe) {
        this.m_Ufe = ufe;
    }

    /**
     * Determines whether this object is equal to another.
     *
     * @param value the object to compare with
     * @return true if equal, false otherwise
     */
    @Override
    public boolean equals(Object value) {
        boolean ret = false;
        if (value instanceof ConLineJumpDirY) {
            ConLineJumpDirY obj = (ConLineJumpDirY) value;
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
}
