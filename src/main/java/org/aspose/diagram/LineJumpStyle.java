package org.aspose.diagram;

/**
 * Specifies the line jump style for all connectors on the drawing page that don't have a local line jump style.
 */
public class LineJumpStyle {

    // Private fields
    private int m_Value;
    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param value line jump style value
     */
    public LineJumpStyle(int value) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    boolean isDefault() {
        return (this.m_Value == LineJumpStyleValue.UNDEFINED) && this.m_Ufe.isDefault();
    }

    /**
     * Gets the line jump style value.
     *
     * @return the value
     */
    public int getValue() {
        return this.m_Value;
    }

    /**
     * Sets the line jump style value.
     *
     * @param value the value to set
     */
    public void setValue(int value) {
        this.m_Value = value;
    }

    /**
     * Gets the unit formula error.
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
        if (value instanceof LineJumpStyle) {
            LineJumpStyle obj = (LineJumpStyle) value;
            ret = (this.m_Value == obj.getValue()) && (this.m_Ufe.equals(obj.getUfe()));
        }
        return ret;
    }

    /**
     * Serves as a hash function for this type.
     *
     * @return hash code
     */
    public int getHashCode() {
        return super.hashCode();
    }
}
