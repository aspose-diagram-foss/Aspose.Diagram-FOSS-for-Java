package org.aspose.diagram;

/**
 * Dynamic theme defines properties that specify properties for color, font, fill, line properties, and effect.
 */
class Theme {
    // Private fields
    private Node m_Node;
    private String m_name;
    private int m_SchemeID;
    private Guid m_SchemeGUID;
    private ColorScheme m_ColorScheme;
    private FontScheme m_FontScheme;
    private EffectScheme m_EffectScheme;
    private EffectScheme m_ConnectorScheme;
    private VariationStyleSchemeLst m_VariationStyleSchemes;

    private FillStylesCollection m_FillStyles;
    private FontStylesGroup m_FontStylesGroup;
    private LineStyles m_LineStyles;
    private ZipArchive m_KeepZip;
    String m_KeepFn;

    // Public constructor
    Theme(Node parent) {
        m_Node = new ThemeNode(this, parent);
        init();
    }

    private void init() {
        m_ColorScheme = new ColorScheme(getNode());
        m_FontScheme = new FontScheme(getNode());
        m_EffectScheme = new EffectScheme(getNode(), VsdxConst.Themes.EFFECT_SCHEME);
        m_ConnectorScheme = new EffectScheme(getNode(), VsdxConst.Themes.CONNECTOR_SCHEME);
        m_VariationStyleSchemes = new VariationStyleSchemeLst(getNode());
        m_FillStyles = new FillStylesCollection(getNode());
        m_FontStylesGroup = new FontStylesGroup(getNode());
        m_LineStyles = new LineStyles(getNode());
    }

    ZipArchive getKeepZip() {
        return m_KeepZip;
    }

    void setKeepZip(ZipArchive value) {
        m_KeepZip = value;
    }

    String getKeepFn() {
        return m_KeepFn;
    }

    String getName() {
        return m_name;
    }

    void setName(String value) {
        m_name = value;
    }

    int getSchemeID() {
        return m_SchemeID;
    }

    void setSchemeID(int value) {
        m_SchemeID = value;
    }

    Guid getSchemeGUID() {
        return m_SchemeGUID;
    }

    void setSchemeGUID(Guid value) {
        m_SchemeGUID = value;
    }

    ColorScheme getColorScheme() {
        return m_ColorScheme;
    }

    FontScheme getFontScheme() {
        return m_FontScheme;
    }

    EffectScheme getEffectScheme() {
        return m_EffectScheme;
    }

    EffectScheme getConnectorScheme() {
        return m_ConnectorScheme;
    }

    VariationStyleSchemeLst getVariationStyleSchemes() {
        return m_VariationStyleSchemes;
    }

    FillStylesCollection getFillStyles() {
        return m_FillStyles;
    }

    FontStylesGroup getFontStylesGroup() {
        return m_FontStylesGroup;
    }

    LineStyles getLineStyles() {
        return m_LineStyles;
    }

    // Public methods
    void copy(Theme source) {
        this.m_ColorScheme = source.getColorScheme();
        this.m_ConnectorScheme = source.m_ConnectorScheme;
        this.m_EffectScheme = source.m_EffectScheme;
        this.m_FontScheme = source.m_FontScheme;
        this.m_SchemeID = source.getSchemeID();
        this.m_VariationStyleSchemes = source.m_VariationStyleSchemes;
        this.m_FillStyles = new FillStylesCollection(getNode());
        for (FillProps fp : source.getFillStyles()) {
            this.getFillStyles().add(fp);
        }
    }

    void setFontProp(Char charNode, ThemeProps themeProps, boolean isConnector) {
        setFontPropByVariatoinStyle(charNode,
                themeProps.getQuickStyleFontMatrix().getValue(),
                themeProps.getVariationStyleIndex().getValue(),
                isConnector);
    }

    static void setPresetTheme(ThemeProps themeProps, int themeValue) {
        int value = themeValue;
        themeProps.getThemeIndex().setValue(value);
        themeProps.getColorSchemeIndex().setValue(value);
        themeProps.getEffectSchemeIndex().setValue(value);
        themeProps.getConnectorSchemeIndex().setValue(value);
        themeProps.getFontSchemeIndex().setValue(value);
    }

    static void setPresetThemeVariant(ThemeProps themeProps, int variantValue) {
        int value = variantValue;
        themeProps.getVariationColorIndex().setValue(value);
        themeProps.getVariationStyleIndex().setValue(value);
    }

    static void setPresetThemeQuickStyle(ThemeProps themeProps, int quickStyleValue) {
        int value = quickStyleValue;
        themeProps.getQuickStyleLineColor().setValue(value);
        themeProps.getQuickStyleFillColor().setValue(value);
        themeProps.getQuickStyleShadowColor().setValue(value);
        themeProps.getQuickStyleFontColor().setValue(value);
        themeProps.getQuickStyleLineMatrix().setValue(value);
        themeProps.getQuickStyleFillMatrix().setValue(value);
        themeProps.getQuickStyleEffectsMatrix().setValue(value);
        themeProps.getQuickStyleFontMatrix().setValue(value);
    }

