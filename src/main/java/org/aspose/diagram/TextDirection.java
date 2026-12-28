package org.aspose.diagram;

/**
 * Specifies the direction of the characters in a text block.
 */
public class TextDirection implements Cloneable {
    private int m_Value;
    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param value the text direction value
     */
    public TextDirection(int value) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    boolean isDefault() {
        return this.m_Value == TextDirectionValue.UNDEFINED && this.m_Ufe.isDefault();
    }

    /**
     * Specifies the direction of the characters in a text block.
     *
     * @return the value
     */
    public int getValue() {
        return this.m_Value;
    }

    /**
     * Sets the direction of the characters in a text block.
     *
     * @param value the new direction of the characters in a text block.
     */
    public void setValue(int value) {
        this.m_Value = value;
    }

    /**
     * Specifies attributes of an element.
     *
     * @return the unit formula error
     */
    public UnitFormulaErr getUfe() {
        return this.m_Ufe;
    }

    /**
     * Sets the attributes of an element.
     *
     * @param ufe the new ufe.
     */
    public void setUfe(UnitFormulaErr ufe) {
        this.m_Ufe = ufe;
    }

    @Override
    public boolean equals(Object obj) {
        boolean ret = false;
        if (obj instanceof TextDirection) {
            TextDirection other = (TextDirection) obj;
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
        try {
            Object copy = super.clone();
            CloneHelper.createDeepCopy(copy);
            return copy;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }
}
