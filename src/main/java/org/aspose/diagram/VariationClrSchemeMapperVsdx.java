package org.aspose.diagram;

/**
 * Mapper for ClrScheme class (Vsdx).
 */
class VariationClrSchemeMapperVsdx extends VsdxMapper {
    // Private fields
    private VariationColorScheme m_VariationClrScheme;
    private VariationColorSchemeCollection m_VariationClrSchemeLst;

    // Public constructor
    VariationClrSchemeMapperVsdx(VariationColorSchemeCollection variationClrSchemeLst,
                                       VsdxXmlHelper xmlHelper) {
        super(variationClrSchemeLst.getNode(), xmlHelper);
        this.m_VariationClrSchemeLst = variationClrSchemeLst;
    }

    // Protected overridden method
    @Override
    protected void readChildElements() {
        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readElement(element, getNode().getNodeName())) {
            String value = element.getValue();
            if (value.equals(VsdxConst.Themes.VARIATION_CLR_SCHEME)) {
                loadVariationClrScheme();
            } else if (value.equals(VsdxConst.Themes.VAR_COLOR1)) {
                loadVarColor1();
            } else if (value.equals(VsdxConst.Themes.VAR_COLOR2)) {
                loadVarColor2();
            } else if (value.equals(VsdxConst.Themes.VAR_COLOR3)) {
                loadVarColor3();
            } else if (value.equals(VsdxConst.Themes.VAR_COLOR4)) {
                loadVarColor4();
            } else if (value.equals(VsdxConst.Themes.VAR_COLOR5)) {
                loadVarColor5();
            } else if (value.equals(VsdxConst.Themes.VAR_COLOR6)) {
                loadVarColor6();
            } else if (value.equals(VsdxConst.Themes.VAR_COLOR7)) {
                loadVarColor7();
            }
        }
    }

    // Load methods
    void loadVariationClrScheme() {
        m_VariationClrScheme = new VariationColorScheme(getNode());
        m_VariationClrScheme.setIX(m_VariationClrSchemeLst.add(m_VariationClrScheme));
        String monotone = getXmlHelperR().readAttribute("monotone", "");
        m_VariationClrScheme.setMonotone(monotone.equals("1"));
    }

    void loadVarColor1() {
        m_VariationClrScheme.setVarColor1(getXmlHelperR().loadSRGBColor());
    }

    void loadVarColor2() {
        m_VariationClrScheme.setVarColor2(getXmlHelperR().loadSRGBColor());
    }

    void loadVarColor3() {
        m_VariationClrScheme.setVarColor3(getXmlHelperR().loadSRGBColor());
    }

    void loadVarColor4() {
        m_VariationClrScheme.setVarColor4(getXmlHelperR().loadSRGBColor());
    }

    void loadVarColor5() {
        m_VariationClrScheme.setVarColor5(getXmlHelperR().loadSRGBColor());
    }

    void loadVarColor6() {
        m_VariationClrScheme.setVarColor6(getXmlHelperR().loadSRGBColor());
    }

    void loadVarColor7() {
        m_VariationClrScheme.setVarColor7(getXmlHelperR().loadSRGBColor());
    }
}
