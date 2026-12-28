package org.aspose.diagram;

/**
 * Determines whether the page is printed in portrait or landscape orientation.
 */
public class PrintPageOrientation implements Cloneable {

    // Private fields
    private int m_Value;
    private PrintProps m_pp;
    private UnitFormulaErr m_Ufe;

    /**
     * Constructor.
     *
     * @param pp    the PrintProps instance
     * @param value the orientation value
     */
    public PrintPageOrientation(PrintProps pp, int value) {
        this.m_pp = pp;
        this.m_Value = value;
        this.m_Ufe = new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY);
    }

    /**
     * Indicates whether this instance has the default value.
     *
     * @return true if default, false otherwise
     */
    boolean isDefault() {
        return this.m_Value == PrintPageOrientationValue.UNDEFINED && this.m_Ufe.isDefault();
    }

    /**
     * Sets the orientation value directly.
     *
     * @param value the orientation value
     */
    void setPrintPageOrientationValue(int value) {
        this.m_Value = value;
    }

    /**
     * Determines whether the page is printed in portrait or landscape orientation.
     *
     * @return the page is printed in portrait or landscape orientation.
     */
    public int getValue() {
        return this.m_Value;
    }

    /**
     * Sets the orientation value and updates page dimensions if necessary.
     *
     * @param value the orientation value
     */
    public void setValue(int value) {
        this.m_Value = value;
        if (this.m_pp.getNode() != null && this.m_pp.getNode().getParent() != null
                && this.m_pp.getNode().getParent() instanceof PageSheet.PageSheetNode) {
            PageSheet ps = (PageSheet) ((PageSheet.PageSheetNode) this.m_pp.getNode().getParent()).getObj();
            double psWidth = ps.getPageProps().getPageWidth().getValue();
            double psHeight = ps.getPageProps().getPageHeight().getValue();
            if ((this.m_Value == PrintPageOrientationValue.LANDSCAPE && psHeight > psWidth)
                    || (this.m_Value == PrintPageOrientationValue.PORTRAIT && psHeight < psWidth)) {
                ps.getPageProps().getPageWidth().setValue(psHeight);
                ps.getPageProps().getPageHeight().setValue(psWidth);
            }
        }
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
        if (obj instanceof PrintPageOrientation) {
            PrintPageOrientation other = (PrintPageOrientation) obj;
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
        PrintPageOrientation copy = new PrintPageOrientation(this.m_pp, this.m_Value);
        copy.m_Ufe = (UnitFormulaErr) this.m_Ufe.clone();
        return copy;
    }
}
