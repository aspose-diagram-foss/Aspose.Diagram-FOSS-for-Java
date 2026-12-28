package org.aspose.diagram;

/**
 * Specifies the type of horizontal/vertical grid to use for a page.
 */
public class GridDensity implements Cloneable {

    // Private fields
    private int m_Value;
    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param value the grid density value
     */
    public GridDensity(int value) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    /**
     * @return true if the value is undefined and the underlying UnitFormulaErr is default
     */
    boolean isDefault() {
        return this.m_Value == GridDensityValue.UNDEFINED && this.m_Ufe.isDefault();
    }

    /**
     * Specifies the type of horizontal/vertical grid to use for a page.
     *
     * @return the type of horizontal/vertical grid to use for a page.
     */
    public int getValue() {
        return this.m_Value;
    }

    /**
     * Sets the grid density value.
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
     * Are objects equal.
     *
     * @param obj the object to compare with
     * @return true if equal, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        boolean ret = false;
        if (obj instanceof GridDensity) {
            GridDensity other = (GridDensity) obj;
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
     * @return a cloned GridDensity object
     */
    @Override
    public Object clone() {
        GridDensity copy = new GridDensity(this.m_Value);
        copy.m_Ufe = (UnitFormulaErr) this.m_Ufe.clone();
        return copy;
    }
}
