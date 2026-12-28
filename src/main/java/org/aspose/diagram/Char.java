package org.aspose.diagram;

/**
 * Contains the formatting attributes for the shape's text, such as font, color, text style, case,
 * position relative to the baseline, and point size.
 */
public class Char implements Cloneable {

    // Private fields
    private int m_Del = ShareConst.BOOL_DEFAULT;
    private int m_IX = ShareConst.INT_DEFAULT;
    private Node m_Node;
    private IntValue m_Font = new IntValue(ShareConst.INT_DEFAULT, MeasureConst.UNDEFINED);
    private StrValue m_FontName = new StrValue(ShareConst.EMPTY);
    private ColorValue m_Color = new ColorValue(ShareConst.EMPTY, MeasureConst.UNDEFINED);
    private Style m_Style = new Style(StyleValue.UNDEFINED);
    private Case m_Case = new Case(CaseValue.UNDEFINED);
    private Pos m_Pos = new Pos(PosValue.UNDEFINED);
    private DoubleValue m_FontScale = new DoubleValue(1, MeasureConst.UNDEFINED);
    private StrValue m_Locale = new StrValue(ShareConst.EMPTY);
    private DoubleValue m_Size = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_DblUnderline = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_Overline = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_Strikethru = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_Highlight = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private StrValue m_Perpendicular = new StrValue(ShareConst.EMPTY);
    private BoolValue m_DoubleStrikethrough = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_RTLText = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_UseVertical = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_Letterspace = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_ColorTrans = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private IntValue m_AsianFont = new IntValue(ShareConst.INT_DEFAULT, MeasureConst.UNDEFINED);
    private StrValue m_AsianFontName = new StrValue(ShareConst.EMPTY);
    private IntValue m_ComplexScriptFont = new IntValue(ShareConst.INT_DEFAULT, MeasureConst.UNDEFINED);
    private StrValue m_ComplexScriptFontName = new StrValue(ShareConst.EMPTY);
    private LocalizeFont m_LocalizeFont = new LocalizeFont(LocalizeFontValue.UNDEFINED);
    private DoubleValue m_ComplexScriptSize = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private IntValue m_LangID = new IntValue(ShareConst.INT_DEFAULT, MeasureConst.UNDEFINED);
    private int m_CharCount = 0;
    private StrValue m_Lang = new StrValue(ShareConst.EMPTY);

    // Constructors
    public Char() {
        this(null);
    }

    Char(Node parent) {
        m_Node = new CharNode(this, parent);
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return DGConst.CharConst.CHAR;
    }

    /**
     * Is default state of object
     */
    boolean isDefault() {
        return m_Del == ShareConst.BOOL_DEFAULT &&
               m_IX == ShareConst.INT_DEFAULT &&
               m_Font.isDefault() &&
               m_Color.isDefault() &&
               m_Style.isDefault() &&
               m_Case.isDefault() &&
               m_Pos.isDefault() &&
               (m_FontScale.getValue() == 1 && m_FontScale.getUfe().isDefault()) &&
               m_Size.isDefault() &&
               m_DblUnderline.isDefault() &&
               m_Overline.isDefault() &&
               m_Strikethru.isDefault() &&
               m_Highlight.isDefault() &&
               m_DoubleStrikethrough.isDefault() &&
               m_RTLText.isDefault() &&
               m_UseVertical.isDefault() &&
               m_Letterspace.isDefault() &&
               m_ColorTrans.isDefault() &&
               m_AsianFont.isDefault() &&
               m_ComplexScriptFont.isDefault() &&
               m_LocalizeFont.isDefault() &&
               m_ComplexScriptSize.isDefault() &&
               m_LangID.isDefault();
    }

    // Public properties
    /**
     * The zero-based index of the element within its parent element.
     *
     * @return the zero-based index of the element within its parent element.
     */
    public int getIX() {
        return m_IX;
    }

    /**
     * Sets the zero-based index of the element within its parent element.
     *
     * @param value the new zero-based index of the element within its parent element.
     */
    public void setIX(int value) {
        m_IX = value;
    }

