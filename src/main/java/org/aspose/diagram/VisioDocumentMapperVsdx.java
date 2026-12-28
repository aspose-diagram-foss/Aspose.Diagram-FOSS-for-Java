package org.aspose.diagram;

/**
 */
class VisioDocumentMapperVsdx extends VsdxMapper {
    private Diagram m_diagram;

    VisioDocumentMapperVsdx(Diagram diagram, VsdxXmlHelperR vsdxXmlHelper) {
        super(diagram.getNode(), vsdxXmlHelper);
        this.m_diagram = diagram;

        initBuiltInFonts();
    }

    private void initBuiltInFonts() {
        String[] fontNames = new String[]{
                "Arial Unicode MS",
                "Symbol",
                "Calibri", // J50073 FontName=="0"
                "Wingdings"
        };
        for (String fontName : fontNames) {
            Font font = new Font(m_diagram.getFonts().getNode());
            font.setName(fontName);
            font.setID(m_diagram.getFonts().add(font) + 1);
        }
    }

    @Override
    protected void readChildElements() throws Exception {
        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readElement(element, getNode().getNodeName())) {
            if (element.getValue().equals(DocSetConst.DOCUMENT_SETTINGS)) {
                loadDocumentSettings();
            } else if (element.getValue().equals(DiagramConst.COLORS)) {
                loadColors();
            } else if (element.getValue().equals(DiagramConst.COLOR_ENTRY)) {
                loadColorEntry();
            } else if (element.getValue().equals(DiagramConst.FACE_NAMES)) {
                loadFaceNames();
            } else if (element.getValue().equals(DiagramConst.FACE_NAME)) {
                loadFaceName();
            } else if (element.getValue().equals(DiagramConst.STYLE_SHEETS)) {
                loadStyleSheets();
            } else if (element.getValue().equals(DiagramConst.DOCUMENT_SHEET)) {
                loadDocumentSheet();
            } else if (element.getValue().equals(DiagramConst.EVENT_LIST)) {
                loadEventList();
            } else if (element.getValue().equals(EventItemConst.EVENT_ITEM)) {
                loadEventItem();
            } else if (element.getValue().equals(DiagramConst.HEADER_FOOTER)) {
                loadHeaderFooter();
            }
        }
    }

    @Override
    void load() throws Exception {
        try {
            NullableString element = new NullableString();
            element.setValue("");
            if (!getXmlHelperR().readElement(element) ||
                    !element.getValue().equals(DiagramConst.DOCUMENT)) {
                Except.diagramException(Resource.getString("noexpelem", DiagramConst.DOCUMENT));
            }
            super.load();
        } finally {
            getXmlHelperR().dispose();
        }
    }

    void loadDocumentSettings() throws Exception {
        new DocumentSettingMapperVsdx(m_diagram.getDocumentSettings(), m_vsdxXmlHelperR).load();
    }

    void loadColors() {
        // No implementation in original source
    }

    void loadColorEntry() {
        int colorIX = getXmlHelperR().readAttributeInt(DiagramConst.IX, ShareConst.INT_DEFAULT);
        ColorEntry colorEntry = m_diagram.getColors().getColorEntry(colorIX);
        if (colorEntry == null) {
            colorEntry = new ColorEntry(m_diagram.getColors().getNode());
            colorEntry.setIX(colorIX);
            m_diagram.getColors().add(colorEntry);
        }
        colorEntry.setColor(MiscUtils.colorFromString(
                getXmlHelperR().readAttribute(DiagramConst.RGB, ShareConst.COLOR_RGB)));
    }

    void loadFaceNames() {
        // No implementation in original source
    }

    void loadFaceName() throws Exception {
        Font font = new Font(m_diagram.getFonts().getNode());
        new FontMapperVsdx(font, m_vsdxXmlHelperR).load();
        if (m_diagram.getFonts().getFontByName(font.getName()) == null) {
            font.setID(m_diagram.getFonts().add(font) + 1);
        }
    }

    void loadStyleSheets() throws Exception {
        new StyleSheetsMapperVsdx(m_diagram, m_diagram.getStyleSheets(), m_vsdxXmlHelperR).load();
    }

    void loadDocumentSheet() throws Exception {
        new DocumentSheetMapperVsdx(m_diagram, m_vsdxXmlHelperR).load();
    }

    void loadHeaderFooter() throws Exception {
        new HeaderFooterMapperVsdx(m_diagram.getHeaderFooter(), m_vsdxXmlHelperR).load();
    }

    void loadEventList() {
        // No implementation in original source
    }

    void loadEventItem() throws Exception {
        EventItem eventItem = new EventItem(m_diagram.getEventItems().getNode());
        new EventItemMapperVsdx(eventItem, m_vsdxXmlHelperR).load();
        m_diagram.getEventItems().add(eventItem);
    }
}
