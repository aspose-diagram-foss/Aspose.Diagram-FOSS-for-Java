package org.aspose.diagram;

/**
 * Specifies how shapes are placed on the page when shapes are laid out when a user selects Lay Out Shapes (Shape menu).
 */
public class PlaceStyle {

    // Private fields
    private int m_Value;
    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param value the initial PlaceStyleValue
     */
    public PlaceStyle(int value) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    /**
     * @return true if the style is default
     */
    boolean isDefault() {
        return this.m_Value == PlaceStyleValue.UNDEFINED && this.m_Ufe.isDefault();
    }

    /**
     * Specifies how shapes are placed on the page when shapes are laid out when a user selects Lay Out Shapes (Shape menu).
     *
     * @return how shapes are placed on the page when shapes are laid out when a user selects Lay Out Shapes (Shape menu).
     */
    public int getValue() {
        return this.m_Value;
    }

    /**
     * Sets the how shapes are placed on the page when shapes are laid out when a user selects Lay Out Shapes (Shape menu).
     *
     * @param value the new value.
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
     * @return true if equal
     */
    @Override
    public boolean equals(Object obj) {
        boolean ret = false;
        if (obj instanceof PlaceStyle) {
            PlaceStyle other = (PlaceStyle) obj;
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
