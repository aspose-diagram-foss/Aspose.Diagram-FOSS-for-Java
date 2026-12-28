package org.aspose.diagram;

/**
 * Mapper for ThemeProps class (Vsdx).
 */
class ThemePropsMapperVsdx extends VsdxMapper {

    // Private fields
    private ThemeProps m_ThemeProps;
    private String m_value;

    /**
     * Constructor.
     *
     * @param themeProps the ThemeProps instance
     * @param xmlHelper  the VsdxXmlHelper instance
     */
    ThemePropsMapperVsdx(ThemeProps themeProps, VsdxXmlHelper xmlHelper) {
        super(themeProps.getNode(), xmlHelper);
        this.m_ThemeProps = themeProps;

    }

    /**
     * Loads child elements based on the provided value.
     *
     * @param value the element name
     */
    void loadChildElements(String value) {
        switch (value) {
            case VsdxConst.ThemeProps.THEME_INDEX:
                loadThemeIndex();
                break;
            case VsdxConst.ThemeProps.COLOR_SCHEME_INDEX:
                loadColorSchemeIndex();
                break;
            case VsdxConst.ThemeProps.CONNECTOR_SCHEME_INDEX:
                loadConnectorSchemeIndex();
                break;
            case VsdxConst.ThemeProps.EFFECT_SCHEME_INDEX:
                loadEffectSchemeIndex();
                break;
            case VsdxConst.ThemeProps.FONT_SCHEME_INDEX:
                loadFontSchemeIndex();
                break;
            case VsdxConst.ThemeProps.QUICK_STYLE_LINE_COLOR:
                loadQuickStyleLineColor();
                break;
            case VsdxConst.ThemeProps.QUICK_STYLE_FILL_COLOR:
                loadQuickStyleFillColor();
                break;
            case VsdxConst.ThemeProps.QUICK_STYLE_SHADOW_COLOR:
                loadQuickStyleShadowColor();
                break;
            case VsdxConst.ThemeProps.QUICK_STYLE_FONT_COLOR:
                loadQuickStyleFontColor();
                break;
            case VsdxConst.ThemeProps.QUICK_STYLE_LINE_MATRIX:
                loadQuickStyleLineMatrix();
                break;
            case VsdxConst.ThemeProps.QUICK_STYLE_FILL_MATRIX:
                loadQuickStyleFillMatrix();
                break;
            case VsdxConst.ThemeProps.QUICK_STYLE_EFFECTS_MATRIX:
                loadQuickStyleEffectsMatrix();
                break;
            case VsdxConst.ThemeProps.QUICK_STYLE_FONT_MATRIX:
                loadQuickStyleFontMatrix();
                break;
            case VsdxConst.ThemeProps.QUICK_STYLE_TYPE:
                loadQuickStyleType();
                break;
            case VsdxConst.ThemeProps.QUICK_STYLE_VARIATION:
                loadQuickStyleVariation();
                break;
            case VsdxConst.ThemeProps.VARIATION_COLOR_INDEX:
                loadVariationColorIndex();
                break;
            case VsdxConst.ThemeProps.VARIATION_STYLE_INDEX:
                loadVariationStyleIndex();
                break;
            case VsdxConst.ThemeProps.SKETCH_AMOUNT:
                loadSketchAmount();
                break;
            case VsdxConst.ThemeProps.SKETCH_SEED:
                loadSketchSeed();
                break;
            case VsdxConst.ThemeProps.SKETCH_ENABLED:
                loadSketchEnabled();
                break;
            case VsdxConst.ThemeProps.SKETCH_LINE_WEIGHT:
                loadSketchLineWeight();
                break;
            case VsdxConst.ThemeProps.SKETCH_LINE_CHANGE:
                loadSketchLineChange();
                break;
            case VsdxConst.ThemeProps.SKETCH_FILL_CHANGE:
                loadSketchFillChange();
                break;
            default:
                // No action for unknown values
                break;
        }
    }


    void loadThemeIndex() {
        loadValue(m_ThemeProps.getThemeIndex());
    }

    void loadColorSchemeIndex() {
        loadValue(m_ThemeProps.getColorSchemeIndex());
    }

    void loadConnectorSchemeIndex() {
        loadValue(m_ThemeProps.getConnectorSchemeIndex());
    }

    void loadEffectSchemeIndex() {
        loadValue(m_ThemeProps.getEffectSchemeIndex());
    }

    void loadFontSchemeIndex() {
        loadValue(m_ThemeProps.getFontSchemeIndex());
    }

    void loadQuickStyleLineColor() {
        loadValue(m_ThemeProps.getQuickStyleLineColor());
    }

    void loadQuickStyleFillColor() {
        loadValue(m_ThemeProps.getQuickStyleFillColor());
    }

    void loadQuickStyleShadowColor() {
        loadValue(m_ThemeProps.getQuickStyleShadowColor());
    }

    void loadQuickStyleFontColor() {
        loadValue(m_ThemeProps.getQuickStyleFontColor());
    }

    void loadQuickStyleLineMatrix() {
        loadValue(m_ThemeProps.getQuickStyleLineMatrix());
    }

    void loadQuickStyleFillMatrix() {
        loadValue(m_ThemeProps.getQuickStyleFillMatrix());
    }

    void loadQuickStyleEffectsMatrix() {
        loadValue(m_ThemeProps.getQuickStyleEffectsMatrix());
    }

    void loadQuickStyleFontMatrix() {
        loadValue(m_ThemeProps.getQuickStyleFontMatrix());
    }

    void loadQuickStyleType() {
        loadValue(m_ThemeProps.getQuickStyleType());
    }

    void loadQuickStyleVariation() {
        loadValue(m_ThemeProps.getQuickStyleVariation());
    }

    void loadVariationColorIndex() {
        loadValue(m_ThemeProps.getVariationColorIndex());
    }

    void loadVariationStyleIndex() {
        loadValue(m_ThemeProps.getVariationStyleIndex());
    }

    void loadSketchSeed() {
        loadValue(m_ThemeProps.getSketchSeed());
    }

    void loadSketchAmount() {
        loadValue(m_ThemeProps.getSketchAmount());
    }

    void loadSketchEnabled() {
        loadValue(m_ThemeProps.getSketchEnabled());
    }

    void loadSketchLineWeight() {
        loadValue(m_ThemeProps.getSketchLineWeight());
    }

    void loadSketchLineChange() {
        loadValue(m_ThemeProps.getSketchLineChange());
    }

    void loadSketchFillChange() {
        loadValue(m_ThemeProps.getSketchFillChange());
    }


}
