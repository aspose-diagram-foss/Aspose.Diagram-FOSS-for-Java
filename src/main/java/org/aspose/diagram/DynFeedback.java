package org.aspose.diagram;

/**
 * Specifies the type of visual feedback provided to users when they drag a connector.
 * When the mouse button is released, the resulting connector shape is not affected by this setting.
 * This element does not apply to routable connectors.
 */
public class DynFeedback {

    // Private fields
    private int mValue;
    private UnitFormulaErr mUfe;

    /**
     * Constructor.
     *
     * @param value the value
     */
    public DynFeedback(int value) {
        this.mValue = value;
        this.mUfe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    /**
     * Indicates whether this instance has the default values.
     *
     * @return true if default, false otherwise
     */
    boolean isDefault() {
        return this.mValue == DynFeedbackValue.UNDEFINED && this.mUfe.isDefault();
    }

    /**
     * Gets the DynFeedbackValue.
     *
     * @return the value (int)
     */
    public int getValue() {
        return this.mValue;
    }

    /**
     * Sets the DynFeedbackValue.
     *
     * @param value the new value (int)
     */
    public void setValue(int value) {
        this.mValue = value;
    }

    /**
     * Gets the UnitFormulaErr.
     *
     * @return the UnitFormulaErr instance
     */
    public UnitFormulaErr getUfe() {
        return this.mUfe;
    }

    /**
     * Determines whether this object is equal to another.
     *
     * @param obj the object to compare with
     * @return true if equal, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        boolean ret = false;
        if (obj instanceof DynFeedback) {
            DynFeedback other = (DynFeedback) obj;
            ret = (this.mValue == other.getValue()) && (this.mUfe.equals(other.getUfe()));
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
}
