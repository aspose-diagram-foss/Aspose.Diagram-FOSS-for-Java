package org.aspose.diagram;

/**
 * Specifies how placeable shapes flip and/or rotate on a page when shapes are laid out using the
 * Lay Out Shapes command in Microsoft Visio. The following hexadecimal values are allowed.
 */
public class PlaceFlip {

    // Private fields
    private int m_Value;
    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param value the initial PlaceFlip value
     */
    public PlaceFlip(int value) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    /**
     * Indicates whether this instance has the default value.
     *
     * @return true if default, false otherwise
     */
    boolean isDefault() {
        return this.m_Value == PlaceFlipValue.UNDEFINED && this.m_Ufe.isDefault();
    }

    /**
     * Specifies how placeable shapes flip and/or rotate on a page when shapes are laid out using the Lay Out Shapes command in Microsoft Visio. The following hexadecimal values are allowed.
     *
     * @return how placeable shapes flip and/or rotate on a page when shapes are laid out using the Lay Out Shapes command in Microsoft Visio. The following hexadecimal values are allowed.
     */
    public int getValue() {
        return this.m_Value;
    }

    /**
     * Sets the how placeable shapes flip and/or rotate on a page when shapes are laid out using the Lay Out Shapes command in Microsoft Visio. The following hexadecimal values are allowed.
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
     * @return true if equal, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        boolean ret = false;
        if (obj instanceof PlaceFlip) {
            PlaceFlip other = (PlaceFlip) obj;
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
