package org.aspose.diagram;

/**
 * Specifies placement behavior for a placeable shape.
 */
public class ShapeFixedCode {

    // Private fields
    private int m_Value;
    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param value the initial ShapeFixedCodeValue
     */
    public ShapeFixedCode(int value) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    /**
     * @return true if the value is undefined and the UnitFormulaErr is default
     */
    boolean isDefault() {
        return this.m_Value == ShapeFixedCodeValue.UNDEFINED && this.m_Ufe.isDefault();
    }

    /**
     * Specifies placement behavior for a placeable shape.
     *
     * @return placement behavior for a placeable shape.
     */
    public int getValue() {
        return this.m_Value;
    }

    /**
     * Sets the ShapeFixedCodeValue.
     *
     * @param value the new value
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
     * Are objects equal.
     */
    @Override
    public boolean equals(Object obj) {
        boolean ret = false;
        if (obj instanceof ShapeFixedCode) {
            ShapeFixedCode other = (ShapeFixedCode) obj;
            ret = (this.m_Value == other.getValue()) && (this.m_Ufe.equals(other.getUfe()));
        }
        return ret;
    }

    /**
     * Serves as a hash function for a particular type.
     */
    @Override
    public int hashCode() {
        return super.hashCode();
    }
}
