package org.aspose.diagram;

/**
 * Specifies the current resize behavior setting for the shape when contained in a group.
 */
public class ResizeMode implements Cloneable {
    // Private fields
    private int m_Value;
    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param value the resize mode value
     */
    public ResizeMode(int value) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    /**
     * @return true if the mode is the default (undefined and the underlying UFE is default)
     */
    boolean isDefault() {
        return this.m_Value == ResizeModeValue.UNDEFINED && this.m_Ufe.isDefault();
    }

    /**
     * Specifies the current resize behavior setting for the shape when contained in a group.
     *
     * @return the value
     */
    public int getValue() {
        return this.m_Value;
    }

    /**
     * Sets the current resize behavior setting for the shape when contained in a group.
     *
     * @param value the new current resize behavior setting for the shape when contained in a group.
     */
    public void setValue(int value) {
        this.m_Value = value;
    }

    /**
     * Specifies attributes of an element.
     *
     * @return the UFE
     */
    public UnitFormulaErr getUfe() {
        return this.m_Ufe;
    }

    /**
     * Sets the attributes of an element.
     *
     * @param ufe the new ufe.
     */
    public void setUfe(UnitFormulaErr ufe) {
        this.m_Ufe = ufe;
    }

    /**
     * Are objects equal.
     *
     * @param obj the object to compare with
     * @return true if equal, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        boolean ret = false;
        if (obj instanceof ResizeMode) {
            ResizeMode other = (ResizeMode) obj;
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
     * @return the cloned object
     */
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