    /**
     * A flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     *
     * @return a flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     */
    public int getDel() {
        return m_Del;
    }

    /**
     * Sets the flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     *
     * @param value the new flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     */
    public void setDel(int value) {
        m_Del = value;
    }

    /**
     * Specifies the ID number of the font used to format the text.
     *
     * @return the ID number of the font used to format the text.
     */
    public IntValue getFont() {
        return m_Font;
    }

    /**
     * Sets the ID number of the font used to format the text.
     *
     * @param value the new ID number of the font used to format the text.
     */
    public void setFont(IntValue value) {
        m_Font = value;
    }

    /**
     * It specified the font name of the font used to format the text.It is using for visio 2013
     *
     * @return it specified the font name of the font used to format the text.It is using for visio 2013.
     */
    public StrValue getFontName() {
        return m_FontName;
    }

    /**
     * Sets the font name.
     *
     * @param value the new font name.
     */
    public void setFontName(StrValue value) {
        m_FontName = value;
    }

    /**
     * When contained in a Char element, the Color element.
     *
     * @return when contained in a Char element, the Color element.
     */
    public ColorValue getColor() {
        return m_Color;
    }

    /**
     * Sets the color.
     *
     * @param value the new color.
     */
    public void setColor(ColorValue value) {
        m_Color = value;
    }

    /**
     * Specifies the character formatting applied to a range of text in the shape's text block.
     *
     * @return the character formatting applied to a range of text in the shape's text block.
     */
    public Style getStyle() {
        return m_Style;
    }

    /**
     * Sets the character formatting applied to a range of text in the shape's text block.
     *
     * @param value the new character formatting applied to a range of text in the shape's text block.
     */
    public void setStyle(Style value) {
        m_Style = value;
    }

    /**
     * Determines the case of a shape's text.
     *
     * @return the case of a shape's text.
     */
    public Case getCase() {
        return m_Case;
    }

    /**
     * Sets the case of a shape's text.
     *
     * @param value the new case of a shape's text.
     */
    public void setCase(Case value) {
        m_Case = value;
    }

    /**
     * Specifies the position of the shape's text relative to the baseline.
     *
     * @return the position of the shape's text relative to the baseline.
     */
    public Pos getPos() {
        return m_Pos;
    }

    /**
     * Sets the position of the shape's text relative to the baseline.
     *
     * @param value the new position of the shape's text relative to the baseline.
     */
    public void setPos(Pos value) {
        m_Pos = value;
    }

    /**
     * Specifies the font width.
     *
     * @return the font width.
     */
    public DoubleValue getFontScale() {
        return m_FontScale;
    }

    /**
     * Sets the font width.
     *
     * @param value the new font width.
     */
    public void setFontScale(DoubleValue value) {
        m_FontScale = value;
    }

    /**
     * It specified the locale of the text run for spell-checking purposes.
     *
     * @return it specified the locale of the text run for spell-checking purposes.
     */
    public StrValue getLocale() {
        return m_Locale;
    }

    /**
     * Sets the locale.
     *
     * @param value the new locale.
     */
    public void setLocale(StrValue value) {
        m_Locale = value;
    }

    /**
     * Specifies the size of the text in the shape's text block.
     *
     * @return the size of the text in the shape's text block.
     */
    public DoubleValue getSize() {
        return m_Size;
    }

    /**
     * Sets the size of the text in the shape's text block.
     *
     * @param value the new size of the text in the shape's text block.
     */
    public void setSize(DoubleValue value) {
        m_Size = value;
    }

    /**
     * Specifies whether the range of text has a double underline below it.
     *
     * @return the range of text has a double underline below it.
     */
    public BoolValue getDblUnderline() {
        return m_DblUnderline;
    }

    /**
     * Sets whether the range of text has a double underline below it.
     *
     * @param value the new range of text has a double underline below it.
     */
    public void setDblUnderline(BoolValue value) {
        m_DblUnderline = value;
    }

