package org.aspose.diagram;

/**
 * Specifies which dynamic connectors to space apart if they route on top of each other.
 */
public class LineAdjustFrom {

    // Private fields
    private int m_Value;
    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param value the initial value
     */
    public LineAdjustFrom(int value) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    /**
     * Indicates whether this instance has the default value.
     *
     * @return true if default, false otherwise
     */
    boolean isDefault() {
        return this.m_Value == LineAdjustFromValue.UNDEFINED && this.m_Ufe.isDefault();
    }

    /**
     * Gets the value.
     *
     * @return the current value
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
     * Gets the UnitFormulaErr instance.
     *
     * @return the UnitFormulaErr object
     */
    public UnitFormulaErr getUfe() {
        return this.m_Ufe;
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
        if (value instanceof LineAdjustFrom) {
            LineAdjustFrom obj = (LineAdjustFrom) value;
            ret = (this.m_Value == obj.getValue()) && (this.m_Ufe.equals(obj.getUfe()));
        }
        return ret;
    }

    /**
     * Serves as a hash function for a particular type.
     *
     * @return hash code value
     */
    @Override
    public int hashCode() {
        return super.hashCode();
    }
}
