package org.aspose.diagram;

/**
 */
class ExpChar {
    private Char m_char;
    private XmlTextWriter m_writer;

    ExpChar(Char ch, XmlTextWriter writer) {
        this.m_char = ch;
        this.m_writer = writer;
    }

    void write() {
        m_writer.writeStartElement(VsdxConst.ROW);
        if (m_char.getIX() == ShareConst.IntDefault) {
            m_char.setIX(0);
        }
        m_writer.writeAttribute(DGConst.IX, m_char.getIX());
        m_writer.writeBoolAttribute(DGConst.DEL, m_char.getDel());
        if (m_char.getDel() == BOOL.TRUE) {
            m_writer.writeEndElement();
            return;
        }
        writeFont();
        writeColor();
        writeStyle();
        writeCase();
        writePos();
        writeFontScale();
        writeSize();
        writeDblUnderline();
        writeOverline();
        writeStrikethru();
        writeHighlight();
        writePerpendicular();
        writeDoubleStrikethrough();
        writeRTLText();
        writeUseVertical();

        writeLetterspace();
        writeColorTrans();
        writeAsianFont();
        writeComplexScriptFont();
        writeLocalizeFont();
        writeComplexScriptSize();
        writeLangID();

        m_writer.writeEndElement();
    }

    void writeFont() {
        if (m_char.getFont().getValue() == 3
                && !m_char.getColor().getUfe().isDefault()
                && m_char.getFontName().getValue().length() == 0
                && m_char.getLangID().getValue() == 1033) {
            m_writer.saveValue(DGConst.CharConst.FONT, "Wingdings");
        } else {
            if (!m_char.getFont().getUfe().isDefault()) {
                m_writer.saveValue(DGConst.CharConst.FONT,
                        m_char.getFont().getUfe(),
                        m_char.getFontName().getValue());
            } else {
                m_writer.saveValue(DGConst.CharConst.FONT,
                        m_char.getFontName().getValue());
            }
        }
    }

    void writeStyle() {
        m_writer.saveValue(DGConst.CharConst.STYLE,
                m_char.getStyle().getUfe(),
                (int) m_char.getStyle().getValue());
    }

    void writeColor() {
        m_writer.saveValue(DGConst.CharConst.COLOR, m_char.getColor());
    }

    void writeCase() {
        m_writer.saveValue(DGConst.CharConst.CASE,
                m_char.getCase().getUfe(),
                (int) m_char.getCase().getValue());
    }

    void writePos() {
        m_writer.saveValue(DGConst.CharConst.POS,
                m_char.getPos().getUfe(),
                (int) m_char.getPos().getValue());
    }

    void writeFontScale() {
        m_writer.saveValue(DGConst.CharConst.FONT_SCALE, m_char.getFontScale());
    }

    void writeSize() {
        m_writer.saveValue(DGConst.CharConst.SIZE, m_char.getSize());
    }

    void writeDblUnderline() {
        m_writer.saveValue(DGConst.CharConst.DBL_UNDERLINE, m_char.getDblUnderline());
    }

    void writeOverline() {
        m_writer.saveValue(DGConst.CharConst.OVERLINE, m_char.getOverline());
    }

    void writeStrikethru() {
        m_writer.saveValue(DGConst.CharConst.STRIKETHRU, m_char.getStrikethru());
    }

    void writeHighlight() {
        if (m_char.getHighlight().getValue() == BOOL.TRUE) {
            m_writer.saveValue(DGConst.CharConst.HIGHLIGHT, m_char.getHighlight());
        }
    }

    void writePerpendicular() {
        m_writer.saveValue(DGConst.CharConst.PERPENDICULAR, m_char.getPerpendicular());
    }

    void writeDoubleStrikethrough() {
        m_writer.saveValue(DGConst.CharConst.DOUBLE_STRIKETHROUGH, m_char.getDoubleStrikethrough());
    }

    void writeRTLText() {
        if (m_char.getRTLText().getValue() == BOOL.TRUE) {
            m_writer.saveValue(DGConst.CharConst.RTL_TEXT, m_char.getRTLText());
        }
    }

    void writeUseVertical() {
        if (m_char.getUseVertical().getValue() == BOOL.TRUE) {
            m_writer.saveValue(DGConst.CharConst.USE_VERTICAL, m_char.getUseVertical());
        }
    }

    void writeLetterspace() {
        m_writer.saveValue(DGConst.CharConst.LETTERSPACE, m_char.getLetterspace());
    }

    void writeColorTrans() {
        m_writer.saveValue(DGConst.CharConst.COLOR_TRANS, m_char.getColorTrans());
    }

    void writeAsianFont() {
        m_writer.saveValue(DGConst.CharConst.ASIAN_FONT, m_char.getAsianFontName());
    }

    void writeComplexScriptFont() {
        m_writer.saveValue(DGConst.CharConst.COMPLEX_SCRIPT_FONT, m_char.getComplexScriptFontName());
    }

    void writeLocalizeFont() {
        if (m_char.getLocalizeFont().getValue() != LocalizeFontValue.LOCALIZE_FONT_ONLY_ARIAL_SYMBOL) {
            m_writer.saveValue(DGConst.CharConst.LOCALIZE_FONT,
                    m_char.getLocalizeFont().getUfe(),
                    (int) m_char.getLocalizeFont().getValue());
        }
    }

    void writeComplexScriptSize() {
        m_writer.saveValue(DGConst.CharConst.COMPLEX_SCRIPT_SIZE, m_char.getComplexScriptSize());
    }

    void writeLangID() {
        if (m_char.getLangID().isDefault() && !m_char.getLang().getValue().equals("")) {
            m_writer.saveValue(DGConst.CharConst.LANG_ID, m_char.getLang());
        } else {
            m_writer.saveValue(DGConst.CharConst.LANG_ID, m_char.getLangID());
        }
    }
}
