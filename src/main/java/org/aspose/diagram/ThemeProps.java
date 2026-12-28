package org.aspose.diagram;

/**
 * Contains set of indexes which specify using of themes.
 */
class ThemeProps implements Cloneable {

    // Private fields
    private int m_Del = ShareConst.BOOL_DEFAULT;
    private Node m_Node;
    private IntValue m_ThemeIndex = new IntValue(ShareConst.INT_DEFAULT, MeasureConst.UNDEFINED);
    private IntValue m_ColorSchemeIndex = new IntValue(ShareConst.INT_DEFAULT, MeasureConst.UNDEFINED);
    private IntValue m_EffectSchemeIndex = new IntValue(ShareConst.INT_DEFAULT, MeasureConst.UNDEFINED);
    private IntValue m_ConnectorSchemeIndex = new IntValue(ShareConst.INT_DEFAULT, MeasureConst.UNDEFINED);
    private IntValue m_FontSchemeIndex = new IntValue(ShareConst.INT_DEFAULT, MeasureConst.UNDEFINED);
    private IntValue m_VariationColorIndex = new IntValue(ShareConst.INT_DEFAULT, MeasureConst.UNDEFINED);
    private IntValue m_VariationStyleIndex = new IntValue(ShareConst.INT_DEFAULT, MeasureConst.UNDEFINED);
    private IntValue m_QuickStyleLineColor = new IntValue(ShareConst.INT_DEFAULT, MeasureConst.UNDEFINED);
    private IntValue m_QuickStyleFillColor = new IntValue(ShareConst.INT_DEFAULT, MeasureConst.UNDEFINED);
    private IntValue m_QuickStyleShadowColor = new IntValue(ShareConst.INT_DEFAULT, MeasureConst.UNDEFINED);
    private IntValue m_QuickStyleFontColor = new IntValue(ShareConst.INT_DEFAULT, MeasureConst.UNDEFINED);
    private IntValue m_QuickStyleLineMatrix = new IntValue(ShareConst.INT_DEFAULT, MeasureConst.UNDEFINED);
    private IntValue m_QuickStyleFillMatrix = new IntValue(ShareConst.INT_DEFAULT, MeasureConst.UNDEFINED);
    private IntValue m_QuickStyleEffectsMatrix = new IntValue(ShareConst.INT_DEFAULT, MeasureConst.UNDEFINED);
    private IntValue m_QuickStyleFontMatrix = new IntValue(ShareConst.INT_DEFAULT, MeasureConst.UNDEFINED);
    private IntValue m_QuickStyleType = new IntValue(ShareConst.INT_DEFAULT, MeasureConst.UNDEFINED);
    private IntValue m_QuickStyleVariation = new IntValue(ShareConst.INT_DEFAULT, MeasureConst.UNDEFINED);
    private IntValue m_SketchSeed = new IntValue(ShareConst.INT_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_SketchEnabled = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private IntValue m_SketchAmount = new IntValue(ShareConst.INT_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_SketchLineWeight = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_SketchLineChange = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_SketchFillChange = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);

    /**
     */
    ThemeProps(Node parent) {
        m_Node = new ThemePropsNode(this, parent);
    }


    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return VsdxConst.ThemeProps.THEME_PROP;
    }

    boolean isDefault() {
        return m_Del == ShareConst.BOOL_DEFAULT &&
               m_ThemeIndex.isDefault() &&
               m_ColorSchemeIndex.isDefault() &&
               m_EffectSchemeIndex.isDefault() &&
               m_ConnectorSchemeIndex.isDefault() &&
               m_FontSchemeIndex.isDefault() &&
               m_VariationColorIndex.isDefault() &&
               m_VariationStyleIndex.isDefault() &&
               m_QuickStyleLineColor.isDefault() &&
               m_QuickStyleFillColor.isDefault() &&
               m_QuickStyleShadowColor.isDefault() &&
               m_QuickStyleFontColor.isDefault() &&
               m_QuickStyleLineMatrix.isDefault() &&
               m_QuickStyleFillMatrix.isDefault() &&
               m_QuickStyleEffectsMatrix.isDefault() &&
               m_QuickStyleFontMatrix.isDefault() &&
               m_QuickStyleType.isDefault() &&
               m_QuickStyleVariation.isDefault();
    }

    int getDel() {
        return m_Del;
    }

    void setDel(int value) {
        m_Del = value;
    }

    IntValue getThemeIndex() {
        return m_ThemeIndex;
    }

    void setThemeIndex(IntValue value) {
        m_ThemeIndex = value;
    }

    IntValue getColorSchemeIndex() {
        return m_ColorSchemeIndex;
    }

    void setColorSchemeIndex(IntValue value) {
        m_ColorSchemeIndex = value;
    }

