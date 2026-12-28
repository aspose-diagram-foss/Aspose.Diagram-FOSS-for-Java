package org.aspose.diagram;

/**
 * Specifies various types, based on the element in which it is contained.
 */
public class TypeConnection implements Cloneable {

    // Private fields
    private int m_Value;
    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param value the initial TypeConnectionValue
     */
    public TypeConnection(int value) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    /**
     * Internal property indicating whether this instance is default.
     * C# internal property; package-private in Java.
     *
     * @return true if default, otherwise false
     */
    boolean isDefault() {
        return this.m_Value == TypeConnectionValue.UNDEFINED && this.m_Ufe.isDefault();
    }

    /**
     * Gets the TypeConnectionValue.
     *
     * @return the current value
     */
    public int getValue() {
        return this.m_Value;
    }

    /**
     * Sets the TypeConnectionValue.
     *
     * @param value the new value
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

    /**
     * Determines whether the specified object is equal to this instance.
     *
     * @param obj the object to compare
     * @return true if equal, otherwise false
     */
    @Override
    public boolean equals(Object obj) {
        boolean ret = false;
        if (obj instanceof TypeConnection) {
            TypeConnection other = (TypeConnection) obj;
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
     * @return a cloned TypeConnection object
     */
    @Override
    public Object clone() {
        TypeConnection copy = new TypeConnection(TypeConnectionValue.UNDEFINED);
        copy.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
        copy.m_Ufe = (UnitFormulaErr) this.m_Ufe.clone();
        copy.m_Value = this.m_Value;
        return copy;
    }
}
