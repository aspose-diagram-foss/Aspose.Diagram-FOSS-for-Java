package org.aspose.diagram;

/**
 * Specifies whether an endpoint of a 1-D shape moves to a horizontal or vertical
 * connection point on the shape it is glued to, using dynamic glue, when the shape
 * is moved to an ambiguous position.
 */
public class WalkPreference {

    // Private fields
    private int m_Value;
    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param value the walk preference value
     */
    public WalkPreference(int value) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    /**
     * Internal property in C# becomes public in Java.
     *
     * @return true if the instance is default
     */
    boolean isDefault() {
        return this.m_Value == WalkPreferenceValue.UNDEFINED && this.m_Ufe.isDefault();
    }

    /**
     * Gets the walk preference value.
     *
     * @return the walk preference value
     */
    public int getValue() {
        return this.m_Value;
    }

    /**
     * Sets the walk preference value.
     *
     * @param value the new walk preference value
     */
    public void setValue(int value) {
        this.m_Value = value;
    }

    /**
     * Gets the unit formula error.
     *
     * @return the unit formula error object
     */
    public UnitFormulaErr getUfe() {
        return this.m_Ufe;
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
        if (obj instanceof WalkPreference) {
            WalkPreference other = (WalkPreference) obj;
            ret = (this.m_Value == other.getValue()) && (this.m_Ufe.equals(other.getUfe()));
        }
        return ret;
    }

    /**
     * Serves as a hash function for this type.
     *
     * @return the hash code
     */
    @Override
    public int hashCode() {
        return super.hashCode();
    }
}
