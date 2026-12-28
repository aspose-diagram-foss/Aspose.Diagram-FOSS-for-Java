package org.aspose.diagram;

/**
 * Mapper for FontPropsCollection class (Vsdx).
 */
class FontPropsCollectionMapperVsdx extends VsdxMapper {
    private FontPropsCollection m_FontPropsCollection;

    FontPropsCollectionMapperVsdx(FontPropsCollection fontPropsCollection, VsdxXmlHelper xmlHelper) {
        super(fontPropsCollection.getNode(), xmlHelper);
        this.m_FontPropsCollection = fontPropsCollection;
    }

    @Override
    protected void readChildElements() throws Exception {
        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readElement(element, getNode().getNodeName())) {
            if (element.getValue().equals(VsdxConst.Themes.FONT_PROPS)) {
                newFontProps();
            }
        }
    }

    void newFontProps() throws Exception {
        FontProps props = new FontProps(getNode());
        new FontPropsMapperVsdx(props, getXmlHelperR()).load();
        props.setIX(m_FontPropsCollection.add(props));
    }
}
