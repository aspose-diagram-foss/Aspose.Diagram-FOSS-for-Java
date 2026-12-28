package org.aspose.diagram;

/**
 * Specifies the type of drawing scale to use for a page.
 */
public class DrawingScaleType implements Cloneable {

    // Private fields
    private int m_Value;
    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param value the drawing scale type value
     */
    public DrawingScaleType(int value) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }


    boolean isDefault() {
        return this.m_Value == DrawingScaleTypeValue.UNDEFINED && this.m_Ufe.isDefault();
    }

    /**
     * Gets the drawing scale type value.
     *
     * @return the value as an int (originally DrawingScaleTypeValue)
     */
    public int getValue() {
        return this.m_Value;
    }

    /**
     * Sets the drawing scale type value.
     *
     * @param value the new value (int representing DrawingScaleTypeValue)
     */
    public void setValue(int value) {
        this.m_Value = value;
    }

    /**
     * Gets the UnitFormulaErr associated with this drawing scale type.
     *
     * @return the UnitFormulaErr instance
     */
    public UnitFormulaErr getUfe() {
        return this.m_Ufe;
    }

    // -------------------------------------------------------------------------
    // Overridden methods
    // -------------------------------------------------------------------------

    @Override
    public boolean equals(Object obj) {
        boolean ret = false;
        if (obj instanceof DrawingScaleType) {
            DrawingScaleType other = (DrawingScaleType) obj;
            ret = (this.m_Value == other.getValue()) && (this.m_Ufe.equals(other.getUfe()));
        }
        return ret;
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }


    @Override
    public Object clone() {
        DrawingScaleType copy = new DrawingScaleType(this.m_Value);
        copy.m_Ufe = (UnitFormulaErr) this.m_Ufe.clone();
        return copy;
    }
}
