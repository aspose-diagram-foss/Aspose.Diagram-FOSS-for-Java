package org.aspose.diagram;

/**
 * Specifies the horizontal alignment of text in the shape's text block.
 */
public class HorzAlign {

    // Private fields
    private int m_Value;
    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param value the horizontal alignment value
     */
    public HorzAlign(int value) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    /**
     * Indicates whether this instance has the default value.
     *
     * @return true if default, false otherwise
     */
    boolean isDefault() {
        return (m_Value == HorzAlignValue.UNDEFINED) && m_Ufe.isDefault();
    }

    /**
     * Gets the horizontal alignment value.
     *
     * @return the alignment value
     */
    public int getValue() {
        return m_Value;
    }

    /**
     * Sets the horizontal alignment value.
     *
     * @param value the alignment value to set
     */
    public void setValue(int value) {
        this.m_Value = value;
    }

    /**
     * Gets the UnitFormulaErr associated with this alignment.
     *
     * @return the UnitFormulaErr instance
     */
    public UnitFormulaErr getUfe() {
        return m_Ufe;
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
        if (obj instanceof HorzAlign) {
            HorzAlign other = (HorzAlign) obj;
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
