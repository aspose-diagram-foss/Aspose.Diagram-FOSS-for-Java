package org.aspose.diagram;

/**
 * Specifies whether objects are placeable or routable in diagrams when you use Microsoft Visio to lay out shapes on the drawing page.
 */
public class ObjType {

    private int m_Value;
    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param value the value
     */
    public ObjType(int value) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    /**
     *
     * @return true if the value is Undefined and the UnitFormulaErr is default
     */
    boolean isDefault() {
        return this.m_Value == ObjTypeValue.UNDEFINED && this.m_Ufe.isDefault();
    }

    /**
     * Gets the ObjTypeValue.
     *
     * @return the value as int
     */
    public int getValue() {
        return this.m_Value;
    }

    /**
     * Sets the ObjTypeValue.
     *
     * @param value the new value as int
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
     * Determines whether this object is equal to another.
     *
     * @param obj the object to compare with
     * @return true if equal
     */
    @Override
    public boolean equals(Object obj) {
        if (obj instanceof ObjType) {
            ObjType other = (ObjType) obj;
            return (this.m_Value == other.getValue()) && (this.m_Ufe.equals(other.getUfe()));
        }
        return false;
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
