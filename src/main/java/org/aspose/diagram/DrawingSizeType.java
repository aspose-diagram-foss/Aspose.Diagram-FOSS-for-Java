package org.aspose.diagram;

/**
 * Specifies the drawing size of a page.
 */
public class DrawingSizeType implements Cloneable {
    private int m_Value;
    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param value the drawing size type value
     */
    public DrawingSizeType(int value) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    boolean isDefault() {
        return this.m_Value == DrawingSizeTypeValue.UNDEFINED && this.m_Ufe.isDefault();
    }

    /**
     * Gets the drawing size type value.
     *
     * @return the value
     */
    public int getValue() {
        return this.m_Value;
    }

    /**
     * Sets the drawing size type value.
     *
     * @param value the new value
     */
    public void setValue(int value) {
        this.m_Value = value;
    }

    /**
     * Gets the unit formula error object.
     *
     * @return the UnitFormulaErr instance
     */
    public UnitFormulaErr getUfe() {
        return this.m_Ufe;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof DrawingSizeType) {
            DrawingSizeType other = (DrawingSizeType) obj;
            return (this.m_Value == other.getValue()) && (this.m_Ufe.equals(other.getUfe()));
        }
        return false;
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    @Override
    public Object clone() {
        DrawingSizeType copy = new DrawingSizeType(this.m_Value);
        copy.m_Ufe = (UnitFormulaErr) this.m_Ufe.clone();
        return copy;
    }
}
