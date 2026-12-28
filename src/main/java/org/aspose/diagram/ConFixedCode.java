package org.aspose.diagram;

/**
 * Determines when a connector reroutes.
 */
public class ConFixedCode {

    // Private fields
    private int m_Value;
    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param value the value
     */
    public ConFixedCode(int value) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    /**
     * Indicates whether this instance has the default values.
     *
     * @return true if default, false otherwise
     */
    boolean isDefault() {
        return this.m_Value == ConFixedCodeValue.UNDEFINED && this.m_Ufe.isDefault();
    }

    /**
     * Determines when a connector reroutes.
     *
     * @return when a connector reroutes.
     */
    public int getValue() {
        return this.m_Value;
    }

    /**
     * Sets the ConFixedCodeValue.
     *
     * @param value the new value as an int constant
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
     * Sets the UnitFormulaErr.
     *
     * @param ufe the new UnitFormulaErr instance
     */
    public void setUfe(UnitFormulaErr ufe) {
        this.m_Ufe = ufe;
    }

    /**
     * Determines equality with another object.
     *
     * @param value the object to compare
     * @return true if equal, false otherwise
     */
    @Override
    public boolean equals(Object value) {
        boolean ret = false;
        if (value instanceof ConFixedCode) {
            ConFixedCode obj = (ConFixedCode) value;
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
