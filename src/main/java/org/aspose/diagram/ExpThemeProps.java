package org.aspose.diagram;

class ExpThemeProps {
    private ThemeProps m_ThemeProps;
    private XmlTextWriter m_writer;

    ExpThemeProps(ThemeProps ts, XmlTextWriter writer) {
        this.m_ThemeProps = ts;
        this.m_writer = writer;
    }

    void write() {
        writeThemeIndex();
        writeColorSchemeIndex();
        writeConnectorSchemeIndex();
        writeEffectSchemeIndex();
        writeFontSchemeIndex();
        writeQuickStyleLineColor();
        writeQuickStyleFillColor();
        writeQuickStyleShadowColor();
        writeQuickStyleFontColor();
        writeQuickStyleLineMatrix();
        writeQuickStyleFillMatrix();
        writeQuickStyleEffectsMatrix();
        writeQuickStyleFontMatrix();
        writeQuickStyleType();
        writeQuickStyleVariation();
        writeVariationColorIndex();
        writeVariationStyleIndex();

        writeSketchSeed();
        writeSketchAmount();
        writeSketchEnabled();
        writeSketchLineWeight();
        writeSketchLineChange();
        writeSketchFillChange();
    }

    void writeThemeIndex() {
        m_writer.saveValue(VsdxConst.ThemeProps.THEME_INDEX, m_ThemeProps.getThemeIndex());
    }

    void writeColorSchemeIndex() {
        m_writer.saveValue(VsdxConst.ThemeProps.COLOR_SCHEME_INDEX, m_ThemeProps.getColorSchemeIndex());
    }

    void writeConnectorSchemeIndex() {
        m_writer.saveValue(VsdxConst.ThemeProps.CONNECTOR_SCHEME_INDEX, m_ThemeProps.getConnectorSchemeIndex());
    }

    void writeEffectSchemeIndex() {
        m_writer.saveValue(VsdxConst.ThemeProps.EFFECT_SCHEME_INDEX, m_ThemeProps.getEffectSchemeIndex());
    }

    void writeFontSchemeIndex() {
        m_writer.saveValue(VsdxConst.ThemeProps.FONT_SCHEME_INDEX, m_ThemeProps.getFontSchemeIndex());
    }

    void writeQuickStyleLineColor() {
        m_writer.saveValue(VsdxConst.ThemeProps.QUICK_STYLE_LINE_COLOR, m_ThemeProps.getQuickStyleLineColor());
    }

    void writeQuickStyleFillColor() {
        m_writer.saveValue(VsdxConst.ThemeProps.QUICK_STYLE_FILL_COLOR, m_ThemeProps.getQuickStyleFillColor());
    }

    void writeQuickStyleShadowColor() {
        m_writer.saveValue(VsdxConst.ThemeProps.QUICK_STYLE_SHADOW_COLOR, m_ThemeProps.getQuickStyleShadowColor());
    }

    void writeQuickStyleFontColor() {
        m_writer.saveValue(VsdxConst.ThemeProps.QUICK_STYLE_FONT_COLOR, m_ThemeProps.getQuickStyleFontColor());
    }

    void writeQuickStyleLineMatrix() {
        m_writer.saveValue(VsdxConst.ThemeProps.QUICK_STYLE_LINE_MATRIX, m_ThemeProps.getQuickStyleLineMatrix());
    }

    void writeQuickStyleFillMatrix() {
        m_writer.saveValue(VsdxConst.ThemeProps.QUICK_STYLE_FILL_MATRIX, m_ThemeProps.getQuickStyleFillMatrix());
    }

    void writeQuickStyleEffectsMatrix() {
        m_writer.saveValue(VsdxConst.ThemeProps.QUICK_STYLE_EFFECTS_MATRIX, m_ThemeProps.getQuickStyleEffectsMatrix());
    }

    void writeQuickStyleFontMatrix() {
        m_writer.saveValue(VsdxConst.ThemeProps.QUICK_STYLE_FONT_MATRIX, m_ThemeProps.getQuickStyleFontMatrix());
    }

    void writeQuickStyleType() {
        m_writer.saveValue(VsdxConst.ThemeProps.QUICK_STYLE_TYPE, m_ThemeProps.getQuickStyleType());
    }

    void writeQuickStyleVariation() {
        m_writer.saveValue(VsdxConst.ThemeProps.QUICK_STYLE_VARIATION, m_ThemeProps.getQuickStyleVariation());
    }

    void writeVariationColorIndex() {
        m_writer.saveValue(VsdxConst.ThemeProps.VARIATION_COLOR_INDEX, m_ThemeProps.getVariationColorIndex());
    }

    void writeVariationStyleIndex() {
        m_writer.saveValue(VsdxConst.ThemeProps.VARIATION_STYLE_INDEX, m_ThemeProps.getVariationStyleIndex());
    }

    void writeSketchSeed() {
        m_writer.saveValue(VsdxConst.ThemeProps.SKETCH_SEED, m_ThemeProps.getSketchSeed());
    }

    void writeSketchAmount() {
        m_writer.saveValue(VsdxConst.ThemeProps.SKETCH_AMOUNT, m_ThemeProps.getSketchAmount());
    }

    void writeSketchEnabled() {
        m_writer.saveValue(VsdxConst.ThemeProps.SKETCH_ENABLED, m_ThemeProps.getSketchEnabled());
    }

    void writeSketchLineWeight() {
        m_writer.saveValue(VsdxConst.ThemeProps.SKETCH_LINE_WEIGHT, m_ThemeProps.getSketchLineWeight());
    }

    void writeSketchLineChange() {
        m_writer.saveValue(VsdxConst.ThemeProps.SKETCH_LINE_CHANGE, m_ThemeProps.getSketchLineChange());
    }

    void writeSketchFillChange() {
        m_writer.saveValue(VsdxConst.ThemeProps.SKETCH_FILL_CHANGE, m_ThemeProps.getSketchFillChange());
    }
}
