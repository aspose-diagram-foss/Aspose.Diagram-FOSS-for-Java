package org.aspose.diagram;

/**
 * Mapper for Theme class (Vsdx).
 */
class ThemeMapperVsdx extends VsdxMapper {
    // Private fields
    private Theme m_Theme;

    // Constructors
    ThemeMapperVsdx(Theme theme, VsdxXmlHelper xmlHelper) {
        super(theme.getNode(), xmlHelper);
        this.m_Theme = theme;
    }

    // Load method
    void load() throws Exception {
        NullableString element = new NullableString();
        element.setValue("");
        while (getXmlHelperR().readElement(element, getNode().getNodeName())) {
            if (element.getValue().equals(VsdxConst.Themes.THEME)) {
                m_Theme.setName(getXmlHelperR().readAttribute(VsdxConst.Themes.NAME, m_Theme.getName()));
            } else if (element.getValue().equals(VsdxConst.Themes.THEME_SCHEME)) {
                loadSchemeId();
            } else if (element.getValue().equals(VsdxConst.Themes.CLR_SCHEME)) {
                loadClrScheme();
            } else if (element.getValue().equals(VsdxConst.Themes.FONT_SCHEME)) {
                loadFontScheme();
            } else if (element.getValue().equals(VsdxConst.Themes.EFFECT_SCHEME)) {
                loadEffectScheme();
            } else if (element.getValue().equals(VsdxConst.Themes.EFFECT_SCHEME_EX)) {
                loadEffectSchemeId();
            } else if (element.getValue().equals(VsdxConst.Themes.CONNECTOR_SCHEME)) {
                loadConnectorScheme();
            } else if (element.getValue().equals(VsdxConst.Themes.CONNECTOR_SCHEME_EX)) {
                loadConnectorSchemeId();
            } else if (element.getValue().equals(VsdxConst.Themes.VARIATION_STYLE_SCHEME_LST)) {
                loadVariationStyleSchemeLst();
            } else if (element.getValue().equals(VsdxConst.Themes.FILL_STYLES)) {
                loadFillStyles();
            } else if (element.getValue().equals(VsdxConst.Themes.FONT_STYLES_GROUP)) {
                loadFontStylesGroup();
            } else if (element.getValue().equals(VsdxConst.Themes.LINE_STYLES)) {
                loadLineStyles();
            }
        }
    }

    private void doPrepare(XmlTextReader tr) {
        throw new UnsupportedOperationException("doPrepare: XmlNodeType mapping not supported");
    }

    void loadSchemeId() {
        if (getXmlHelperR().readElement(VsdxConst.Themes.SCHEME_ID)) {
            m_Theme.setSchemeID(getXmlHelperR().readAttributeInt(VsdxConst.Themes.SCHEME_ENUM, ShareConst.INT_DEFAULT));
            m_Theme.setSchemeGUID(getXmlHelperR().readAttributeGuid(VsdxConst.Themes.SCHEME_GUID, Guid.EMPTY));
        }
    }

    void loadEffectSchemeId() {
        if (getXmlHelperR().readElement(VsdxConst.Themes.SCHEME_ID)) {
            m_Theme.getEffectScheme().setSchemeID(getXmlHelperR().readAttributeInt(VsdxConst.Themes.SCHEME_ENUM, ShareConst.INT_DEFAULT));
            m_Theme.getEffectScheme().setSchemeGUID(getXmlHelperR().readAttributeGuid(VsdxConst.Themes.SCHEME_GUID, Guid.EMPTY));
        }
    }

    void loadConnectorSchemeId() {
        if (getXmlHelperR().readElement(VsdxConst.Themes.SCHEME_ID)) {
            m_Theme.getConnectorScheme().setSchemeID(getXmlHelperR().readAttributeInt(VsdxConst.Themes.SCHEME_ENUM, ShareConst.INT_DEFAULT));
            m_Theme.getConnectorScheme().setSchemeGUID(getXmlHelperR().readAttributeGuid(VsdxConst.Themes.SCHEME_GUID, Guid.EMPTY));
        }
    }

    void loadClrScheme() throws Exception {
        new ColorSchemeMapperVsdx(m_Theme.getColorScheme(), getXmlHelperR()).load();
    }

    void loadFontScheme() throws Exception {
        new FontSchemeMapperVsdx(m_Theme.getFontScheme(), getXmlHelperR()).load();
    }

    void loadEffectScheme() throws Exception {
        new EffectSchemeMapperVsdx(m_Theme.getEffectScheme(), getXmlHelperR()).load();
    }

    void loadConnectorScheme() throws Exception {
        new ConnectorSchemeMapperVsdx(m_Theme.getConnectorScheme(), getXmlHelperR()).load();
    }

    void loadVariationStyleSchemeLst() throws Exception {
        new VariationStyleSchemeLstMapperVsdx(m_Theme.getVariationStyleSchemes(), getXmlHelperR()).load();
    }

    void loadFillStyles() throws Exception {
        new FillStylesMapperVsdx(m_Theme.getFillStyles(), getXmlHelperR()).load();
    }

    void loadFontStylesGroup() throws Exception {
        new FontStylesGroupMapperVsdx(m_Theme.getFontStylesGroup(), getXmlHelperR()).load();
    }

    void loadLineStyles() throws Exception {
        new LineStylesMapperVsdx(m_Theme.getLineStyles(), getXmlHelperR()).load();
    }
}
