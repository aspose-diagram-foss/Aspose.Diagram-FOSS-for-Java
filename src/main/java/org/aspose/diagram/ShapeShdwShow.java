package org.aspose.diagram;

/**
 * Specifies the type of shadow for a shape.
 */
public class ShapeShdwShow {

    // Private fields
    private int m_Value;
    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param value the shadow show value
     */
    public ShapeShdwShow(int value) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    /**
     * @return true if the value is undefined and the UnitFormulaErr is default
     */
    boolean isDefault() {
        return this.m_Value == ShapeShdwShowValue.UNDEFINED && this.m_Ufe.isDefault();
    }

    /**
     * Specifies the type of shadow for a shape.
     *
     * @return the type of shadow for a shape.
     */
    public int getValue() {
        return this.m_Value;
    }

    /**
     * Sets the shadow show value.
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
     */
    @Override
    public boolean equals(Object obj) {
        boolean ret = false;
        if (obj instanceof ShapeShdwShow) {
            ShapeShdwShow other = (ShapeShdwShow) obj;
            ret = (this.m_Value == other.getValue()) && (this.m_Ufe.equals(other.getUfe()));
        }
        return ret;
    }

    /**
     * Serves as a hash function for a particular type.
     */
    @Override
    public int hashCode() {
        return super.hashCode();
    }
}
