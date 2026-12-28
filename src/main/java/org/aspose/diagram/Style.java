package org.aspose.diagram;

/**
 * Specifies the character formatting applied to a range of text in the shape's text block.
 */
public class Style implements Cloneable {
    // Private fields
    private int m_Value;
    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param value the value
     */
    public Style(int value) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    /**
     * Indicates whether this style is the default.
     *
     * @return true if default, false otherwise
     */
    boolean isDefault() {
        return (this.m_Value == StyleValue.UNDEFINED) && this.m_Ufe.isDefault();
    }

    /**
     * Gets the style value.
     *
     * @return the style value.
     */
    public int getValue() {
        return this.m_Value;
    }

    /**
     * Sets the style value.
     *
     * @param value the new style value.
     */
    public void setValue(int value) {
        this.m_Value = value;
    }

    /**
     * Gets the UnitFormulaErr associated with this style.
     *
     * @return the UnitFormulaErr instance
     */
    public UnitFormulaErr getUfe() {
        return this.m_Ufe;
    }

    /**
     * Sets the UnitFormulaErr associated with this style.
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
     * @return true if equal, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        boolean ret = false;
        if (obj instanceof Style) {
            Style other = (Style) obj;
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

    /**
     * Creates a deep copy of this instance.
     *
     * @return a cloned object
     */
    public Object clone() {
        // Shallow copy using constructor and field copy
        Style copy = new Style(this.m_Value);
        copy.setUfe(this.m_Ufe);
        CloneHelper.createDeepCopy(copy);
        return copy;
    }
}
