package org.aspose.diagram;

import java.util.Date;

/**
 * Date and time value.
 */
public class DateValue {

    // Private fields
    private Date m_Value;
    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param value the date‑time value
     * @param unit  the measure unit (int constant from MeasureConst)
     */
    public DateValue(Date value, int unit) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(unit, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    /**
     * Indicates whether this instance has the default value.
     *
     * @return true if the value is default
     */
    boolean isDefault() {
        return (m_Value == ShareConst.dateDefault) && m_Ufe.isDefault();
    }

    /**
     * Gets the date and time value.
     *
     * @return the value
     */
    public Date getValue() {
        return m_Value;
    }

    /**
     * Sets the date and time value.
     *
     * @param value the new value
     */
    public void setValue(Date value) {
        this.m_Value = value;
    }

    /**
     * Gets the unit‑formula error object.
     *
     * @return the Ufe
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
        if (obj instanceof DateValue) {
            DateValue dateValue = (DateValue) obj;
            // Date equality: using equals for safety
            boolean valueEqual = (m_Value == null) ? dateValue.m_Value == null : m_Value.equals(dateValue.m_Value);
            ret = valueEqual && m_Ufe.equals(dateValue.m_Ufe);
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
