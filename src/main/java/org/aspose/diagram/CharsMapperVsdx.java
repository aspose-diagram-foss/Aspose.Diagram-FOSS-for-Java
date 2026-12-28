package org.aspose.diagram;

/**
 * Mapper for Char class (XML).
 */
class CharsMapperVsdx extends VsdxMapperSection {

    // Private fields
    private CharCollection m_Chars;
    private Char m_Char;
    private Diagram m_diagram;

    // Public Constructors
    CharsMapperVsdx(Node parentNode, Diagram diagram, CharCollection chars, VsdxXmlHelper xmlHelper) {
        super(parentNode, xmlHelper);
        this.m_diagram = diagram;
        this.m_Chars = chars;
    }

    // Protected methods
    @Override
    protected void readChildElements() {
        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readSectionElement(element, VsdxConst.SECTION)) {
            switch (element.getValue()) {
                case VsdxConst.ROW:
                    newChar();
                    break;
                case DGConst.CharConst.FONT:
                    loadFont();
                    break;
                case DGConst.CharConst.COLOR:
                    loadColor();
                    break;
                case DGConst.CharConst.STYLE:
                    loadStyle();
                    break;
                case DGConst.CharConst.CASE:
                    loadCase();
                    break;
                case DGConst.CharConst.POS:
                    loadPos();
                    break;
                case DGConst.CharConst.FONT_SCALE:
                    loadFontScale();
                    break;
                case DGConst.CharConst.LOCALE:
                    loadLocale();
                    break;
                case DGConst.CharConst.SIZE:
                    loadSize();
                    break;
                case DGConst.CharConst.DBL_UNDERLINE:
                    loadDblUnderline();
                    break;
                case DGConst.CharConst.OVERLINE:
                    loadOverline();
                    break;
                case DGConst.CharConst.STRIKETHRU:
                    loadStrikethru();
                    break;
                case DGConst.CharConst.HIGHLIGHT:
                    loadHighlight();
                    break;
                case DGConst.CharConst.PERPENDICULAR:
                    loadPerpendicular();
                    break;
                case DGConst.CharConst.DOUBLE_STRIKETHROUGH:
                    loadDoubleStrikethrough();
                    break;
                case DGConst.CharConst.RTL_TEXT:
                    loadRTLText();
                    break;
                case DGConst.CharConst.USE_VERTICAL:
                    loadUseVertical();
                    break;
                case DGConst.CharConst.LETTERSPACE:
                    loadLetterspace();
                    break;
                case DGConst.CharConst.COLOR_TRANS:
                    loadColorTrans();
                    break;
                case DGConst.CharConst.ASIAN_FONT:
                    loadAsianFont();
                    break;
                case DGConst.CharConst.COMPLEX_SCRIPT_FONT:
                    loadComplexScriptFont();
                    break;
                case DGConst.CharConst.LOCALIZE_FONT:
                    loadLocalizeFont();
                    break;
                case DGConst.CharConst.COMPLEX_SCRIPT_SIZE:
                    loadComplexScriptSize();
                    break;
                case DGConst.CharConst.LANG_ID:
                    loadLangID();
                    break;
                default:
                    // Unknown element – ignore
                    break;
            }
        }
    }

    // Private methods – Load

    void newChar() {
        int ix = getXmlHelperR().readAttributeInt(DGConst.IX, ShareConst.INT_DEFAULT);

        if (m_Chars.isExist(ix)) {
            m_Char = m_Chars.getChar(ix);
        } else {
            m_Char = new Char(getNode());
            m_Char.setIX(ix);
            m_Char.setDel(getXmlHelperR().readAttributeBool(DGConst.DEL, m_Char.getDel()));
            m_Chars.add(m_Char);
        }
    }

    void loadFont() {
        StrValue strFont = new StrValue("");
        loadValue(m_Char.getFont().getUfe());
        loadValue(strFont);
        Font font = null;
        if (strFont.getValue().length() > 0) {
            font = m_diagram.getFonts().getFontByName(strFont.getValue());
            if (font == null) {
                if (strFont.getValue().indexOf("Themed") == -1) {
                    font = new Font(m_diagram.getFonts().getNode());
                    font.setName(strFont.getValue());
                    font.setID(m_diagram.getFonts().add(font) + 1);
                }
            }
        }
        m_Char.getFont().setValue(font != null ? font.getID() : m_Char.getFont().getValue());
        m_Char.setFontName(strFont);
    }

    void loadColor() {
        loadValue(m_Char.getColor());
    }

    void loadStyle() {
        loadValue(m_Char.getStyle().getUfe());
        m_Char.getStyle().setValue(getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }

    void loadCase() {
        loadValue(m_Char.getCase().getUfe());
        m_Char.getCase().setValue(getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }

    void loadPos() {
        loadValue(m_Char.getPos().getUfe());
        m_Char.getPos().setValue(getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }

    void loadFontScale() {
        loadValue(m_Char.getFontScale());
    }

    void loadLocale() {
        loadValue(m_Char.getLocale());
    }

    void loadSize() {
        loadValue(m_Char.getSize());
    }

    void loadDblUnderline() {
        loadValue(m_Char.getDblUnderline());
    }

    void loadOverline() {
        loadValue(m_Char.getOverline());
    }

    void loadStrikethru() {
        loadValue(m_Char.getStrikethru());
    }

    void loadHighlight() {
        loadValue(m_Char.getHighlight());
    }

    void loadPerpendicular() {
        loadValue(m_Char.getPerpendicular());
    }

    void loadDoubleStrikethrough() {
        loadValue(m_Char.getDoubleStrikethrough());
    }

    void loadRTLText() {
        loadValue(m_Char.getRTLText());
    }

    void loadUseVertical() {
        loadValue(m_Char.getUseVertical());
    }

    void loadLetterspace() {
        loadValue(m_Char.getLetterspace());
    }

    void loadColorTrans() {
        loadValue(m_Char.getColorTrans());
    }

    void loadAsianFont() {
        loadValue(m_Char.getAsianFont().getUfe());
        StrValue strFont = new StrValue("");
        loadValue(strFont);
        if (VsdxUtils.isInt(strFont.getValue())) {
            m_Char.getAsianFont().setValue(Integer.parseInt(strFont.getValue()));
        } else {
            Font font = null;
            if (strFont.getValue().length() > 0) {
                font = m_diagram.getFonts().getFontByName(strFont.getValue());
            }
            m_Char.getAsianFont().setValue(font != null ? font.getID() : m_Char.getAsianFont().getValue());
        }
        m_Char.setAsianFontName(strFont);
    }

    void loadComplexScriptFont() {
        loadValue(m_Char.getComplexScriptFont().getUfe());
        StrValue strFont = new StrValue("");
        loadValue(strFont);
        if (VsdxUtils.isInt(strFont.getValue())) {
            m_Char.getComplexScriptFont().setValue(Integer.parseInt(strFont.getValue()));
        } else {
            Font font = null;
            if (strFont.getValue().length() > 0) {
                font = m_diagram.getFonts().getFontByName(strFont.getValue());
            }
            m_Char.getComplexScriptFont().setValue(font != null ? font.getID() : m_Char.getComplexScriptFont().getValue());
        }
        m_Char.setComplexScriptFontName(strFont);
    }

    void loadLocalizeFont() {
        loadValue(m_Char.getLocalizeFont().getUfe());
        m_Char.getLocalizeFont().setValue(getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }

    void loadComplexScriptSize() {
        loadValue(m_Char.getComplexScriptSize());
    }

    void loadLangID() {
        loadValue(m_Char.getLangID().getUfe());
        String cultureName = getXmlHelperR().readAttribute(VsdxConst.V, "");
        m_Char.getLangID().setValue(VsdxUtils.cultureNameToLangID(cultureName));
        if (m_Char.getLangID().isDefault()) {
            loadValue(m_Char.getLang().getUfe());
            m_Char.getLang().setValue(cultureName);
        }
    }

}
