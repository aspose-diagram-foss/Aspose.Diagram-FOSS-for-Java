package org.aspose.diagram;

/**
 * Mapper for VariationStyleScheme class (Vsdx).
 */
class VariationStyleSchemeMapperVsdx extends VsdxMapper {
    // Private fields
    private VariationStyleScheme m_VariationStyleScheme;

    // Public Constructors
    VariationStyleSchemeMapperVsdx(VariationStyleScheme variationStyleScheme, VsdxXmlHelper xmlHelper) {
        super(variationStyleScheme.getNode(), xmlHelper);
        this.m_VariationStyleScheme = variationStyleScheme;
    }

    // Protected methods
    @Override
    protected void readAttributes() {
        this.m_VariationStyleScheme.setEmbellishment(
            getXmlHelperR().readAttributeInt(VsdxConst.Themes.EMBELLISHMENT,
                                            this.m_VariationStyleScheme.getEmbellishment()));
    }

    @Override
    protected void readChildElements() throws Exception {
        NullableString element = new NullableString();
        element.setValue("");
        while (this.m_vsdxXmlHelperR.readElement(element, getNode().getNodeName())) {
            if (element.getValue().equals(VsdxConst.Themes.VAR_STYLE)) {
                loadVarStyle();
            }
        }
    }

    // Load
    void loadVarStyle() throws Exception {
        VarStyle style = new VarStyle(getNode());
        new VarStyleMapperVsdx(style, getXmlHelperR()).load();
        style.setIX(this.m_VariationStyleScheme.getVarStyles().add(style));
    }
}
