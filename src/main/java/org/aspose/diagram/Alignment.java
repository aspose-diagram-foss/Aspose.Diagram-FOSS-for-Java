package org.aspose.diagram;

/**
 * Specifies the tab alignment.
 */
public class Alignment {
    // Private fields
    private int m_Value;
    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param value alignment value
     */
    public Alignment(int value) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    /**
     * Indicates whether this alignment is the default.
     *
     * @return true if default
     */
    boolean isDefault() {
        return this.m_Value == AlignmentValue.UNDEFINED && this.m_Ufe.isDefault();
    }

    /**
     * Gets the alignment value.
     *
     * @return alignment value
     */
    public int getValue() {
        return this.m_Value;
    }

    /**
     * Sets the alignment value.
     *
     * @param value alignment value
     */
    public void setValue(int value) {
        this.m_Value = value;
    }

    /**
     * Gets the unit formula error.
     *
     * @return unit formula error
     */
    public UnitFormulaErr getUfe() {
        return this.m_Ufe;
    }

    /**
     * Are objects equal.
     */
    @Override
    public boolean equals(Object obj) {
        boolean ret = false;
        if (obj instanceof Alignment) {
            Alignment other = (Alignment) obj;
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
