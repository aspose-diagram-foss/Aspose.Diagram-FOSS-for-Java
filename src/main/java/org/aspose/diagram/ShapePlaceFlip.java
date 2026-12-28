package org.aspose.diagram;

/**
 * Specifies how a placeable shape flips and/or rotates on the page when a user selects Lay Out Shapes (Shapes menu).
 */
public class ShapePlaceFlip {

    // Private fields
    private int m_Value;
    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param value the initial ShapePlaceFlipValue
     */
    public ShapePlaceFlip(int value) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    /**
     * Indicates whether this instance has the default value.
     *
     * @return true if default, false otherwise
     */
    boolean isDefault() {
        return this.m_Value == ShapePlaceFlipValue.UNDEFINED && this.m_Ufe.isDefault();
    }

    /**
     * Specifies how a placeable shape flips and/or rotates on the page when a user selects Lay Out Shapes (Shapes menu).
     *
     * @return how a placeable shape flips and/or rotates on the page when a user selects Lay Out Shapes (Shapes menu).
     */
    public int getValue() {
        return this.m_Value;
    }

    /**
     * Sets the ShapePlaceFlipValue.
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
     * Sets the UnitFormulaErr associated with this shape.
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
        if (obj instanceof ShapePlaceFlip) {
            ShapePlaceFlip other = (ShapePlaceFlip) obj;
            ret = (this.m_Value == other.getValue()) && (this.m_Ufe.equals(other.getUfe()));
        }
        return ret;
    }

    /**
     * Serves as a hash function for a particular type.
     *
     * @return hash code value
     */
    @Override
    public int hashCode() {
        return super.hashCode();
    }
}
