package org.aspose.diagram;

/**
 * Specifies the vertical alignment of text within the text block.
 */
public class VerticalAlign implements Cloneable {
    // Private fields
    private int m_Value;
    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param value the vertical alignment value
     */
    public VerticalAlign(int value) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    /**
     *
     * @return true if the instance represents the default state
     */
    boolean isDefault() {
        return this.m_Value == VerticalAlignValue.UNDEFINED && this.m_Ufe.isDefault();
    }

    /**
     * Gets the vertical alignment value.
     *
     * @return the alignment value (int representing VerticalAlignValue)
     */
    public int getValue() {
        return this.m_Value;
    }

    /**
     * Sets the vertical alignment value.
     *
     * @param value the new alignment value (int representing VerticalAlignValue)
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
        return this.m_Ufe;
    }

    /**
     * Sets the UnitFormulaErr associated with this alignment.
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
        if (obj instanceof VerticalAlign) {
            VerticalAlign other = (VerticalAlign) obj;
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
    @Override
    public Object clone() {
        try {
            Object copy = super.clone(); 
            CloneHelper.createDeepCopy(copy);
            return copy;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }
}
