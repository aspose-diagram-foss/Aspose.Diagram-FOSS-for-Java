package org.aspose.diagram;

/**
 * Specifies the beginning of a tabs properties run. The run is defined to the end of the text or until the next.
 */
public class Tp extends FormatTxt {
    // Private field
    private int m_IX;

    /**
     * Constructor
     *
     * @param IX The zero-based index of the element within its parent element.
     */
    public Tp(int IX) {
        this.m_IX = IX;
    }

    /**
     * Value property (overridden)
     *
     * @return the formatted value string
     */
    @Override
    public String getValue() {
        return DGConst.TextConst.TPIX + PalFormatter.intToStr(m_IX) + DGConst.TextConst.IXEND;
    }

    /**
     *
     * @return the index value
     */
    int getIX() {
        return m_IX;
    }
}
