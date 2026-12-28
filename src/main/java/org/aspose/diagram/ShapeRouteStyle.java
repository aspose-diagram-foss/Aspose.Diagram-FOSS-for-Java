package org.aspose.diagram;

/**
 * Specifies the routing style and direction for a connector on the drawing page.
 */
public class ShapeRouteStyle {

    // Private fields
    private int m_Value;
    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param value the routing style value
     */
    public ShapeRouteStyle(int value) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    /**
     * Indicates whether this instance has default values.
     *
     * @return true if default
     */
    boolean isDefault() {
        return this.m_Value == ShapeRouteStyleValue.UNDEFINED && this.m_Ufe.isDefault();
    }

    /**
     * Specifies the routing style and direction for a connector on the drawing page.
     *
     * @return the routing style and direction for a connector on the drawing page.
     */
    public int getValue() {
        return this.m_Value;
    }

    /**
     * Sets the routing style value.
     *
     * @param value the value to set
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
     * Sets the unit formula error.
     *
     * @param ufe the unit formula error to set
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
        if (obj instanceof ShapeRouteStyle) {
            ShapeRouteStyle other = (ShapeRouteStyle) obj;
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
