package org.aspose.diagram;

/**
 * Mapper for LineStyles class (Vsdx).
 */
class LineStylesMapperVsdx extends VsdxMapper {
    // Private fields
    private LineStyles m_LineStyles;

    // Public Constructors
    LineStylesMapperVsdx(LineStyles lineStyles, VsdxXmlHelper xmlHelper) {
        super(lineStyles.getNode(), xmlHelper);
        this.m_LineStyles = lineStyles;
    }

    // Protected methods
    @Override
    protected void readChildElements() throws Exception {
        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readElement(element, getNode().getNodeName())) { // some element exist
            if (element.getValue().equals(VsdxConst.Themes.FMT_SCHEME_LINE_STYLES)) {
                loadFmtSchemeLineStyles();
            } else if (element.getValue().equals(VsdxConst.Themes.FMT_CONNECTOR_SCHEME_LINE_STYLES)) {
                loadFmtConnectorSchemeLineStyles();
            }
        }
    }

    // Load
    void loadFmtSchemeLineStyles() throws Exception {
        new LineStyleCollectionMapperVsdx(m_LineStyles.getFmtSchemeLineStyles(), getXmlHelperR()).load();
    }

    void loadFmtConnectorSchemeLineStyles() throws Exception {
        new LineStyleCollectionMapperVsdx(m_LineStyles.getFmtConnectorSchemeLineStyles(), getXmlHelperR()).load();
    }
}
