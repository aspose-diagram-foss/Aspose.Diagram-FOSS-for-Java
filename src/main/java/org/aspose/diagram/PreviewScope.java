package org.aspose.diagram;

/**
 * Specifies whether the document includes a preview, and, if so, whether the preview shows only the first page or all the pages in the document.
 */
public class PreviewScope implements Cloneable {

    // Private fields
    private int m_Value;
    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param value the preview scope value
     */
    public PreviewScope(int value) {
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    /**
     * Indicates whether this instance is the default.
     *
     * @return true if default, false otherwise
     */
    boolean isDefault() {
        return this.m_Value == PreviewScopeValue.UNDEFINED && this.m_Ufe.isDefault();
    }

    /**
     * Specifies whether the document includes a preview, and, if so, whether the preview shows only the first page or all the pages in the document.
     *
     * @return the document includes a preview, and, if so, whether the preview shows only the first page or all the pages in the document.
     */
    public int getValue() {
        return this.m_Value;
    }

    /**
     * Sets whether the document includes a preview, and, if so, whether the preview shows only the first page or all the pages in the document.
     *
     * @param value the new document includes a preview, and, if so, whether the preview shows only the first page or all the pages in the document.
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
        if (obj instanceof PreviewScope) {
            PreviewScope other = (PreviewScope) obj;
            ret = (this.m_Value == other.getValue()) && (this.m_Ufe.equals(other.getUfe()));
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

    /**
     * Creates deep copy of this instance.
     */
    @Override
    public Object clone() {
        PreviewScope copy = new PreviewScope(this.m_Value);
        copy.m_Ufe = (UnitFormulaErr) this.m_Ufe.clone();
        return copy;
    }
}
