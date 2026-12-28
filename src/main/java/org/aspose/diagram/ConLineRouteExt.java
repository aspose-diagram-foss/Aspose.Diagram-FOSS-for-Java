package org.aspose.diagram;

/**
 * Determines the appearance of a connector.
 */
public class ConLineRouteExt {

    // Private fields
    private int m_Value;
    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param value the initial ConLineRouteExtValue (enum) value
     */
    public ConLineRouteExt(int value) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    boolean isDefault() {
        return this.m_Value == ConLineRouteExtValue.UNDEFINED && this.m_Ufe.isDefault();
    }

    /**
     * Determines the appearance of a connector.
     *
     * @return the appearance of a connector.
     */
    public int getValue() {
        return this.m_Value;
    }

    /**
     * Sets the ConLineRouteExtValue.
     *
     * @param value the new value (int constant)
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
     * Determines whether this object is equal to another.
     *
     * @param obj the object to compare with
     * @return true if equal; false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        boolean ret = false;
        if (obj instanceof ConLineRouteExt) {
            ConLineRouteExt other = (ConLineRouteExt) obj;
            ret = (this.m_Value == other.getValue()) && (this.m_Ufe.equals(other.getUfe()));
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
