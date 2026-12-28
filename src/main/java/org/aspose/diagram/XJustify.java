package org.aspose.diagram;

/**
 * The x-offset of the smart tag button relative to the point defined by the X and Y elements.
 */
public class XJustify {

    // Private fields
    private int m_Value;
    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param value the value
     */
    public XJustify(int value) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    boolean isDefault() {
        return m_Value == XJustifyValue.RIGHT_JUSTIFIED && m_Ufe.isDefault();
    }

    /**
     * Gets the XJustifyValue.
     *
     * @return the current value (int representing XJustifyValue)
     */
    public int getValue() {
        return m_Value;
    }

    /**
     * Sets the XJustifyValue.
     *
     * @param value the new value (int representing XJustifyValue)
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
        return m_Ufe;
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
        if (value instanceof XJustify) {
            XJustify obj = (XJustify) value;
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
