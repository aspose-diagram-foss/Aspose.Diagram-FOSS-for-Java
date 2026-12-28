package org.aspose.diagram;

/**
 */
class ExpDocumentSettings {
    private DocumentSettings m_settings;
    private XmlTextWriter m_writer;

    ExpDocumentSettings(DocumentSettings settings, XmlTextWriter writer) {
        this.m_settings = settings;
        this.m_writer = writer;
    }

    void write() {
        m_writer.writeStartElement(DocSetConst.DOCUMENT_SETTINGS);
        saveAttributes();

        m_writer.writeElementValue(DocSetConst.GLUE_SETTINGS, (int) m_settings.getGlueSettings());
        m_writer.writeElementValue(DocSetConst.SNAP_SETTINGS, (int) m_settings.getSnapSettings());
        m_writer.writeElementValue(DocSetConst.SNAP_EXTENSIONS, (int) m_settings.getSnapExtensions());
        saveSnapAngles();
        m_writer.writeElementBool(DocSetConst.DYNAMIC_GRID_ENABLED, m_settings.getDynamicGridEnabled());
        m_writer.writeElementBool(DocSetConst.PROTECT_STYLES, m_settings.getProtectStyles());
        m_writer.writeElementBool(DocSetConst.PROTECT_SHAPES, m_settings.getProtectShapes());
        m_writer.writeElementBool(DocSetConst.PROTECT_MASTERS, m_settings.getProtectMasters());
        m_writer.writeElementBool(DocSetConst.PROTECT_BKGNDS, m_settings.getProtectBkgnds());
        m_writer.writeElementString(DocSetConst.CUSTOM_MENUS_FILE, m_settings.getCustomMenusFile());
        m_writer.writeElementString(DocSetConst.CUSTOM_TOOLBARS_FILE, m_settings.getCustomToolbarsFile());
        m_writer.writeElementValue(DocSetConst.ATTACHED_TOOLBARS, m_settings.getAttachedToolbars());

        m_writer.writeEndElement();
    }

    void saveSnapAngles() {
        if (!m_settings.getSnapAngles().isDefault()) {
            m_writer.writeStartElement(DocSetConst.SNAP_ANGLES);
            for (double value : m_settings.getSnapAngles()) {
                m_writer.writeElementValue(DocSetConst.SNAP_ANGLE, value);
            }
            m_writer.writeEndElement();
        }
    }

    private void saveAttributes() {
        m_writer.writeAttribute(DocSetConst.TOP_PAGE, m_settings.getTopPage());
        m_writer.writeAttribute(DocSetConst.DEFAULT_TEXT_STYLE, m_settings.getDefaultTextStyle());
        m_writer.writeAttribute(DocSetConst.DEFAULT_LINE_STYLE, m_settings.getDefaultLineStyle());
        m_writer.writeAttribute(DocSetConst.DEFAULT_FILL_STYLE, m_settings.getDefaultFillStyle());
        m_writer.writeAttribute(DocSetConst.DEFAULT_GUIDE_STYLE, m_settings.getDefaultGuideStyle());
    }
}
