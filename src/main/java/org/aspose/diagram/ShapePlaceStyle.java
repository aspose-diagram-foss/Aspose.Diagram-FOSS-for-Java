package org.aspose.diagram;

/**
 * Determines the placement style for children.
 */
public class ShapePlaceStyle {

    // Private fields
    private int m_Value;
    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param value the placement style value
     */
    public ShapePlaceStyle(int value) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    /**
     * Indicates whether this instance has the default values.
     *
     * @return true if default, false otherwise
     */
    boolean isDefault() {
        return (this.m_Value == ShapePlaceStyleValue.UNDEFINED) && this.m_Ufe.isDefault();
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
     * Sets the placement style value.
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
     * Sets the UnitFormulaErr object.
     *
     * @param ufe the new UnitFormulaErr
     */
    public void setUfe(UnitFormulaErr ufe) {
        this.m_Ufe = ufe;
    }

    /**
     * Are objects equal.
     */
    @Override
    public boolean equals(Object obj) {
        if (obj instanceof ShapePlaceStyle) {
            ShapePlaceStyle other = (ShapePlaceStyle) obj;
            return (this.m_Value == other.getValue()) && (this.m_Ufe.equals(other.getUfe()));
        }
        return false;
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