    /**
     * Specifies whether the text has a line above it.
     *
     * @return the text has a line above it.
     */
    public BoolValue getOverline() {
        return m_Overline;
    }

    /**
     * Sets whether the text has a line above it.
     *
     * @param value the new text has a line above it.
     */
    public void setOverline(BoolValue value) {
        m_Overline = value;
    }

    /**
     * It specified highlight.
     *
     * @return it specified highlight.
     */
    public BoolValue getHighlight() {
        return m_Highlight;
    }

    /**
     * Sets the highlight.
     *
     * @param value the new highlight.
     */
    public void setHighlight(BoolValue value) {
        m_Highlight = value;
    }

    /**
     * It specified whether a text field appears perpendicular to the other text in a text block.
     *
     * @return it specified whether a text field appears perpendicular to the other text in a text block.
     */
    public StrValue getPerpendicular() {
        return m_Perpendicular;
    }

    /**
     * Sets the perpendicular.
     *
     * @param value the new perpendicular.
     */
    public void setPerpendicular(StrValue value) {
        m_Perpendicular = value;
    }

    /**
     * Specifies whether the text is formatted as strikethrough.
     *
     * @return the text is formatted as strikethrough.
     */
    public BoolValue getStrikethru() {
        return m_Strikethru;
    }

    /**
     * Sets whether the text is formatted as strikethrough.
     *
     * @param value the new text is formatted as strikethrough.
     */
    public void setStrikethru(BoolValue value) {
        m_Strikethru = value;
    }

    /**
     * Determines whether text is formatted as double strikethrough.
     *
     * @return text is formatted as double strikethrough.
     */
    public BoolValue getDoubleStrikethrough() {
        return m_DoubleStrikethrough;
    }

    /**
     * Sets whether text is formatted as double strikethrough.
     *
     * @param value the new double strikethrough.
     */
    public void setDoubleStrikethrough(BoolValue value) {
        m_DoubleStrikethrough = value;
    }

    /**
     * Determines if the text direction of the current character run is left to right or right to left.
     *
     * @return if the text direction of the current character run is left to right or right to left.
     */
    public BoolValue getRTLText() {
        return m_RTLText;
    }

    /**
     * Sets the if the text direction of the current character run is left to right or right to left.
     *
     * @param value the new rtl text.
     */
    public void setRTLText(BoolValue value) {
        m_RTLText = value;
    }

    /**
     * Determines whether the character run is vertical or horizontal.
     *
     * @return the character run is vertical or horizontal.
     */
    public BoolValue getUseVertical() {
        return m_UseVertical;
    }

    /**
     * Sets whether the character run is vertical or horizontal.
     *
     * @param value the new character run is vertical or horizontal.
     */
    public void setUseVertical(BoolValue value) {
        m_UseVertical = value;
    }

    /**
     * Specifies the amount of space between two or more characters. Space can be added or subtracted in 1/20th point increments.
     *
     * @return the amount of space between two or more characters. Space can be added or subtracted in 1/20th point increments.
     */
    public DoubleValue getLetterspace() {
        return m_Letterspace;
    }

    /**
     * Sets the amount of space between two or more characters. Space can be added or subtracted in 1/20th point increments.
     *
     * @param value the new amount of space between two or more characters. Space can be added or subtracted in 1/20th point increments.
     */
    public void setLetterspace(DoubleValue value) {
        m_Letterspace = value;
    }

    /**
     * Determines the degree of transparency for a layer or shape's text color, from 0 (completely opaque) to 1 (completely transparent).
     *
     * @return the degree of transparency for a layer or shape's text color, from 0 (completely opaque) to 1 (completely transparent).
     */
    public DoubleValue getColorTrans() {
        return m_ColorTrans;
    }

    /**
     * Sets the degree of transparency for a layer or shape's text color, from 0 (completely opaque) to 1 (completely transparent).
     *
     * @param value the new degree of transparency for a layer or shape's text color, from 0 (completely opaque) to 1 (completely transparent).
     */
    public void setColorTrans(DoubleValue value) {
        m_ColorTrans = value;
    }

