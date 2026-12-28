package org.aspose.diagram;

/**
 * Marks the beginning of a character properties run that is formatted according to the corresponding Char element.
 * The run is defined to the end of the text or until the next.
 */
public class Cp extends FormatTxt {
    private int m_IX;

    /**
     * Constructor
     *
     * @param IX The Char element index that this property run represents.
     */
    public Cp(int IX) {
        this.m_IX = IX;
    }

    /**
     * Value
     *
     * @return value.
     */
    @Override
    public String getValue() {
        return DGConst.TextConst.CPIX + PalFormatter.intToStr(m_IX) + DGConst.TextConst.IXEND;
    }

    int getIX() {
        return m_IX;
    }
}
