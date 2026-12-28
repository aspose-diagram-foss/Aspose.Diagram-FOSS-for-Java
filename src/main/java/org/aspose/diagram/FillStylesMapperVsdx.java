package org.aspose.diagram;

/**
 * Mapper for FillStylesCollection class (Vsdx).
 */
class FillStylesMapperVsdx extends VsdxMapper {
    private FillStylesCollection m_FillStylesCollection;

    FillStylesMapperVsdx(FillStylesCollection fillStylesCollection, VsdxXmlHelper xmlHelper) {
        super(fillStylesCollection.getNode(), xmlHelper);
        this.m_FillStylesCollection = fillStylesCollection;
    }

    @Override
    protected void readChildElements() throws Exception {
        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readElement(element, getNode().getNodeName())) { // some element exist
            if (element.getValue().equals(VsdxConst.Themes.FILL_PROPS)) {
                newFillProps();
            }
        }
    }

    void newFillProps() throws Exception {
        FillProps props = new FillProps(getNode());
        new FillPropsMapperVsdx(props, getXmlHelperR()).load();
        props.setIX(m_FillStylesCollection.add(props));
    }
}
