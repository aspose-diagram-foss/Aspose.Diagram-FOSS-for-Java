package org.aspose.diagram;

/**
 * Specifies which dynamic connectors to line up on top of one another if they route on top of each other.
 */
public class LineAdjustTo {

    // Private fields
    private int m_Value;
    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param value the value
     */
    public LineAdjustTo(int value) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    /**
     * C# internal property; package-private in Java.
     *
     * @return true if the value is undefined and the UnitFormulaErr is default
     */
    boolean isDefault() {
        return m_Value == LineAdjustToValue.UNDEFINED && m_Ufe.isDefault();
    }

    /**
     * Specifies which dynamic connectors to line up on top of one another if they route on top of each other.
     *
     * @return the current value
     */
    public int getValue() {
        return m_Value;
    }

    /**
     * Sets the which dynamic connectors to line up on top of one another if they route on top of each other.
     *
     * @param value the new value
     */
    public void setValue(int value) {
        this.m_Value = value;
    }

    /**
     * Gets the UnitFormulaErr associated with this instance.
     *
     * @return the UnitFormulaErr object
     */
    public UnitFormulaErr getUfe() {
        return m_Ufe;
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
        if (obj instanceof LineAdjustTo) {
            LineAdjustTo other = (LineAdjustTo) obj;
            ret = (m_Value == other.getValue()) && (m_Ufe.equals(other.getUfe()));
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
