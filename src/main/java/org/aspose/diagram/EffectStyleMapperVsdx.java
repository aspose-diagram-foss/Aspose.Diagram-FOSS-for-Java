package org.aspose.diagram;

/**
 * Mapper for EffectStyle class (Vsdx).
 */
class EffectStyleMapperVsdx extends VsdxMapper {
    // Private fields
    private EffectStyle m_EffectStyle;

    // Public Constructors
    EffectStyleMapperVsdx(EffectStyle effectStyle, VsdxXmlHelper xmlHelper) {
        super(effectStyle.getNode(), xmlHelper);
        this.m_EffectStyle = effectStyle;
    }

    // Protected methods
    @Override
    protected void readChildElements() throws Exception {
        NullableString element = new NullableString();
        element.setValue("");
        while (this.m_vsdxXmlHelperR.readElement(element, getNode().getNodeName())) {
            if (element.getValue().equals(VsdxConst.Themes.OUTER_SHDW)) {
                loadOuterShdw();
            }
        }
    }

    // Load
    void loadOuterShdw() throws Exception {
        this.m_EffectStyle.setOuterShdw(new OuterShdw(getNode()));
        new OuterShdwMapperVsdx(this.m_EffectStyle.getOuterShdw(), getXmlHelperR()).load();
    }
}
