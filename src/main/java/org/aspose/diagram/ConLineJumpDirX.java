package org.aspose.diagram;

/**
 * Determines the line jump direction for line jumps occurring on a horizontal segment of a dynamic connector.
 */
public class ConLineJumpDirX {

    // Private fields
    private int m_Value;
    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param value the initial value
     */
    public ConLineJumpDirX(int value) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    /**
     * Indicates whether this instance has the default value.
     *
     * @return true if default, false otherwise
     */
    boolean isDefault() {
        return this.m_Value == ConLineJumpDirXValue.UNDEFINED && this.m_Ufe.isDefault();
    }

    /**
     * Determines the line jump direction for line jumps occurring on a horizontal segment of a dynamic connector.
     *
     * @return the line jump direction for line jumps occurring on a horizontal segment of a dynamic connector.
     */
    public int getValue() {
        return this.m_Value;
    }

    /**
     * Sets the line jump direction value.
     *
     * @param value the new value (int constant from ConLineJumpDirXValue)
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
     * Sets the UnitFormulaErr associated with this instance.
     *
     * @param ufe the new UnitFormulaErr object
     */
    public void setUfe(UnitFormulaErr ufe) {
        this.m_Ufe = ufe;
    }

    /**
     * Determines whether this object is equal to another.
     *
     * @param obj the object to compare with
     * @return true if equal, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        boolean ret = false;
        if (obj instanceof ConLineJumpDirX) {
            ConLineJumpDirX other = (ConLineJumpDirX) obj;
            ret = (this.m_Value == other.getValue()) && (this.m_Ufe.equals(other.getUfe()));
        }
        return ret;
    }

    /**
     * Returns a hash code for this object.
     *
     * @return hash code
     */
    @Override
    public int hashCode() {
        return super.hashCode();
    }
}
