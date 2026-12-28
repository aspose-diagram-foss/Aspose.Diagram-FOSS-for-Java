package org.aspose.diagram;

/**
 * Specifies the direction of line jumps on horizontal segments of dynamic connectors on the drawing page for which you haven't applied a local jump direction.
 */
public class PageLineJumpDirX {

    // Private fields
    private int m_Value;
    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param value the initial value
     */
    public PageLineJumpDirX(int value) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    /**
     * Internal property indicating whether this instance has the default value.
     *
     * @return true if default, false otherwise
     */
    boolean isDefault() {
        return this.m_Value == PageLineJumpDirXValue.UNDEFINED && this.m_Ufe.isDefault();
    }

    /**
     * Gets the direction value.
     *
     * @return the value
     */
    public int getValue() {
        return this.m_Value;
    }

    /**
     * Sets the direction value.
     *
     * @param value the new value
     */
    public void setValue(int value) {
        this.m_Value = value;
    }

    /**
     * Gets the UnitFormulaErr object.
     *
     * @return the unit formula error
     */
    public UnitFormulaErr getUfe() {
        return this.m_Ufe;
    }

    /**
     * Determines whether this object is equal to another.
     *
     * @param value the object to compare
     * @return true if equal, false otherwise
     */
    @Override
    public boolean equals(Object value) {
        boolean ret = false;
        if (value instanceof PageLineJumpDirX) {
            PageLineJumpDirX obj = (PageLineJumpDirX) value;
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
