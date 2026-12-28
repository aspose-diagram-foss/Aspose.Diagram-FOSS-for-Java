package org.aspose.diagram;

/**
 * Specifies the routing style and direction for all dynamic connectors on the drawing page that don't have a local routing style.
 */
public class RouteStyle {

    // Private fields
    private int m_Value;
    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param value the routing style value
     */
    public RouteStyle(int value) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    /**
     * @return true if default
     */
    boolean isDefault() {
        return this.m_Value == RouteStyleValue.UNDEFINED && this.m_Ufe.isDefault();
    }

    /**
     * Specifies the routing style and direction for all dynamic connectors on the drawing page that don't have a local routing style.
     *
     * @return the routing style value
     */
    public int getValue() {
        return this.m_Value;
    }

    /**
     * Sets the routing style and direction for all dynamic connectors on the drawing page that don't have a local routing style.
     *
     * @param value the new routing style and direction for all dynamic connectors on the drawing page that don't have a local routing style.
     */
    public void setValue(int value) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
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
     * @param obj the object to compare
     * @return true if equal
     */
    @Override
    public boolean equals(Object obj) {
        boolean ret = false;
        if (obj instanceof RouteStyle) {
            RouteStyle other = (RouteStyle) obj;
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
}
