package org.aspose.diagram;

/**
 * Mapper for StyleSheet class (Vsdx).
 */
class StyleSheetMapperVsdx extends VsdxMapperDiagram {

    // Private fields
    private StyleSheet m_StyleSheet;
    private Diagram m_diagram;

    // Public Constructors
    StyleSheetMapperVsdx(Diagram diagram, StyleSheet styleSheet, VsdxXmlHelper xmlHelper) {
        super(styleSheet.getNode(), xmlHelper); 
        this.m_diagram = diagram;
        this.m_StyleSheet = styleSheet;
    }

    // Protected methods
    @Override
    protected void readChildElements() throws Exception {
        StylePropMapperVsdx stylePropv = new StylePropMapperVsdx(m_StyleSheet.getStyleProp(), m_vsdxXmlHelperR);
        LineMapperVsdx linev = new LineMapperVsdx(m_StyleSheet.getLine(), m_vsdxXmlHelperR);
        FillMapperVsdx fillv = new FillMapperVsdx(m_StyleSheet.getFill(), getXmlHelperR());

        GradientLineMapperVsdx gradientLinev = new GradientLineMapperVsdx(m_StyleSheet.getLine(), getXmlHelperR());
        GradientFillMapperVsdx gradientFillv = new GradientFillMapperVsdx(m_StyleSheet.getFill(), getXmlHelperR());
        GroupMapperVsdx groupv = new GroupMapperVsdx(m_StyleSheet.getGroup(), getXmlHelperR());
        EventMapperVsdx eventv = new EventMapperVsdx(m_StyleSheet.getEvent(), getXmlHelperR());
        HelpMapperVsdx helpv = new HelpMapperVsdx(m_StyleSheet.getHelp(), getXmlHelperR());
        LayoutMapperVsdx layoutv = new LayoutMapperVsdx(m_StyleSheet.getLayout(), getXmlHelperR());
        TextBlockMapperVsdx textblockv = new TextBlockMapperVsdx(m_StyleSheet.getTextBlock(), getXmlHelperR());
        ThemePropsMapperVsdx themev = new ThemePropsMapperVsdx(m_StyleSheet.getThemeProps(), getXmlHelperR());
        MiscMapperVsdx miscv = new MiscMapperVsdx(m_StyleSheet.getMisc(), getXmlHelperR());
        ImageMapperVsdx imagev = new ImageMapperVsdx(m_StyleSheet.getImage(), getXmlHelperR());
        ProtectionMapperVsdx protectionv = new ProtectionMapperVsdx(m_StyleSheet.getProtection(), getXmlHelperR());
        RulerGridMapperVsdx rulerv = new RulerGridMapperVsdx(m_StyleSheet.getRulerGrid(), getXmlHelperR());
        PageLayoutMapperVsdx pagelayoutv = new PageLayoutMapperVsdx(m_StyleSheet.getPageLayout(), getXmlHelperR());

        PrintPropsMapperVsdx printv = new PrintPropsMapperVsdx(m_StyleSheet.getPrintProps(), getXmlHelperR());

        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readCellElement(element, getNode().getNodeName())) { // some element exist
            stylePropv.loadChildElements(element.getValue());
            linev.loadChildElements(element.getValue());
            fillv.loadChildElements(element.getValue());
            gradientLinev.loadChildElements(element.getValue());
            gradientFillv.loadChildElements(element.getValue());
            groupv.loadChildElements(element.getValue());
            eventv.loadChildElements(element.getValue());
            helpv.loadChildElements(element.getValue());
            layoutv.loadChildElements(element.getValue());
            textblockv.loadChildElements(element.getValue());
            themev.loadChildElements(element.getValue());
            miscv.loadChildElements(element.getValue());
            imagev.loadChildElements(element.getValue());
            protectionv.loadChildElements(element.getValue());
            rulerv.loadChildElements(element.getValue());
            pagelayoutv.loadChildElements(element.getValue());
            printv.loadChildElements(element.getValue());
            switch (element.getValue()) {
                case DGConst.CharConst.CHAR_VSDX:
                    loadChars();
                    break;
                case DGConst.ParaConst.PARA_VSDX:
                    loadParas();
                    break;
                case DGConst.TabsConst.TABS:
                    loadTabs();
                    break;
            }
        }
    }

    @Override
    protected void readAttributes() {
        m_StyleSheet.setID(getXmlHelperR().readAttributeInt(StyleSheetConst.ID, m_StyleSheet.getID()));
        m_StyleSheet.setName(getXmlHelperR().readAttribute(StyleSheetConst.NAME, m_StyleSheet.getName()));
        m_StyleSheet.setNameU(getXmlHelperR().readAttribute(StyleSheetConst.NAME_U, m_StyleSheet.getNameU()));
        m_StyleSheet.setFillStyle_(getXmlHelperR().readAttributeInt(StyleSheetConst.FILL_STYLE, m_StyleSheet.getFillStyle_()));
        m_StyleSheet.setLineStyle_(getXmlHelperR().readAttributeInt(StyleSheetConst.LINE_STYLE, m_StyleSheet.getLineStyle_()));
        m_StyleSheet.setTextStyle_(getXmlHelperR().readAttributeInt(StyleSheetConst.TEXT_STYLE, m_StyleSheet.getTextStyle_()));
    }


    // Load
    void loadPrintProps() throws Exception {
        new PrintPropsMapperVsdx(m_StyleSheet.getPrintProps(), m_vsdxXmlHelperR).load();
    }

    void loadChars() throws Exception {
        new CharsMapperVsdx(m_StyleSheet.getNode(), m_diagram, m_StyleSheet.getChars(), m_vsdxXmlHelperR).load();
    }

    void loadParas() throws Exception {
        new ParasMapperVsdx(m_StyleSheet.getNode(), m_StyleSheet.getParas(), m_diagram, m_vsdxXmlHelperR).load();
    }

    void loadTabs() throws Exception {
        new TabsMapperVsdx(m_StyleSheet.getNode(), m_StyleSheet.getTabsCollection(), m_vsdxXmlHelperR).load();
    }

}
