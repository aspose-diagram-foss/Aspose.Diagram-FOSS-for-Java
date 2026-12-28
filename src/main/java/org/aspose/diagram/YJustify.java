package org.aspose.diagram;

public class YJustify {
    private int m_Value;
    private UnitFormulaErr m_Ufe;

    public YJustify(int value) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    boolean isDefault() {
        return this.m_Value == YJustifyValue.UNDEFINED && this.m_Ufe.isDefault();
    }

    /**
     * Specifies the y-offset of the smart tag button relative to the point defined by the X and Y elements.
     *
     * @return the y-offset of the smart tag button relative to the point defined by the X and Y elements.
     */
    public int getValue() {
        return this.m_Value;
    }

    /**
     * Sets the y-offset of the smart tag button relative to the point defined by the X and Y elements.
     *
     * @param value the new y-offset of the smart tag button relative to the point defined by the X and Y elements.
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

    @Override
    public boolean equals(Object obj) {
        boolean ret = false;
        if (obj instanceof YJustify) {
            YJustify other = (YJustify) obj;
            ret = (this.m_Value == other.getValue()) && (this.m_Ufe.equals(other.getUfe()));
        }
        return ret;
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }
}
