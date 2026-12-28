package org.aspose.diagram;

/**
 * Specifies whether a placeable shape moves away when you drag another placeable shape near the shape on the drawing page.
 */
public class ShapePlowCode {

    // Private fields
    private int m_Value;
    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param value the value
     */
    public ShapePlowCode(int value) {
        setValue(value);
        m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    /**
     * @return true if the value is undefined and the UnitFormulaErr is default
     */
    boolean isDefault() {
        return getValue() == ShapePlowCodeValue.UNDEFINED && getUfe().isDefault();
    }

    /**
     * Specifies whether a placeable shape moves away when you drag another placeable shape near the shape on the drawing page.
     *
     * @return a placeable shape moves away when you drag another placeable shape near the shape on the drawing page.
     */
    public int getValue() {
        return m_Value;
    }

    /**
     * Sets the ShapePlowCodeValue.
     *
     * @param value the new value
     */
    public void setValue(int value) {
        m_Value = value;
    }

    /**
     * Specifies attributes of an element.
     *
     * @return attributes of an element.
     */
    public UnitFormulaErr getUfe() {
        return m_Ufe;
    }

    /**
     * Sets the UnitFormulaErr.
     *
     * @param ufe the new UnitFormulaErr instance
     */
    public void setUfe(UnitFormulaErr ufe) {
        m_Ufe = ufe;
    }

    /**
     * Are objects equal.
     */
    @Override
    public boolean equals(Object value) {
        boolean ret = false;
        if (value instanceof ShapePlowCode) {
            ShapePlowCode obj = (ShapePlowCode) value;
            ret = (m_Value == obj.getValue()) && (m_Ufe.equals(obj.getUfe()));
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
