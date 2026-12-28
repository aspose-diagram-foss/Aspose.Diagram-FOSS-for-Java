package org.aspose.diagram;

/**
 */
class DocumentSettingMapperVsdx extends VsdxMapper {
    private DocumentSettings m_ds;

    DocumentSettingMapperVsdx(DocumentSettings ds, VsdxXmlHelperR vsdxXmlHelper) {
        super(ds.getNode(), vsdxXmlHelper);
        this.m_ds = ds;
    }

    @Override
    protected void readChildElements() {
        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readElement(element, getNode().getNodeName())) {
            String value = element.getValue();
            if (value == null) {
                continue;
            }
            switch (value) {
                case DocSetConst.GLUE_SETTINGS:
                    loadGlueSettings();
                    break;
                case DocSetConst.SNAP_SETTINGS:
                    loadSnapSettings();
                    break;
                case DocSetConst.SNAP_EXTENSIONS:
                    loadSnapExtensions();
                    break;
                case DocSetConst.SNAP_ANGLE:
                    loadSnapAngle();
                    break;
                case DocSetConst.DYNAMIC_GRID_ENABLED:
                    loadDynamicGridEnabled();
                    break;
                case DocSetConst.PROTECT_STYLES:
                    loadProtectStyles();
                    break;
                case DocSetConst.PROTECT_SHAPES:
                    loadProtectShapes();
                    break;
                case DocSetConst.PROTECT_MASTERS:
                    loadProtectMasters();
                    break;
                case DocSetConst.PROTECT_BKGNDS:
                    loadProtectBkgnds();
                    break;
                case DocSetConst.CUSTOM_MENUS_FILE:
                    loadCustomMenusFile();
                    break;
                case DocSetConst.CUSTOM_TOOLBARS_FILE:
                    loadCustomToolbarsFile();
                    break;
                case DocSetConst.ATTACHED_TOOLBARS:
                    loadAttachedToolbars();
                    break;
                default:
                    // unknown element – ignore
                    break;
            }
        }
    }

    @Override
    protected void readAttributes() {
        m_ds.setTopPage(getXmlHelperR().readAttributeInt(DocSetConst.TOP_PAGE, m_ds.getTopPage()));
        m_ds.setDefaultTextStyle(getXmlHelperR().readAttributeInt(DocSetConst.DEFAULT_TEXT_STYLE, m_ds.getDefaultTextStyle()));
        m_ds.setDefaultLineStyle(getXmlHelperR().readAttributeInt(DocSetConst.DEFAULT_LINE_STYLE, m_ds.getDefaultLineStyle()));
        m_ds.setDefaultFillStyle(getXmlHelperR().readAttributeInt(DocSetConst.DEFAULT_FILL_STYLE, m_ds.getDefaultFillStyle()));
        m_ds.setDefaultGuideStyle(getXmlHelperR().readAttributeInt(DocSetConst.DEFAULT_GUIDE_STYLE, m_ds.getDefaultGuideStyle()));
    }

    // -------------------------------------------------------------------------
    // Load methods
    // -------------------------------------------------------------------------

    void loadGlueSettings() {
        m_ds.setGlueSettings(getXmlHelperR().readIntValue());
    }

    void loadSnapSettings() {
        m_ds.setSnapSettings(getXmlHelperR().readIntValue());
    }

    void loadSnapExtensions() {
        m_ds.setSnapExtensions(getXmlHelperR().readIntValue());
    }

    void loadSnapAngles() {
        // No implementation in original source
    }

    void loadSnapAngle() {
        double value = getXmlHelperR().readDoubleValue();
        m_ds.getSnapAngles().add(value);
    }

    void loadDynamicGridEnabled() {
        m_ds.setDynamicGridEnabled(getXmlHelperR().readBoolValue());
    }

    void loadProtectStyles() {
        m_ds.setProtectStyles(getXmlHelperR().readBoolValue());
    }

    void loadProtectShapes() {
        m_ds.setProtectShapes(getXmlHelperR().readBoolValue());
    }

    void loadProtectMasters() {
        m_ds.setProtectMasters(getXmlHelperR().readBoolValue());
    }

    void loadProtectBkgnds() {
        m_ds.setProtectBkgnds(getXmlHelperR().readBoolValue());
    }

    void loadCustomMenusFile() {
        m_ds.setCustomMenusFile(getXmlHelperR().readTextValue());
    }

    void loadCustomToolbarsFile() {
        m_ds.setCustomToolbarsFile(getXmlHelperR().readTextValue());
    }

    void loadAttachedToolbars() {
        m_ds.setAttachedToolbars(getXmlHelperR().readBase64Value());
    }
}
