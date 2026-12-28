package org.aspose.diagram;

/**
 * Specified attributes of an element.
 */
public class UnitFormulaErrV extends UnitFormulaErr {
    private String m_V;

    /**
     * Constructor.
     *
     * @param f    formula string
     * @param err  error string
     * @param v    value string
     * @param unit the unit of measure
     */
    public UnitFormulaErrV(int unit, String f, String err, String v) {
        super(unit, f, err);
        this.m_V = v;
    }

    boolean isDefault() {
        return super.isDefault() && ShareConst.EMPTY.equals(m_V);
    }

    /**
     * Gets the V value.
     *
     * @return the string value
     */
    public String getV() {
        return m_V;
    }

    /**
     * Sets the V value.
     *
     * @param value the string value to set
     */
    public void setV(String value) {
        this.m_V = value;
    }

    @Override
    public boolean equals(Object value) {
        boolean ret = false;
        if (value instanceof UnitFormulaErrV) {
            UnitFormulaErrV unitFormulaErrV = (UnitFormulaErrV) value;
            ret = java.util.Objects.equals(this.m_V, unitFormulaErrV.m_V) && super.equals(unitFormulaErrV);
        }
        return ret;
    }

    /**
     * A hash code value for this object.
     *
     * @return a hash code value for this object.
     */
    public int getHashCode() {
        return super.hashCode();
    }

    @Override
    public Object clone() {
        return super.clone();
    }
}
