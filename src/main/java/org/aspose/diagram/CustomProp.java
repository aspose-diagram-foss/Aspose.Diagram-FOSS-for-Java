package org.aspose.diagram;

/**
 * CustomProp structure.
 */
public class CustomProp {
    // Private fields
    private String m_Name;
    private int m_PropType;
    private CustomValue m_CustomValue = new CustomValue();

    /**
     * The name of the custom property.
     *
     * @return the name of the custom property.
     */
    public String getName() {
        return m_Name;
    }

    /**
     * Sets the name of the custom property.
     *
     * @param value the new name of the custom property.
     */
    public void setName(String value) {
        this.m_Name = value;
    }

    /**
     * The data type of the custom property.
     *
     * @return the data type of the custom property.
     */
    public int getPropType() {
        return m_PropType;
    }

    /**
     * Sets the data type of the custom property.
     *
     * @param value the new data type of the custom property.
     */
    public void setPropType(int value) {
        this.m_PropType = value;
    }

    /**
     * Value of property.
     *
     * @return value of property.
     */
    public CustomValue getCustomValue() {
        return m_CustomValue;
    }

    /**
     * Sets the custom value.
     *
     * @param value the new custom value.
     */
    public void setCustomValue(CustomValue value) {
        this.m_CustomValue = value;
    }
}
