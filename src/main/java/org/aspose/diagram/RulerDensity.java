package org.aspose.diagram;

/**
 * Specifies the horizontal subdivisions on the ruler for the page.
 */
public class RulerDensity implements Cloneable {

    // Private fields
    private int m_Value;
    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param value the ruler density value
     */
    public RulerDensity(int value) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    /**
     * Indicates whether this instance has the default values.
     *
     * @return true if default, false otherwise
     */
    boolean isDefault() {
        return this.m_Value == RulerDensityValue.UNDEFINED && this.m_Ufe.isDefault();
    }

    /**
     * Specifies the horizontal subdivisions on the ruler for the page.
     *
     * @return the value
     */
    public int getValue() {
        return this.m_Value;
    }

    /**
     * Sets the horizontal subdivisions on the ruler for the page.
     *
     * @param value the new horizontal subdivisions on the ruler for the page.
     */
    public void setValue(int value) {
        this.m_Value = value;
    }

    /**
     * Specifies attributes of an element.
     *
     * @return the UnitFormulaErr instance
     */
    public UnitFormulaErr getUfe() {
        return this.m_Ufe;
    }

    /**
     * Are objects equal.
     *
     * @param obj the object to compare with
     * @return true if equal, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        boolean ret = false;
        if (obj instanceof RulerDensity) {
            RulerDensity other = (RulerDensity) obj;
            ret = (this.m_Value == other.getValue()) && (this.m_Ufe.equals(other.getUfe()));
        }
        return ret;
    }

    /**
     * Serves as a hash function for a particular type.
     *
     * @return hash code
     */
    @Override
    public int hashCode() {
        return super.hashCode();
    }

    /**
     * Creates deep copy of this instance.
     *
     * @return a cloned RulerDensity object
     */
    @Override
    public Object clone() {
        RulerDensity copy = new RulerDensity(this.m_Value);
        copy.m_Ufe = (UnitFormulaErr) this.m_Ufe.clone();
        return copy;
    }
}
