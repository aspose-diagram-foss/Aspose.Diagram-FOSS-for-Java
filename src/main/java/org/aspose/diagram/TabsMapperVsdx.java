package org.aspose.diagram;

/**
 * Mapper for Tab class (XML).
 */
class TabsMapperVsdx extends VsdxMapperSection {

    private TabsCollection m_tabs;

    TabsMapperVsdx(Node parentNode, TabsCollection tabs, VsdxXmlHelper xmlHelper) {
        super(parentNode, xmlHelper);
        this.m_tabs = tabs;
    }

    @Override
    protected void readChildElements() throws Exception {
        NullableString element = new NullableString();
        element.setValue("");
        while (getXmlHelperR().readSectionElement(element, VsdxConst.SECTION)) {
            switch (element.getValue()) {
                case VsdxConst.ROW:
                    newTabs();
                    break;
                default:
                    // no action
            }
        }
    }

    void newTabs() throws Exception {
        TabCollection tabs = new TabCollection(getNode());
        tabs.setIX(getXmlHelperR().readAttributeInt(DGConst.IX, ShareConst.INT_DEFAULT));
        new TabMapperVsdx(tabs, getXmlHelperR()).load();
        m_tabs.add(tabs);
    }

}
