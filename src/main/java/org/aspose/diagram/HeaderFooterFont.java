package org.aspose.diagram;

/**
 * Specifies the font used for the header and footer text.
 */
public class HeaderFooterFont {

    // Private fields
    private int m_Height = ShareConst.INT_DEFAULT;
    private int m_Width = ShareConst.INT_DEFAULT;
    private int m_Escapement = ShareConst.INT_DEFAULT;
    private int m_Orientation = ShareConst.INT_DEFAULT;
    private int m_Weight = ShareConst.INT_DEFAULT;
    private int m_Italic = ShareConst.BOOL_DEFAULT;
    private int m_Underline = ShareConst.BOOL_DEFAULT;
    private int m_StrikeOut = ShareConst.BOOL_DEFAULT;
    private long m_CharSet = ShareConst.UINT_DEFAUL;
    private long m_OutPrecision = ShareConst.UINT_DEFAUL;
    private long m_ClipPrecision = ShareConst.UINT_DEFAUL;
    private long m_Quality = ShareConst.UINT_DEFAUL;
    private long m_PitchAndFamily = ShareConst.UINT_DEFAUL;
    private String m_FaceName = ShareConst.EMPTY;
    private Node m_Node;

    HeaderFooterFont(Node parent) {
        m_Node = new HeaderFooterFontNode(this, parent);
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return HeaderFooterConst.HEADER_FOOTER_FONT;
    }

    boolean isDefault() {
        return m_Height == ShareConst.INT_DEFAULT &&
               m_Width == ShareConst.INT_DEFAULT &&
               m_Escapement == ShareConst.INT_DEFAULT &&
               m_Orientation == ShareConst.INT_DEFAULT &&
               m_Weight == ShareConst.INT_DEFAULT &&
               m_Italic == ShareConst.BOOL_DEFAULT &&
               m_Underline == ShareConst.BOOL_DEFAULT &&
               m_StrikeOut == ShareConst.BOOL_DEFAULT &&
               m_CharSet == ShareConst.UINT_DEFAUL &&
               m_OutPrecision == ShareConst.UINT_DEFAUL &&
               m_ClipPrecision == ShareConst.UINT_DEFAUL &&
               m_Quality == ShareConst.UINT_DEFAUL &&
               m_PitchAndFamily == ShareConst.UINT_DEFAUL &&
               (m_FaceName == null ? ShareConst.EMPTY == null : m_FaceName.equals(ShareConst.EMPTY));
    }

    /**
     * Specifies the height of the font. Equivalent to the GDI LOGFONT lfHeight field.
     *
     * @return the height of the font. Equivalent to the GDI LOGFONT lfHeight field.
     */
    public int getHeight() {
        return m_Height;
    }

    /**
     * Sets the height of the font. Equivalent to the GDI LOGFONT lfHeight field.
     *
     * @param value the new height of the font. Equivalent to the GDI LOGFONT lfHeight field.
     */
    public void setHeight(int value) {
        m_Height = value;
    }

    /**
     * Specifies the width of the font. Equivalent to the GDI LOGFONT lfWidth field.
     *
     * @return the width of the font. Equivalent to the GDI LOGFONT lfWidth field.
     */
    public int getWidth() {
        return m_Width;
    }

    /**
     * Sets the width of the font. Equivalent to the GDI LOGFONT lfWidth field.
     *
     * @param value the new width of the font. Equivalent to the GDI LOGFONT lfWidth field.
     */
    public void setWidth(int value) {
        m_Width = value;
    }

    /**
     * Specifies the escapement attribute of the font. Equivalent to the GDI LOGFONT lfEscapement field.
     *
     * @return the escapement attribute of the font. Equivalent to the GDI LOGFONT lfEscapement field.
     */
    public int getEscapement() {
        return m_Escapement;
    }

    /**
     * Sets the escapement attribute of the font. Equivalent to the GDI LOGFONT lfEscapement field.
     *
     * @param value the new escapement attribute of the font. Equivalent to the GDI LOGFONT lfEscapement field.
     */
    public void setEscapement(int value) {
        m_Escapement = value;
    }

    /**
     * Specifies the orientation of the font. Equivalent to the GDI LOGFONT lfOrientation field.
     *
     * @return the orientation of the font. Equivalent to the GDI LOGFONT lfOrientation field.
     */
    public int getOrientation() {
        return m_Orientation;
    }

    /**
     * Sets the orientation of the font. Equivalent to the GDI LOGFONT lfOrientation field.
     *
     * @param value the new orientation of the font. Equivalent to the GDI LOGFONT lfOrientation field.
     */
    public void setOrientation(int value) {
        m_Orientation = value;
    }

    /**
     * Specifies the weight of the font. Equivalent to the GDI LOGFONT lfWeight field.
     *
     * @return the weight of the font. Equivalent to the GDI LOGFONT lfWeight field.
     */
    public int getWeight() {
        return m_Weight;
    }

    /**
     * Sets the weight of the font. Equivalent to the GDI LOGFONT lfWeight field.
     *
     * @param value the new weight of the font. Equivalent to the GDI LOGFONT lfWeight field.
     */
    public void setWeight(int value) {
        m_Weight = value;
    }

    /**
     * Specifies the weight of the font. Equivalent to the GDI LOGFONT lfWeight field.
     *
     * @return the weight of the font. Equivalent to the GDI LOGFONT lfWeight field.
     */
    public int getItalic() {
        return m_Italic;
    }

