package org.aspose.diagram;

/**
 * Mapper for EffectScheme class (Vsdx).
 */
class EffectSchemeMapperVsdx extends VsdxMapper {
    // Private fields
    private EffectScheme m_effectScheme;

    // Public Constructors
    EffectSchemeMapperVsdx(EffectScheme effectScheme, VsdxXmlHelper xmlHelper) {
        super(effectScheme.getNode(), xmlHelper);
        this.m_effectScheme = effectScheme;
        // FillKeyFunc(); // original comment retained
    }

    // Protected methods
    @Override
    protected void readAttributes() {
        this.m_effectScheme.setName(
            getXmlHelperR().readAttribute(VsdxConst.Themes.NAME, this.m_effectScheme.getName()));
    }

    @Override
    protected void readChildElements() throws Exception {
        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readElement(element, getNode().getNodeName())) {
            String val = element.getValue();
            if (VsdxConst.Themes.FILL_STYLE_LST.equals(val)) {
                loadFillStyleLst();
            } else if (VsdxConst.Themes.LINE_STYLE_LST.equals(val)) {
                loadLineStyleLst();
            } else if (VsdxConst.Themes.EFFECT_STYLE_LST.equals(val)) {
                loadEffectStyleLst();
            } else if (VsdxConst.Themes.BG_FILL_STYLE_LST.equals(val)) {
                loadBgFillStyleLst();
            }
        }
    }

    // Load methods
    void loadFillStyleLst() throws Exception {
        new FillStyleLstMapperVsdx(m_effectScheme.getFillStyleLst(), getXmlHelperR()).load();
    }

    void loadBgFillStyleLst() throws Exception {
        new FillStyleLstMapperVsdx(m_effectScheme.getBgFillStyleLst(), getXmlHelperR()).load();
    }

    void loadLineStyleLst() throws Exception {
        new LineStyleLstMapperVsdx(m_effectScheme.getLineStyleLst(), getXmlHelperR()).load();
    }

    void loadEffectStyleLst() throws Exception {
        new EffectStyleLstMapperVsdx(m_effectScheme.getEffectStyleLst(), getXmlHelperR()).load();
    }
}
