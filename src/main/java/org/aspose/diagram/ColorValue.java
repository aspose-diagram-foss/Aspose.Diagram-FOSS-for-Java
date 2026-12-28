package org.aspose.diagram;

/**
 * Represents color value
 */
public class ColorValue implements Cloneable {

    // Private fields
    private String m_Value;

    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param value the color value string
     * @param unit the unit of measure
     */
    public ColorValue(String value, int unit) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(unit, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    // ------------------------------------------------------------------------
    // ------------------------------------------------------------------------

    /**
     * Indicates whether this color value is the default.
     *
     * @return true if default, false otherwise
     */
    boolean isDefault() {
        return this.m_Value.equals(ShareConst.EMPTY) && this.m_Ufe.isDefault();
    }

    /**
     * Indicates whether this color value is themed.
     *
     * @return true if themed, false otherwise
     */
    boolean isThemed() {
        return this.m_Value.equals(VsdxConst.THEMED) || "THEMEVAL()".equals(this.m_Ufe.getF());
    }

    /**
     * Gets the color value.
     *
     * @return the color value string
     */
    public String getValue() {
        return this.m_Value;
    }

    /**
     * Sets the color value. If the value starts with "RGB", it is converted to a
     * hexadecimal color string.
     *
     * @param value the new color value
     */
    public void setValue(String value) {
        if (value != null && value.startsWith("RGB")) {
            this.m_Value = StyleHelper.getHexColorFromRGB(value);
        } else {
            this.m_Value = value;
        }
    }

 

    /**
     * Indicates whether the value is themed.
     *
     * @return true if the value equals the themed constant
     */
    boolean isValueThemed() {
        return this.m_Value.equals(VsdxConst.THEMED);
    }

    /**
     * Gets the UnitFormulaErr object.
     *
     * @return the UnitFormulaErr instance
     */
    public UnitFormulaErr getUfe() {
        return this.m_Ufe;
    }

    /**
     * Sets the UnitFormulaErr object.
     *
     * @param ufe the UnitFormulaErr to set
     */
    public void setUfe(UnitFormulaErr ufe) {
        this.m_Ufe = ufe;
    }

    // ------------------------------------------------------------------------
    // Overridden methods
    // ------------------------------------------------------------------------

    /**
     * Determines whether this instance is equal to another object.
     *
     * @param obj the object to compare with
     * @return true if equal, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        boolean ret = false;
        if (obj instanceof ColorValue) {
            ColorValue colorValue = (ColorValue) obj;
            ret = (this.m_Value.equals(colorValue.m_Value)) && (this.m_Ufe.equals(colorValue.m_Ufe));
        }
        return ret;
    }

    /**
     * Serves as a hash function for this type.
     *
     * @return hash code
     */
    @Override
    public int hashCode() {
        return super.hashCode();
    }

    // ------------------------------------------------------------------------
    // Cloneable implementation
    // ------------------------------------------------------------------------

    /**
     * Creates a deep copy of this instance.
     *
     * @return a cloned object
     */
    @Override
    public Object clone() {
        try {
            // shallow copy (similar to MemberwiseClone)
            ColorValue copy = (ColorValue) super.clone();
            CloneHelper.createDeepCopy(copy);
            copy.setValue(new String(this.getValue().toCharArray()));
            return copy;
        } catch (CloneNotSupportedException e) {
            // This should never happen because we implement Cloneable
            throw new AssertionError(e);
        }
    }
}