    IntValue getConnectorSchemeIndex() {
        return m_ConnectorSchemeIndex;
    }

    void setConnectorSchemeIndex(IntValue value) {
        m_ConnectorSchemeIndex = value;
    }

    IntValue getEffectSchemeIndex() {
        return m_EffectSchemeIndex;
    }

    void setEffectSchemeIndex(IntValue value) {
        m_EffectSchemeIndex = value;
    }

    IntValue getFontSchemeIndex() {
        return m_FontSchemeIndex;
    }

    void setFontSchemeIndex(IntValue value) {
        m_FontSchemeIndex = value;
    }

    IntValue getQuickStyleLineColor() {
        return m_QuickStyleLineColor;
    }

    void setQuickStyleLineColor(IntValue value) {
        m_QuickStyleLineColor = value;
    }

    IntValue getQuickStyleFillColor() {
        return m_QuickStyleFillColor;
    }

    void setQuickStyleFillColor(IntValue value) {
        m_QuickStyleFillColor = value;
    }

    IntValue getQuickStyleShadowColor() {
        return m_QuickStyleShadowColor;
    }

    void setQuickStyleShadowColor(IntValue value) {
        m_QuickStyleShadowColor = value;
    }

    IntValue getQuickStyleFontColor() {
        return m_QuickStyleFontColor;
    }

    void setQuickStyleFontColor(IntValue value) {
        m_QuickStyleFontColor = value;
    }

    IntValue getQuickStyleLineMatrix() {
        return m_QuickStyleLineMatrix;
    }

    void setQuickStyleLineMatrix(IntValue value) {
        m_QuickStyleLineMatrix = value;
    }

    IntValue getQuickStyleFillMatrix() {
        return m_QuickStyleFillMatrix;
    }

    void setQuickStyleFillMatrix(IntValue value) {
        m_QuickStyleFillMatrix = value;
    }

    IntValue getQuickStyleEffectsMatrix() {
        return m_QuickStyleEffectsMatrix;
    }

    void setQuickStyleEffectsMatrix(IntValue value) {
        m_QuickStyleEffectsMatrix = value;
    }

    IntValue getQuickStyleFontMatrix() {
        return m_QuickStyleFontMatrix;
    }

    void setQuickStyleFontMatrix(IntValue value) {
        m_QuickStyleFontMatrix = value;
    }

    IntValue getQuickStyleType() {
        return m_QuickStyleType;
    }

    void setQuickStyleType(IntValue value) {
        m_QuickStyleType = value;
    }

    IntValue getQuickStyleVariation() {
        return m_QuickStyleVariation;
    }

    void setQuickStyleVariation(IntValue value) {
        m_QuickStyleVariation = value;
    }

    IntValue getVariationColorIndex() {
        return m_VariationColorIndex;
    }

    void setVariationColorIndex(IntValue value) {
        m_VariationColorIndex = value;
    }

    IntValue getVariationStyleIndex() {
        return m_VariationStyleIndex;
    }

    void setVariationStyleIndex(IntValue value) {
        m_VariationStyleIndex = value;
    }

    IntValue getSketchSeed() {
        return m_SketchSeed;
    }

    void setSketchSeed(IntValue value) {
        m_SketchSeed = value;
    }

    BoolValue getSketchEnabled() {
        return m_SketchEnabled;
    }

    void setSketchEnabled(BoolValue value) {
        m_SketchEnabled = value;
    }

    IntValue getSketchAmount() {
        return m_SketchAmount;
    }

    void setSketchAmount(IntValue value) {
        m_SketchAmount = value;
    }

    DoubleValue getSketchLineWeight() {
        return m_SketchLineWeight;
    }

    void setSketchLineWeight(DoubleValue value) {
        m_SketchLineWeight = value;
    }

    BoolValue getSketchLineChange() {
        return m_SketchLineChange;
    }

    void setSketchLineChange(BoolValue value) {
        m_SketchLineChange = value;
    }

    BoolValue getSketchFillChange() {
        return m_SketchFillChange;
    }

    void setSketchFillChange(BoolValue value) {
        m_SketchFillChange = value;
    }


    @Override
    protected Object clone() {
        try {
            ThemeProps copy = (ThemeProps) super.clone(); // shallow copy
            CloneHelper.createDeepCopy(copy);
            return copy;
        } catch (CloneNotSupportedException e) {
            // This should never happen because we implement Cloneable
            throw new AssertionError(e);
        }
    }

    static class ThemePropsNode extends Node {
        private ThemeProps m_obj;

        /** internal constructor */
        ThemePropsNode(ThemeProps obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        /** internal constructor delegating to the two‑arg version */
        ThemePropsNode(ThemeProps obj) {
            this(obj, null);
        }

        /** internal override bool IsDefault */
        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }
    }
}
