package org.aspose.diagram;

/**
 * Specifies the line pattern of the shape.
 */
public class LinePattern {

    // Private fields
    private int m_Value;

    private UnitFormulaErr m_Ufe;
    private boolean m_isThemed = false;

    /**
     * Constructor.
     *
     * @param value the line pattern value
     */
    public LinePattern(int value) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    boolean isDefault() {
        return m_Value == LinePatternValue.UNDEFINED && m_Ufe.isDefault() && !m_isThemed;
    }

    /**
     * Indicates whether the value is themed.
     *
     * @return true if the value is themed.
     */
    public boolean isThemed() {
        return m_isThemed || "THEMEVAL()".equals(m_Ufe.getF());
    }

    /**
     * Sets whether the value is themed.
     *
     * @param value true if the value is themed.
     */
    public void setThemed(boolean value) {
        this.m_isThemed = value;
    }

    /**
     * Specifies the line pattern of the shape.
     *
     * @return the line pattern of the shape.
     */
    public int getValue() {
        return m_Value;
    }

    /**
     * Sets the line pattern of the shape.
     *
     * @param value the new line pattern of the shape.
     */
    public void setValue(int value) {
        this.m_Value = value;
    }

    
    boolean isValueThemed() {
        return m_isThemed;
    }

    /**
     * Specifies attributes of an element.
     *
     * @return attributes of an element.
     */
    public UnitFormulaErr getUfe() {
        return m_Ufe;
    }

    /**
     * Are objects equal.
     *
     * @param obj the object to compare
     * @return true if equal
     */
    @Override
    public boolean equals(Object obj) {
        boolean ret = false;
        if (obj instanceof LinePattern) {
            LinePattern other = (LinePattern) obj;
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
}
