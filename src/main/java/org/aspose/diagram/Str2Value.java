package org.aspose.diagram;

/**
 * String value.
 */
public class Str2Value extends StrValue {
    // Private field
    private UnitFormulaErrV m_Ufev;


    /**
     * Constructor.
     *
     * @param value string value
     */
    public Str2Value(String value) {
        this(value, new UnitFormulaErrV(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY, ShareConst.EMPTY));
    }

    /**
     * Constructor.
     *
     * @param value string value
     * @param ufev  unit formula error value
     */
    public Str2Value(String value, UnitFormulaErrV ufev) {
        super(value, ufev);
        this.m_Ufev = ufev;
    }

    /**
     * Overrides the default check.
     *
     * @return true if this instance is the default value
     */
    @Override
    boolean isDefault() {
        return getValue().equals(ShareConst.EMPTY) && getUfev().isDefault();
    }

    /**
     * Gets the UnitFormulaErrV.
     *
     * @return the UnitFormulaErrV instance
     */
    public UnitFormulaErrV getUfev() {
        return m_Ufev;
    }

    /**
     * Sets the UnitFormulaErrV.
     *
     * @param value the UnitFormulaErrV to set
     */
    public void setUfev(UnitFormulaErrV value) {
        this.m_Ufev = value;
    }

    /**
     * Determines whether the specified object is equal to the current object.
     *
     * @param value the reference object with which to compare
     * @return true if the specified object is equal to the current object; otherwise, false
     */
    @Override
    public boolean equals(Object value) {
        boolean ret = false;
        if (value instanceof Str2Value) {
            Str2Value str2Value = (Str2Value) value;
            ret = (getValue().equals(str2Value.getValue())) && (getUfev().equals(str2Value.getUfev()));
        }
        return ret;
    }

    /**
     * Serves as a hash function for a particular type.
     *
     * @return a hash code for the current object
     */
    @Override
    public int hashCode() {
        return super.hashCode();
    }
}
