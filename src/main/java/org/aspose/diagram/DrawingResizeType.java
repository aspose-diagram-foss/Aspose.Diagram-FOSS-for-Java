package org.aspose.diagram;

/**
 * Determines whether the drawing page resizes automatically to fit the diagram.
 */
public class DrawingResizeType implements Cloneable {

    // Private fields
    private int m_Value;
    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param value the drawing resize type value
     */
    public DrawingResizeType(int value) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    /**
     * Determines whether this instance has the default value.
     *
     * @return true if the value is undefined and the UnitFormulaErr is default
     */
    boolean isDefault() {
        return this.m_Value == DrawingResizeTypeValue.UNDEFINED && this.m_Ufe.isDefault();
    }

    /**
     * Gets the drawing resize type value.
     *
     * @return the value as an int (enum constant)
     */
    public int getValue() {
        return this.m_Value;
    }

    /**
     * Sets the drawing resize type value.
     *
     * @param value the new value (enum constant)
     */
    public void setValue(int value) {
        this.m_Value = value;
    }

    /**
     * Gets the UnitFormulaErr associated with this instance.
     *
     * @return the UnitFormulaErr object
     */
    public UnitFormulaErr getUfe() {
        return this.m_Ufe;
    }

    /**
     * Determines whether two DrawingResizeType objects are equal.
     *
     * @param obj the object to compare with
     * @return true if equal, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (obj instanceof DrawingResizeType) {
            DrawingResizeType other = (DrawingResizeType) obj;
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

    /**
     * Creates a deep copy of this instance.
     *
     * @return a cloned object
     */
    @Override
    public Object clone() {
        DrawingResizeType copy = new DrawingResizeType(this.m_Value);
        copy.m_Ufe = (UnitFormulaErr) this.m_Ufe.clone();
        return copy;
    }
}
