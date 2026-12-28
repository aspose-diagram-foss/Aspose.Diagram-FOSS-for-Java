package org.aspose.diagram;

/**
 * Specifies the beginning of a paragraph properties run. The run is defined to the end of the text or until the next.
 */
public class Pp extends FormatTxt {
    // Private field
    private int m_IX;

    /**
     * Constructor
     *
     * @param IX The index of the Para element that specifies the formatting applied to this run.
     */
    public Pp(int IX) {
        this.m_IX = IX;
    }

    /**
     * Value
     *
     * @return the formatted string representing this paragraph property run.
     */
    @Override
    public String getValue() {
        return DGConst.TextConst.PPIX + PalFormatter.intToStr(m_IX) + DGConst.TextConst.IXEND;
    }

    int getIX() {
        return m_IX;
    }
}
