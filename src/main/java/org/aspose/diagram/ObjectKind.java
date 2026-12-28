package org.aspose.diagram;

/**
 * Indicates the type of text field.
 */
public class ObjectKind {

    // Private fields
    private int m_Value;
    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param value the value
     */
    public ObjectKind(int value) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    /**
     * Internal bool IsDefault property.
     *
     * @return true if default
     */
    boolean isDefault() {
        return this.m_Value == ObjectKindValue.UNDEFINED && this.m_Ufe.isDefault();
    }

    /**
     * Indicates the type of text field.
     *
     * @return the ObjectKindValue (as int)
     */
    public int getValue() {
        return this.m_Value;
    }

    /**
     * Sets the ObjectKindValue.
     *
     * @param value the new value (int)
     */
    public void setValue(int value) {
        this.m_Value = value;
    }

    /**
     * Specifies attributes of an element.
     *
     * @return the UnitFormulaErr instance
     */
    public UnitFormulaErr getUfe() {
        return this.m_Ufe;
    }

    /**
     * Are objects equal.
     *
     * @param obj the object to compare with
     * @return true if equal
     */
    @Override
    public boolean equals(Object obj) {
        boolean ret = false;
        if (obj instanceof ObjectKind) {
            ObjectKind other = (ObjectKind) obj;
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

    /**
     * Creates deep copy of this instance.
     *
     * @return a cloned ObjectKind
     */
    @Override
    public Object clone() {
        ObjectKind copy = new ObjectKind(ObjectKindValue.UNDEFINED);
        copy.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
        copy.m_Ufe = (UnitFormulaErr) this.m_Ufe.clone();
        copy.m_Value = this.m_Value;
        return copy;
    }
}
