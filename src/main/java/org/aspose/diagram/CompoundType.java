package org.aspose.diagram;

/**
 * Specifies the size of the arrowhead of the line.
 */
public class CompoundType {

    // Private fields
    private int m_Value;
    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param value the value
     */
    public CompoundType(int value) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    /**
     * Indicates whether this instance is the default.
     *
     * @return true if default, otherwise false
     */
    boolean isDefault() {
        return this.m_Value == CompoundTypeValue.UNDEFINED && this.m_Ufe.isDefault();
    }

    /**
     * Specifies the size of the arrowhead of the line.
     *
     * @return the size of the arrowhead of the line.
     */
    public int getValue() {
        return this.m_Value;
    }

    /**
     * Sets the CompoundTypeValue.
     *
     * @param value the new size of the arrowhead of the line.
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
     * Determines whether this object is equal to another.
     *
     * @param obj the object to compare with
     * @return true if equal, otherwise false
     */
    @Override
    public boolean equals(Object obj) {
        boolean ret = false;
        if (obj instanceof CompoundType) {
            CompoundType other = (CompoundType) obj;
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
