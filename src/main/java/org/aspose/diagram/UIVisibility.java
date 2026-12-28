package org.aspose.diagram;

/**
 * Specifies the tab alignment.
 */
public class UIVisibility implements Cloneable { 
    // Private fields
    private int m_Value;
    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param value the value
     */
    public UIVisibility(int value) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    /**
     * Indicates whether this instance is default.
     *
     * @return true if default
     */
    boolean isDefault() {
        return (this.m_Value == UIVisibilityValue.UNDEFINED) && this.m_Ufe.isDefault();
    }

    /**
     * Gets the UIVisibility value.
     *
     * @return the UIVisibility value.
     */
    public int getValue() {
        return this.m_Value;
    }

    /**
     * Sets the UIVisibility value.
     *
     * @param value the new UIVisibility value.
     */
    public void setValue(int value) {
        this.m_Value = value;
    }

    /**
     * Gets the UnitFormulaErr instance.
     *
     * @return the UnitFormulaErr
     */
    public UnitFormulaErr getUfe() {
        return this.m_Ufe;
    }

    @Override
    public boolean equals(Object obj) {
        boolean ret = false;
        if (obj instanceof UIVisibility) {
            UIVisibility other = (UIVisibility) obj;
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
        UIVisibility copy = new UIVisibility(this.m_Value);
        copy.m_Ufe = (UnitFormulaErr) this.m_Ufe.clone();
        return copy;
    }
}
