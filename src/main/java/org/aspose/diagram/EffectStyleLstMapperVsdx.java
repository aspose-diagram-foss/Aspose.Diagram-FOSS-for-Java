package org.aspose.diagram;


/**
 * Mapper for EffectStyleLst class (Vsdx).
 */
class EffectStyleLstMapperVsdx extends VsdxMapper {
    // Private fields
    private EffectStyleLst m_EffectStyleLst;

    /**
     * Constructor.
     *
     * @param effectStyleLst the EffectStyleLst instance
     * @param xmlHelper      the VsdxXmlHelper instance
     */
    EffectStyleLstMapperVsdx(EffectStyleLst effectStyleLst, VsdxXmlHelper xmlHelper) {
        super(effectStyleLst.getNode(), xmlHelper);
        this.m_EffectStyleLst = effectStyleLst;
    }

    // Protected methods

    @Override
    protected void readChildElements() throws Exception {
        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readElement(element, getNode().getNodeName())) {
            if (VsdxConst.Themes.EFFECT_STYLE.equals(element.getValue())) {
                newEffectStyle();
            }
        }
    }

    // Load

    /**
     * Creates a new EffectStyle, loads its data and adds it to the list.
     * @throws Exception 
     */
    void newEffectStyle() throws Exception {
        EffectStyle effectStyle = new EffectStyle(getNode());
        new EffectStyleMapperVsdx(effectStyle, getXmlHelperR()).load();
        effectStyle.setIX(m_EffectStyleLst.add(effectStyle));
    }
}
