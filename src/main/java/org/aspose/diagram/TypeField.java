package org.aspose.diagram;

/**
 * Type specifies a data type for the text field value.
 */
public class TypeField {

    private int m_Value;
    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param value the value
     */
    public TypeField(int value) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    /**
     * internal bool IsDefault -> package-private boolean isDefault()
     *
     * @return true if the field is default
     */
    boolean isDefault() {
        return this.m_Value == TypeFieldValue.UNDEFINED && this.m_Ufe.isDefault();
    }

    /**
     * Gets the TypeFieldValue.
     *
     * @return the TypeFieldValue.
     */
    public int getValue() {
        return this.m_Value;
    }

    /**
     * Sets the TypeFieldValue.
     *
     * @param value the new TypeFieldValue.
     */
    public void setValue(int value) {
        this.m_Value = value;
    }

    /**
     * Gets the UnitFormulaErr.
     *
     * @return the UnitFormulaErr instance
     */
    public UnitFormulaErr getUfe() {
        return this.m_Ufe;
    }

    @Override
    public boolean equals(Object value) {
        boolean ret = false;
        if (value instanceof TypeField) {
            TypeField obj = (TypeField) value;
            ret = (this.m_Value == obj.getValue()) && (this.m_Ufe.equals(obj.getUfe()));
        }
        return ret;
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    /**
     * Creates a deep copy of this instance.
     *
     * @return a cloned TypeField
     */
    public Object clone() {
        TypeField copy = new TypeField(TypeFieldValue.UNDEFINED);
        copy.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
        copy.m_Ufe = (UnitFormulaErr) this.m_Ufe.clone();
        copy.m_Value = this.m_Value;
        return copy;
    }
}
