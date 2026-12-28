package org.aspose.diagram;

/**
 * Mapper for EffectScheme class (Vsdx).
 */
class GsLstMapperVsdx extends VsdxMapper {
    // Private fields
    private GsLst m_GsLst;

    // Public Constructors
    GsLstMapperVsdx(GsLst gsLst, VsdxXmlHelper xmlHelper) {
        super(gsLst.getNode(), xmlHelper);
        this.m_GsLst = gsLst;
    }


    @Override
    protected void readChildElements() throws Exception {
        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readElement(element, getNode().getNodeName())) {
            if (element.getValue().equals(VsdxConst.Themes.GS)) {
                loadGs();
            }
        }
    }

    // Load

    void loadGs() throws Exception {
        Gs gs = new Gs(getNode());
        new GsMapperVsdx(gs, getXmlHelperR()).load();
        gs.setIX(this.m_GsLst.add(gs));
    }
}
