package org.aspose.diagram;

/**
 * Specifies whether dynamic (shape-to-shape) glue is allowed when connecting to a shape.
 */
public class GlueType {

    // Private fields
    private int m_Value;
    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param value the initial glue type value
     */
    public GlueType(int value) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    /**
     * Indicates whether this instance has the default values.
     *
     * @return true if the value is undefined and the unit formula error is default
     */
    boolean isDefault() {
        return this.m_Value == GlueTypeValue.UNDEFINED && this.m_Ufe.isDefault();
    }

    /**
     * Gets the glue type value.
     *
     * @return the glue type value
     */
    public int getValue() {
        return this.m_Value;
    }

    /**
     * Sets the glue type value.
     *
     * @param value the glue type value to set
     */
    public void setValue(int value) {
        this.m_Value = value;
    }

    /**
     * Gets the unit formula error associated with this glue type.
     *
     * @return the unit formula error
     */
    public UnitFormulaErr getUfe() {
        return this.m_Ufe;
    }

    /**
     * Determines whether the specified object is equal to the current object.
     *
     * @param obj the object to compare with
     * @return true if the objects are equal; otherwise false
     */
    @Override
    public boolean equals(Object obj) {
        boolean ret = false;
        if (obj instanceof GlueType) {
            GlueType other = (GlueType) obj;
            ret = (this.m_Value == other.getValue()) && (this.m_Ufe.equals(other.getUfe()));
        }
        return ret;
    }

    /**
     * Serves as a hash function for this type.
     *
     * @return a hash code for the current object
     */
    @Override
    public int hashCode() {
        return super.hashCode();
    }
}