    static void setPresetThemeStyleMatrics(Shape shape, int styleMatrics, int colorMatrics) {
        ThemeProps themeProps = shape.getThemeProps();
        int colorIndex = colorMatrics;
        int styleIndex = styleMatrics;
        if (isConnector(shape) && styleIndex > 3) {
            styleIndex = 1; // 1 or 0? need research later
        }
        themeProps.getQuickStyleLineColor().setValue(colorIndex);
        themeProps.getQuickStyleFillColor().setValue(colorIndex);
        themeProps.getQuickStyleShadowColor().setValue(colorIndex);
        themeProps.getQuickStyleFontColor().setValue(colorIndex);
        themeProps.getQuickStyleLineMatrix().setValue(styleIndex);
        themeProps.getQuickStyleFillMatrix().setValue(styleIndex);
        themeProps.getQuickStyleEffectsMatrix().setValue(styleIndex);
        themeProps.getQuickStyleFontMatrix().setValue(styleIndex);
    }

    static boolean isConnector(Shape shape) {
        boolean isOneD = shape.isOneD() || (shape.getMasterShape() != null && shape.getMasterShape().isOneD());
        User user = shape.getUsers().getUserByName("msvShapeCategories");
        boolean isUserConnector = user != null && "Connecting Object".equals(user.getValue().getVal());
        return isUserConnector || isOneD || shape.isConnector();
    }

    static String getThemeTemplateName(int themeIndex) {
        return "Aspose.Diagram.PresetTheme" + themeIndex + ".xml";
    }

    // Private methods
    private void setFontPropByVariatoinStyle(Char charNode, int fontMatrix, int styleIndex, boolean isConnector) {
        int deduction = fontMatrix >= 100 ? 100 : 0;
        deduction = fontMatrix >= 200 ? 200 : deduction;
        fontMatrix = fontMatrix - deduction;

        VariationStyleScheme varStyleSheme = this.getVariationStyleSchemes().isExist(fontMatrix)
                ? this.getVariationStyleSchemes().get(fontMatrix)
                : this.getVariationStyleSchemes().get(0);
        VarStyle varStyle = varStyleSheme.getVarStyles().isExist(styleIndex)
                ? varStyleSheme.getVarStyles().get(styleIndex)
                : varStyleSheme.getVarStyles().get(0);
        int fontId = varStyle.getFontIdx();
        FontProps fontProps = null;

        if (isConnector) {
            if (this.getFontStylesGroup().getConnectorFontStyles().isExist(fontId - 1)) {
                fontProps = this.getFontStylesGroup().getConnectorFontStyles().get(fontId - 1);
            } else {
                fontProps = this.getFontStylesGroup().getFontStyles().get(fontId - 1);
            }
        } else {
            fontProps = this.getFontStylesGroup().getFontStyles().get(fontId - 1);
        }
        if (fontProps.getRgbClr() != null) {
            charNode.getColor().setValue(MiscUtils.colorToString(fontProps.getRgbClr()));
        } else {
            Color fontColor = this.getColorBySheme(fontProps.getSchemeColor().getSchemeClr());
            charNode.getColor().setValue(MiscUtils.colorToString(fontColor));
        }
    }

    

    private Color getColorBySheme(int colorValue) {
        switch (colorValue) {
            case SchemeColorValue.ACCENT1:
                return this.getColorScheme().getAccent1();
            case SchemeColorValue.ACCENT2:
                return this.getColorScheme().getAccent2();
            case SchemeColorValue.ACCENT3:
                return this.getColorScheme().getAccent3();
            case SchemeColorValue.ACCENT4:
                return this.getColorScheme().getAccent4();
            case SchemeColorValue.ACCENT5:
                return this.getColorScheme().getAccent5();
            case SchemeColorValue.ACCENT6:
                return this.getColorScheme().getAccent6();
            case SchemeColorValue.BG1:
            case SchemeColorValue.BG2:
                return this.getColorScheme().getBkgnd();
            case SchemeColorValue.DK1:
                return this.getColorScheme().getDk1();
            case SchemeColorValue.DK2:
                return this.getColorScheme().getDk2();
            case SchemeColorValue.FOL_HLINK:
                return this.getColorScheme().getFolHlink();
            case SchemeColorValue.HLINK:
                return this.getColorScheme().getHlink();
            case SchemeColorValue.LT1:
                return this.getColorScheme().getLt1();
            case SchemeColorValue.LT2:
                return this.getColorScheme().getLt2();
            case SchemeColorValue.PH_CLR:
                return this.getDiagram().getColors().get(0).getColor();
            case SchemeColorValue.TX1:
            case SchemeColorValue.TX2:
            default:
                return null;
        }
    }

    private Diagram getDiagram() {
        Diagram.DiagramNode diagramNode = (Diagram.DiagramNode) this.getNode().getParent().getParent();
        return (Diagram) diagramNode.getObj();
    }

    boolean isDefault() {
        return false;
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return VsdxConst.Themes.THEME;
    }

    // Nested class
    static class ThemeNode extends Node {
        private Theme m_obj;

        ThemeNode(Theme obj, Node parent) {
            super(obj.getNodeName(), parent);
            m_obj = obj;
        }

        ThemeNode(Theme obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }

        @Override
        protected String getInternalPath() {
            return super.getInternalPath() + String.format(ShareConst.Index, m_obj.getSchemeID());
        }
    }
}
