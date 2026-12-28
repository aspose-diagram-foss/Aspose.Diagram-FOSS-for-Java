package org.aspose.diagram;

/**
 * Specifies the output format for a drawing.
 */
public class OutputFormat implements Cloneable {

    // Private fields
    private int m_Value;
    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param value the output format value
     */
    public OutputFormat(int value) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    /**
     * Indicates whether this instance is the default format.
     *
     * @return true if default, false otherwise
     */
    boolean isDefault() {
        return this.m_Value == OutputFormatValue.UNDEFINED && this.m_Ufe.isDefault();
    }

    /**
     * Gets the output format value.
     *
     * @return the value
     */
    public int getValue() {
        return this.m_Value;
    }

    /**
     * Sets the output format value.
     *
     * @param value the new value
     */
    public void setValue(int value) {
        this.m_Value = value;
    }

    /**
     * Gets the UnitFormulaErr associated with this format.
     *
     * @return the UnitFormulaErr instance
     */
    public UnitFormulaErr getUfe() {
        return this.m_Ufe;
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
        if (obj instanceof OutputFormat) {
            OutputFormat other = (OutputFormat) obj;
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

    /**
     * Creates a deep copy of this instance.
     *
     * @return a cloned OutputFormat
     */
    @Override
    public Object clone() {
        OutputFormat copy = new OutputFormat(this.m_Value);
        copy.m_Ufe = (UnitFormulaErr) this.m_Ufe.clone();
        return copy;
    }
}
