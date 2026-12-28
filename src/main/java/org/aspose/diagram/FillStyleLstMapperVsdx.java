package org.aspose.diagram;

/**
 * Mapper for FillStyleLst class (Vsdx).
 */
class FillStyleLstMapperVsdx extends VsdxMapper {
    private FillStyleLst m_FillStyleLst;

    FillStyleLstMapperVsdx(FillStyleLst fillStyleLst, VsdxXmlHelper xmlHelper) {
        super(fillStyleLst.getNode(), xmlHelper);
        this.m_FillStyleLst = fillStyleLst;
    }

    @Override
    protected void readChildElements() throws Exception {
        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readElement(element, getNode().getNodeName())) {
            if (element.getValue().equals(VsdxConst.Themes.SOLID_FILL)) {
                newSolidFill();
            } else if (element.getValue().equals(VsdxConst.Themes.GRAD_FILL)) {
                newGradFill();
            } else if (element.getValue().equals(VsdxConst.Themes.NO_FILL)) {
                newNoFill();
            } else if (element.getValue().equals(VsdxConst.Themes.PATT_FILL)) {
                newPattFill();
            } else if (element.getValue().equals(VsdxConst.Themes.BLIP_FILL)) {
                newNoFill();
            } else if (element.getValue().equals(VsdxConst.Themes.GRP_FILL)) {
                newNoFill();
            }
        }
    }

    void newSolidFill() throws Exception {
        SolidFill solidFill = new SolidFill(getNode());
        new SolidFillMapperVsdx(solidFill, getXmlHelperR()).load();
        solidFill.setIX(m_FillStyleLst.add(solidFill));
    }

    void newGradFill() throws Exception {
        GradFill gradFill = new GradFill(getNode());
        new GradFillMapperVsdx(gradFill, getXmlHelperR()).load();
        gradFill.setIX(m_FillStyleLst.add(gradFill));
    }

    void newNoFill() {
        NoFill noFill = new NoFill(getNode());
        noFill.setIX(m_FillStyleLst.add(noFill));
    }

    void newPattFill() throws Exception {
        PattFill pattFill = new PattFill(getNode());
        new PattFillMapperVsdx(pattFill, getXmlHelperR()).load();
        pattFill.setIX(m_FillStyleLst.add(pattFill));
    }
}
