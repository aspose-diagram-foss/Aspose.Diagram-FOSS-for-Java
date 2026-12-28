package org.aspose.diagram;

/**
 * For a drawing that is laid out automatically, specifies the method by which the drawing is analyzed before creating the layout and determines the type of layout.
 */
public class PlaceDepth {

    // Private fields
    private int m_Value;
    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param value PlaceDepthValue
     */
    public PlaceDepth(int value) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    boolean isDefault() {
        return this.m_Value == PlaceDepthValue.UNDEFINED && this.m_Ufe.isDefault();
    }

    /**
     * For a drawing that is laid out automatically, specifies the method by which the drawing is analyzed before creating the layout and determines the type of layout.
     *
     * @return for a drawing that is laid out automatically, specifies the method by which the drawing is analyzed before creating the layout and determines the type of layout.
     */
    public int getValue() {
        return this.m_Value;
    }

    /**
     * Sets the value.
     *
     * @param value the new value.
     */
    public void setValue(int value) {
        this.m_Value = value;
    }

    /**
     * Specifies attributes of an element.
     *
     * @return attributes of an element.
     */
    public UnitFormulaErr getUfe() {
        return this.m_Ufe;
    }

    /**
     * Are objects equal.
     *
     * @param obj the object to compare with
     * @return true if equal, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        boolean ret = false;
        if (obj instanceof PlaceDepth) {
            PlaceDepth other = (PlaceDepth) obj;
            ret = (this.m_Value == other.getValue()) && (this.m_Ufe.equals(other.getUfe()));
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
}
