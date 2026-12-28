package org.aspose.diagram;

/**
 * Mapper for VariationStyleSchemeLst class (Vsdx).
 */
class VariationStyleSchemeLstMapperVsdx extends VsdxMapper {
    // Private fields
    private VariationStyleSchemeLst m_VariationStyleSchemeLst;

    // Public Constructors
    VariationStyleSchemeLstMapperVsdx(VariationStyleSchemeLst variationStyleSchemeLst, VsdxXmlHelper xmlHelper) {
        super(variationStyleSchemeLst.getNode(), xmlHelper);
        this.m_VariationStyleSchemeLst = variationStyleSchemeLst;
    }

    // Protected methods
    @Override
    protected void readChildElements() throws Exception {
        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readElement(element, getNode().getNodeName())) {
            if (element.getValue().equals(VsdxConst.Themes.VARIATION_STYLE_SCHEME)) {
                newVariationStyleScheme();
            }
        }
    }

    // Load
    void newVariationStyleScheme() throws Exception {
        VariationStyleScheme varScheme = new VariationStyleScheme(getNode());
        new VariationStyleSchemeMapperVsdx(varScheme, getXmlHelperR()).load();
        varScheme.setIX(m_VariationStyleSchemeLst.add(varScheme));
    }
}