    /**
     * Specifies the ID number of the font used to format text containing Asian characters.
     *
     * @return the ID number of the font used to format text containing Asian characters.
     */
    public IntValue getAsianFont() {
        return m_AsianFont;
    }

    /**
     * Sets the ID number of the font used to format text containing Asian characters.
     *
     * @param value the new ID number of the font used to format text containing Asian characters.
     */
    public void setAsianFont(IntValue value) {
        m_AsianFont = value;
    }

    /**
     * It specified the asian font name of the font used to format the text.It is using for visio 2013.
     *
     * @return it specified the asian font name of the font used to format the text.It is using for visio 2013.
     */
    public StrValue getAsianFontName() {
        return m_AsianFontName;
    }

    /**
     * Sets the asian font name.
     *
     * @param value the new asian font name.
     */
    public void setAsianFontName(StrValue value) {
        m_AsianFontName = value;
    }

    /**
     * Specifies whether the shape text should be localized (converted into another language).
     *
     * @return the shape text should be localized (converted into another language).
     */
    public LocalizeFont getLocalizeFont() {
        return m_LocalizeFont;
    }

    /**
     * Sets whether the shape text should be localized (converted into another language).
     *
     * @param value the new shape text should be localized (converted into another language).
     */
    public void setLocalizeFont(LocalizeFont value) {
        m_LocalizeFont = value;
    }

    /**
     * The size of the font used to format text composed of complex script characters. Complex scripts are languages whose characters require ligation or shaping, such as the right-to-left languages (Arabic, Farsi, Hebrew, and Urdu) and several South Asian languages.
     *
     * @return the size of the font used to format text composed of complex script characters. Complex scripts are languages whose characters require ligation or shaping, such as the right-to-left languages (Arabic, Farsi, Hebrew, and Urdu) and several South Asian languages.
     */
    public DoubleValue getComplexScriptSize() {
        return m_ComplexScriptSize;
    }

    /**
     * Sets the size of the font used to format text composed of complex script characters. Complex scripts are languages whose characters require ligation or shaping, such as the right-to-left languages (Arabic, Farsi, Hebrew, and Urdu) and several South Asian languages.
     *
     * @param value the new size of the font used to format text composed of complex script characters. Complex scripts are languages whose characters require ligation or shaping, such as the right-to-left languages (Arabic, Farsi, Hebrew, and Urdu) and several South Asian languages.
     */
    public void setComplexScriptSize(DoubleValue value) {
        m_ComplexScriptSize = value;
    }

    /**
     * Contains the number of the font used to format text composed of complex script characters. Complex scripts are languages whose characters require ligation or shaping, such as the right-to-left languages (Arabic, Farsi, Hebrew, and Urdu) and several South Asian languages.
     *
     * @return the number of the font used to format text composed of complex script characters. Complex scripts are languages whose characters require ligation or shaping, such as the right-to-left languages (Arabic, Farsi, Hebrew, and Urdu) and several South Asian languages.
     */
    public IntValue getComplexScriptFont() {
        return m_ComplexScriptFont;
    }

    /**
     * Sets the number of the font used to format text composed of complex script characters. Complex scripts are languages whose characters require ligation or shaping, such as the right-to-left languages (Arabic, Farsi, Hebrew, and Urdu) and several South Asian languages.
     *
     * @param value the new number of the font used to format text composed of complex script characters. Complex scripts are languages whose characters require ligation or shaping, such as the right-to-left languages (Arabic, Farsi, Hebrew, and Urdu) and several South Asian languages.
     */
    public void setComplexScriptFont(IntValue value) {
        m_ComplexScriptFont = value;
    }

    /**
     * It specified the ComplexScript font name of the font used to format the text.It is using for visio 2013
     *
     * @return it specified the ComplexScript font name of the font used to format the text.It is using for visio 2013.
     */
    public StrValue getComplexScriptFontName() {
        return m_ComplexScriptFontName;
    }