    /**
     * Sets the weight of the font. Equivalent to the GDI LOGFONT lfWeight field.
     *
     * @param value the new weight of the font. Equivalent to the GDI LOGFONT lfWeight field.
     */
    public void setItalic(int value) {
        m_Italic = value;
    }

    /**
     * Specifies whether the font is underlined. Equivalent to the GDI LOGFONT lfUnderline field.
     *
     * @return the font is underlined. Equivalent to the GDI LOGFONT lfUnderline field.
     */
    public int getUnderline() {
        return m_Underline;
    }

    /**
     * Sets whether the font is underlined. Equivalent to the GDI LOGFONT lfUnderline field.
     *
     * @param value the new font is underlined. Equivalent to the GDI LOGFONT lfUnderline field.
     */
    public void setUnderline(int value) {
        m_Underline = value;
    }

    /**
     * Specifies whether the font is a strikeout font. Equivalent to the GDI LOGFONT lfStrikeOut field.
     *
     * @return the font is a strikeout font. Equivalent to the GDI LOGFONT lfStrikeOut field.
     */
    public int getStrikeOut() {
        return m_StrikeOut;
    }

    /**
     * Sets whether the font is a strikeout font. Equivalent to the GDI LOGFONT lfStrikeOut field.
     *
     * @param value the new font is a strikeout font. Equivalent to the GDI LOGFONT lfStrikeOut field.
     */
    public void setStrikeOut(int value) {
        m_StrikeOut = value;
    }

    /**
     * Specifies the character set of the font. Equivalent to the GDI LOGFONT lfCharSet field.
     *
     * @return the character set of the font. Equivalent to the GDI LOGFONT lfCharSet field.
     */
    public long getCharSet() {
        return m_CharSet;
    }

    /**
     * Sets the character set of the font. Equivalent to the GDI LOGFONT lfCharSet field.
     *
     * @param value the new character set of the font. Equivalent to the GDI LOGFONT lfCharSet field.
     */
    public void setCharSet(long value) {
        m_CharSet = value;
    }

    /**
     * Specifies the output precision attribute of the font. Equivalent to the GDI LOGFONT lfOutPrecision field.
     *
     * @return the output precision attribute of the font. Equivalent to the GDI LOGFONT lfOutPrecision field.
     */
    public long getOutPrecision() {
        return m_OutPrecision;
    }

    /**
     * Sets the output precision attribute of the font. Equivalent to the GDI LOGFONT lfOutPrecision field.
     *
     * @param value the new output precision attribute of the font. Equivalent to the GDI LOGFONT lfOutPrecision field.
     */
    public void setOutPrecision(long value) {
        m_OutPrecision = value;
    }

    /**
     * Specifies the clipping precision of the font. Equivalent to the GDI LOGFONT lfClipPrecision field.
     *
     * @return the clipping precision of the font. Equivalent to the GDI LOGFONT lfClipPrecision field.
     */
    public long getClipPrecision() {
        return m_ClipPrecision;
    }

    /**
     * Sets the clipping precision of the font. Equivalent to the GDI LOGFONT lfClipPrecision field.
     *
     * @param value the new clipping precision of the font. Equivalent to the GDI LOGFONT lfClipPrecision field.
     */
    public void setClipPrecision(long value) {
        m_ClipPrecision = value;
    }

    /**
     * Specifies the output quality of the font. Equivalent to the GDI LOGFONT lfQuality field.
     *
     * @return the output quality of the font. Equivalent to the GDI LOGFONT lfQuality field.
     */
    public long getQuality() {
        return m_Quality;
    }

    /**
     * Sets the output quality of the font. Equivalent to the GDI LOGFONT lfQuality field.
     *
     * @param value the new output quality of the font. Equivalent to the GDI LOGFONT lfQuality field.
     */
    public void setQuality(long value) {
        m_Quality = value;
    }

    /**
     * Specifies the pitch and family of the font. Equivalent to the GDI LOGFONT lfPitchAndFamily field.
     *
     * @return the pitch and family of the font. Equivalent to the GDI LOGFONT lfPitchAndFamily field.
     */
    public long getPitchAndFamily() {
        return m_PitchAndFamily;
    }

    /**
     * Sets the pitch and family of the font. Equivalent to the GDI LOGFONT lfPitchAndFamily field.
     *
     * @param value the new pitch and family of the font. Equivalent to the GDI LOGFONT lfPitchAndFamily field.
     */
    public void setPitchAndFamily(long value) {
        m_PitchAndFamily = value;
    }

    /**
     * Specifies the type face name attribute of the font. Equivalent to the GDI LOGFONT lfFaceName field.
     *
     * @return the type face name attribute of the font. Equivalent to the GDI LOGFONT lfFaceName field.
     */
    public String getFaceName() {
        return m_FaceName;
    }

    /**
     * Sets the type face name attribute of the font. Equivalent to the GDI LOGFONT lfFaceName field.
     *
     * @param value the new type face name attribute of the font. Equivalent to the GDI LOGFONT lfFaceName field.
     */
    public void setFaceName(String value) {
        m_FaceName = value;
    }

    /**
     */
    static class HeaderFooterFontNode extends Node {
        private HeaderFooterFont m_obj;

        HeaderFooterFontNode(HeaderFooterFont obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        HeaderFooterFontNode(HeaderFooterFont obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }
    }
}
