package org.aspose.diagram;

/**
 * Specifies the type of behavior the x or y-coordinate of the control handle exhibits after the handle is moved.
 */
public class ConType implements Cloneable {

    // Private fields
    private int m_Value;
    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param value the initial ConValue (as int)
     */
    public ConType(int value) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    /**
     * Indicates whether this instance has the default values.
     *
     * @return true if default, false otherwise
     */
    boolean isDefault() {
        return (this.m_Value == ConValue.UNDEFINED) && this.m_Ufe.isDefault();
    }

    /**
     * Specifies the type of behavior the x or y-coordinate of the control handle exhibits after the handle is moved.
     *
     * @return the type of behavior the x or y-coordinate of the control handle exhibits after the handle is moved.
     */
    public int getValue() {
        return this.m_Value;
    }

    /**
     * Sets the ConValue.
     *
     * @param value the new value (as int)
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
     * Sets the UnitFormulaErr.
     *
     * @param ufe the new UnitFormulaErr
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
        if (obj instanceof ConType) {
            ConType other = (ConType) obj;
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
     * @return a cloned copy
     */
    @Override
    public Object clone() {
        try {
            ConType copy = (ConType) super.clone(); // shallow copy
            CloneHelper.createDeepCopy(copy);        // deep copy of referenced objects
            return copy;
        } catch (CloneNotSupportedException e) {
            // This should never happen because we implement Cloneable
            throw new AssertionError(e);
        }
    }
}
