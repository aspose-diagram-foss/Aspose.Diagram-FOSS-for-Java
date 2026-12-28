package org.aspose.diagram;

/**
 * Specifies the position of the shape's text relative to the baseline.
 */
public class Pos implements Cloneable {
    // Private fields
    private int m_Value;
    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param value the position value
     */
    public Pos(int value) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    /**
     * Indicates whether this instance has the default value.
     *
     * @return true if default, false otherwise
     */
    boolean isDefault() {
        return this.m_Value == PosValue.UNDEFINED && this.m_Ufe.isDefault();
    }

    /**
     * Specifies the position of the shape's text relative to the baseline.
     *
     * @return the position of the shape's text relative to the baseline.
     */
    public int getValue() {
        return this.m_Value;
    }

    /**
     * Sets the position of the shape's text relative to the baseline.
     *
     * @param value the new position of the shape's text relative to the baseline.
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
        if (obj instanceof Pos) {
            Pos other = (Pos) obj;
            ret = (this.m_Value == other.getValue()) && (this.m_Ufe.equals(other.getUfe()));
        }
        return ret;
    }

    /**
     * Serves as a hash function for a particular type.
     */
    @Override
    public int hashCode() {
        return super.hashCode();
    }

    /**
     * Creates deep copy of this instance.
     */
    @Override
    public Object clone() {
        try {
            Pos copy = (Pos) super.clone(); // shallow copy
            CloneHelper.createDeepCopy(copy);
            return copy;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }
}
