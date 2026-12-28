package org.aspose.diagram;

/**
 * Specifies the size of the arrowhead of the line.
 */
public class ArrowSize {

    private int m_Value;
    private UnitFormulaErr m_Ufe;
    private boolean m_isThemed = false;

    /**
     * Constructor.
     *
     * @param value the arrow size value
     */
    public ArrowSize(int value) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    boolean isDefault() {
        return m_Value == ArrowSizeValue.UNDEFINED && m_Ufe.isDefault() && !m_isThemed;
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
     * Specifies the size of the arrowhead of the line.
     *
     * @return the size of the arrowhead of the line.
     */
    public int getValue() {
        return m_Value;
    }

    /**
     * Sets the size of the arrowhead of the line.
     *
     * @param value the new size of the arrowhead of the line.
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
     */
    @Override
    public boolean equals(Object obj) {
        boolean ret = false;
        if (obj instanceof ArrowSize) {
            ArrowSize other = (ArrowSize) obj;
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
}