    /**
     * Sets the complex script font name.
     *
     * @param value the new complex script font name.
     */
    public void setComplexScriptFontName(StrValue value) {
        m_ComplexScriptFontName = value;
    }

    /**
     * Indicates the locale ID (LCID) of the language in which the cell formula, text, custom property, or comment was entered. For a list of languages supported by Microsoft Office applications and their corresponding language IDs, see the DocLangID element.
     *
     * @return the locale ID (LCID) of the language in which the cell formula, text, custom property, or comment was entered. For a list of languages supported by Microsoft Office applications and their corresponding language IDs, see the DocLangID element.
     */
    public IntValue getLangID() {
        return m_LangID;
    }

    /**
     * Sets the locale ID (LCID) of the language in which the cell formula, text, custom property, or comment was entered. For a list of languages supported by Microsoft Office applications and their corresponding language IDs, see the DocLangID element.
     *
     * @param value the new locale ID (LCID) of the language in which the cell formula, text, custom property, or comment was entered. For a list of languages supported by Microsoft Office applications and their corresponding language IDs, see the DocLangID element.
     */
    public void setLangID(IntValue value) {
        m_LangID = value;
    }

    int getCharCount() {
        return m_CharCount;
    }

    void setCharCount(int value) {
        m_CharCount = value;
    }

    /**
     * lang id name
     */
    StrValue getLang() {
        return m_Lang;
    }

    void setLang(StrValue value) {
        m_Lang = value;
    }

    // Read‑only boolean helpers
    /**
     * Indicating whether the font is double underline.
     *
     * @return indicating whether the font is double underline.
     */
    public boolean isDoubleUnderline() {
        return this.getDblUnderline().getValue() == BOOL.TRUE;
    }

    /**
     * Indicating whether the font is subscript.
     *
     * @return indicating whether the font is subscript.
     */
    public boolean isSubscript() {
        return this.getPos().getValue() == PosValue.SUBSCRIPT;
    }

    /**
     * Indicating whether the font is superscript.
     *
     * @return indicating whether the font is superscript.
     */
    public boolean isSuperscript() {
        return this.getPos().getValue() == PosValue.SUPERSCRIPT;
    }

    /**
     * Indicating whether the font is strikethrough.
     *
     * @return indicating whether the font is strikethrough.
     */
    public boolean isStrikethrough() {
        return this.getStrikethru().getValue() == BOOL.TRUE;
    }

    /**
     * Indicating whether the font is doubleStrikethrough.
     *
     * @return indicating whether the font is doubleStrikethrough.
     */
    public boolean isDoubleStrikethrough() {
        return this.getDoubleStrikethrough().getValue() == BOOL.TRUE;
    }

    /**
     * Indicating whether the font is underline.
     *
     * @return indicating whether the font is underline.
     */
    public boolean isUnderline() {
        return (this.getStyle().getValue() & StyleValue.UNDERLINE) != 0;
    }

    /**
     * Indicating whether the font is italic.
     *
     * @return indicating whether the font is italic.
     */
    public boolean isItalic() {
        return (this.getStyle().getValue() & StyleValue.ITALIC) != 0;
    }

    /**
     * Indicating whether the font is bold.
     *
     * @return indicating whether the font is bold.
     */
    public boolean isBold() {
        return (this.getStyle().getValue() & StyleValue.BOLD) != 0;
    }

    // Clone implementation
    /**
     * Creates deep copy of this instance.
     */
    @Override
    public Object clone() {
        try {
            Char copy = (Char) super.clone();
            CloneHelper.createDeepCopy(copy);
            return copy;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    // Nested class
    static class CharNode extends Node {
        private Char m_obj;

        CharNode(Char obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        CharNode(Char obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }

        @Override
        protected String getInternalPath() {
            return super.getInternalPath() + String.format(ShareConst.INDEX, m_obj.getIX());
        }
    }
}
