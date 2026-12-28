package org.aspose.diagram;

/**
 * Specifies the direction of line jumps on vertical dynamic connectors on the drawing page
 * for which you haven't applied a local jump direction.
 */
public class PageLineJumpDirY {

    // Private fields
    private int m_Value;
    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param value the value
     */
    public PageLineJumpDirY(int value) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    /**
     * Internal bool IsDefault property.
     * In C# this was internal; in Java it is package-private.
     *
     * @return true if the value is undefined and the UnitFormulaErr is default.
     */
    boolean isDefault() {
        return this.m_Value == PageLineJumpDirYValue.UNDEFINED && this.m_Ufe.isDefault();
    }

    /**
     * Gets the PageLineJumpDirYValue.
     *
     * @return the current value (int constant from PageLineJumpDirYValue)
     */
    public int getValue() {
        return this.m_Value;
    }

    /**
     * Sets the PageLineJumpDirYValue.
     *
     * @param value the new value (int constant from PageLineJumpDirYValue)
     */
    public void setValue(int value) {
        this.m_Value = value;
    }

    /**
     * Gets the UnitFormulaErr associated with this object.
     *
     * @return the UnitFormulaErr instance.
     */
    public UnitFormulaErr getUfe() {
        return this.m_Ufe;
    }

    /**
     * Determines whether this object is equal to another.
     *
     * @param value the object to compare with.
     * @return true if equal; false otherwise.
     */
    @Override
    public boolean equals(Object value) {
        boolean ret = false;
        if (value instanceof PageLineJumpDirY) {
            PageLineJumpDirY obj = (PageLineJumpDirY) value;
            ret = (this.m_Value == obj.getValue()) && (this.m_Ufe.equals(obj.getUfe()));
        }
        return ret;
    }

    /**
     * Serves as a hash function for this type.
     *
     * @return hash code.
     */
    public int getHashCode() {
        return super.hashCode();
    }
}
