package org.aspose.diagram;

/**
 * Specifies the default appearance for all connectors on a page.
 */
public class LineRouteExt {

    // Private fields
    private int m_Value;
    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param value the value
     */
    public LineRouteExt(int value) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    /**
     * Indicates whether this instance has the default settings.
     *
     * @return true if default, false otherwise
     */
    boolean isDefault() {
        return this.m_Value == LineRouteExtValue.UNDEFINED && this.m_Ufe.isDefault();
    }

    /**
     * Gets the LineRouteExtValue.
     *
     * @return the LineRouteExtValue.
     */
    public int getValue() {
        return this.m_Value;
    }

    /**
     * Sets the LineRouteExtValue.
     *
     * @param value the new LineRouteExtValue.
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
        if (obj instanceof LineRouteExt) {
            LineRouteExt other = (LineRouteExt) obj;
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
