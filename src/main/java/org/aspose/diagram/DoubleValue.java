package org.aspose.diagram;

/**
 * Double value
 */
public class DoubleValue implements Cloneable {
    // Public Fields
    private boolean m_isThemed;
    private double m_Value;

    private UnitFormulaErr m_Ufe;

    // Constructors
    /**
     * Constructor.
     *
     * @param value the numeric value
     * @param unit  the measurement unit (MeasureConst)
     */
    public DoubleValue(double value, int unit) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(unit, ShareConst.EMPTY, ShareConst.EMPTY);
        // convert to inch
        switch (unit) {
            case MeasureConst.UNDEFINED:
                break;
            case MeasureConst.CM:
                this.m_Value /= (ConvertUtilCore.MM_PER_INCH / 10.0);
                break;
            case MeasureConst.F_I:
            case MeasureConst.FT:
                this.m_Value /= ConvertUtilCore.FEET_PER_INCH;
                break;
            case MeasureConst.IN:
                break;
            case MeasureConst.IN_F:
                break;
            case MeasureConst.KM:
                this.m_Value = this.m_Value / ConvertUtilCore.MM_PER_INCH * 1000 * 1000;
                break;
            case MeasureConst.M:
                this.m_Value = this.m_Value / ConvertUtilCore.MM_PER_INCH * 1000;
                break;
            case MeasureConst.MI:
                break;
            case MeasureConst.MI_F:
                break;
            case MeasureConst.MM:
                this.m_Value /= ConvertUtilCore.MM_PER_INCH;
                break;
            case MeasureConst.P_PT:
            case MeasureConst.PT:
                this.m_Value = ConvertUtilCore.pointToInch(this.m_Value);
                break;
            case MeasureConst.YD:
                break;
            case MeasureConst.AD:
                break;
            case MeasureConst.AM:
                break;
            case MeasureConst.AS:
                break;
            case MeasureConst.DA:
                break;
            case MeasureConst.DEG:
                break;
            case MeasureConst.RAD:
                break;
            case MeasureConst.DE:
                break;
            case MeasureConst.ED:
                break;
            case MeasureConst.EH:
                break;
            case MeasureConst.EM:
                break;
            case MeasureConst.ES:
                break;
            case MeasureConst.EW:
                break;
            case MeasureConst.DATE:
                break;
            case MeasureConst.BOOL:
                break;
            default:
                break;
        }
    }

    /**
     * Default constructor.
     */
    public DoubleValue() {
        // No initialization required
    }

    boolean isDefault() {
        return this.m_Value == ShareConst.DOUBLE_DEFAULT && this.m_Ufe.isDefault() && !this.m_isThemed;
    }

    /**
     * Double value.
     *
     * @return double value.
     */
    public double getValue() {
        return this.m_Value;
    }

    /**
     * Sets the value.
     *
     * @param value the new value.
     */
    public void setValue(double value) {
        this.m_Value = value;
    }

    
    boolean isValueThemed() {
        return this.m_isThemed;
    }

    /**
     * Indicates whether the value is themed.
     *
     * @return true if the value is themed.
     */
    public boolean isThemed() {
        return this.m_isThemed || (this.m_Ufe != null && "THEMEVAL()".equals(this.m_Ufe.getF()));
    }

    /**
     * Sets whether the value is themed.
     *
     * @param themed true if the value is themed.
     */
    public void setThemed(boolean themed) {
        this.m_isThemed = themed;
    }

    /**
     * Attributes of an element.
     *
     * @return attributes of an element.
     */
    public UnitFormulaErr getUfe() {
        return this.m_Ufe;
    }

    /**
     * Sets the ufe.
     *
     * @param ufe the new ufe.
     */
    public void setUfe(UnitFormulaErr ufe) {
        this.m_Ufe = ufe;
    }

    // Overrides
    @Override
    public boolean equals(Object obj) {
        boolean ret = false;
        if (obj instanceof DoubleValue) {
            DoubleValue doubleValue = (DoubleValue) obj;
            double thisRounded = Math.round(this.m_Value * 1e5) / 1e5;
            double otherRounded = Math.round(doubleValue.m_Value * 1e5) / 1e5;
            ret = (thisRounded == otherRounded) && this.m_Ufe.equals(doubleValue.m_Ufe);
        }
        return ret;
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    // Cloneable implementation
    @Override
    public Object clone() {
        try {
            DoubleValue copy = (DoubleValue) super.clone(); // shallow copy
            CloneHelper.createDeepCopy(copy); // deep copy of referenced objects
            return copy;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }
}
