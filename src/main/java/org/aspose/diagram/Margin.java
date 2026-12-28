package org.aspose.diagram;

/**
 * Specifies the margin.
 */
public class Margin {

    // Private fields
    private int m_Unit;
    private double m_Value;

    /**
     * Constructor.
     *
     * @param value the margin value
     * @param unit  the unit of measure (int constant from MeasureConst)
     */
    public Margin(double value, int unit) {
        this.m_Value = value;
        this.m_Unit = unit;
    }

    /**
     * Indicates whether this margin has the default values.
     *
     * @return true if value equals ShareConst.DOUBLE_DEFAULT and unit equals MeasureConst.UNDEFINED
     */
    boolean isDefault() {
        return m_Value == ShareConst.DOUBLE_DEFAULT && m_Unit == MeasureConst.UNDEFINED;
    }

    /**
     * Gets the unit of measure.
     *
     * @return the unit (int constant from MeasureConst)
     */
    public int getUnit() {
        return m_Unit;
    }

    /**
     * Sets the unit of measure.
     *
     * @param unit the unit (int constant from MeasureConst)
     */
    public void setUnit(int unit) {
        this.m_Unit = unit;
    }

    /**
     * Gets the margin value.
     *
     * @return the margin value
     */
    public double getValue() {
        return m_Value;
    }

    /**
     * Sets the margin value.
     *
     * @param value the margin value
     */
    public void setValue(double value) {
        this.m_Value = value;
    }

    /**
     * Determines whether this margin is equal to another object.
     *
     * @param obj the object to compare with
     * @return true if the other object is a Margin with the same value and unit
     */
    @Override
    public boolean equals(Object obj) {
        boolean ret = false;
        if (obj instanceof Margin) {
            Margin margin = (Margin) obj;
            ret = (this.m_Value == margin.getValue()) && (this.m_Unit == margin.getUnit());
        }
        return ret;
    }

    /**
     * Serves as a hash function for this type.
     *
     * @return the hash code
     */
    @Override
    public int hashCode() {
        return super.hashCode();
    }
}
