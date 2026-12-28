package org.aspose.diagram;

/**
 * Indicates a text-field insertion point for the corresponding Field element.
 */
public class Fld extends FormatTxt {
    private int m_IX;
    private Shape m_shape;

    /**
     * Constructor.
     *
     * @param IX    The zero-based index of the element Field within its parent element Shape.
     * @param shape Shape.
     */
    public Fld(int IX, Shape shape) {
        this.m_IX = IX;
        this.m_shape = shape;
    }

    /**
     * Gets the value of the field insertion point.
     *
     * @return the formatted string representing the field.
     */
    @Override
    public String getValue() {
        String ret = "";
        if (m_IX < m_shape.getFields().size()) {
            Field f = m_shape.getFields().get(m_IX);
            String val = replaceTechChars(f.getValue().getVal());
            // Build the field string using constants from DGConst.TextConst
            ret = DGConst.TextConst.FLDIX
                    + PalFormatter.intToStr(m_IX)
                    + DGConst.TextConst.FLDIXEND
                    + val
                    + DGConst.TextConst.FLDEND;
        } else if (m_shape.getMasterShape() != null) { // net51443
            if (m_shape.getFields().size() == 0 && m_IX < m_shape.getMasterShape().getFields().size()) {
                Field f = m_shape.getMasterShape().getFields().get(m_IX);
                String val = replaceTechChars(f.getValue().getVal());
                ret = DGConst.TextConst.FLDIX
                        + PalFormatter.intToStr(m_IX)
                        + DGConst.TextConst.FLDIXEND
                        + val
                        + DGConst.TextConst.FLDEND;
            }
        }
        return ret;
    }

    /**
     * Gets the zero‑based index of this field within its parent shape.
     *
     * @return the index.
     */
    int getIX() {
        return m_IX;
    }
}
