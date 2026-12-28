package org.aspose.diagram;

/**
 * String value
 */
public class StrValue implements Cloneable {
    // Private fields
    private String m_Value = ShareConst.EMPTY;
    private UnitFormulaErr m_Ufe;

    // Constructors

    /**
     * Constructor.
     *
     * @param value string value
     */
    public StrValue(String value) {
        this(value, new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY));
    }

    /**
     * Constructor.
     *
     * @param value string value
     * @param ufe   unit formula error
     */
    public StrValue(String value, UnitFormulaErr ufe) {
        this.m_Value = value;
        this.m_Ufe = ufe;
    }

    /**
     * Constructor.
     *
     * @param value string value
     * @param unit the unit of measure
     */
    public StrValue(String value, int unit) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(unit, ShareConst.EMPTY, ShareConst.EMPTY);
    }


    /**
     * Internal virtual bool property IsDefault.
     */
    boolean isDefault() {
        return m_Value.equals(ShareConst.EMPTY) && m_Ufe.isDefault();
    }

    /**
     * Gets the string value.
     *
     * @return the value
     */
    public String getValue() {
        return m_Value;
    }

    /**
     * Sets the string value.
     *
     * @param value the new value
     */
    public void setValue(String value) {
        this.m_Value = value;
    }

    /**
     * Gets the UnitFormulaErr.
     *
     * @return the Ufe
     */
    public UnitFormulaErr getUfe() {
        return m_Ufe;
    }

    /**
     * Sets the UnitFormulaErr.
     *
     * @param ufe the new Ufe
     */
    public void setUfe(UnitFormulaErr ufe) {
        this.m_Ufe = ufe;
    }

    // Public methods

    /**
     * Are objects equal.
     *
     * @param obj the object to compare
     * @return true if equal
     */
    @Override
    public boolean equals(Object obj) {
        boolean ret = false;
        if (obj instanceof StrValue) {
            StrValue strValue = (StrValue) obj;
            ret = (m_Value.equals(strValue.m_Value)) && (m_Ufe.equals(strValue.m_Ufe));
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
     * @return cloned object
     */
    @Override
    public Object clone() {
        try {
            Object copy = super.clone();
            CloneHelper.createDeepCopy(copy);
            return copy;
        } catch (CloneNotSupportedException e) {
            // This should not happen because we implement Cloneable
            throw new RuntimeException(e);
        }
    }
}
