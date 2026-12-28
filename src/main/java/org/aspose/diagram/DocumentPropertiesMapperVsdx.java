package org.aspose.diagram;

/**
 * Mapper for DocumentProperties class (Vsdx).
 */
class DocumentPropertiesMapperVsdx extends VsdxMapper {

    // private field
    private DocumentProperties m_dp;

    /**
     * Constructor.
     *
     * @param dp        DocumentProperties instance
     * @param xmlHelper VsdxXmlHelper instance
     */
    DocumentPropertiesMapperVsdx(DocumentProperties dp, VsdxXmlHelper xmlHelper) {
        super(dp.getNode(), xmlHelper);
        this.m_dp = dp;
    }

    @Override
    void load() {
        try {
            NullableString element = new NullableString();
            element.setValue("");


            if (getXmlHelperR().readElement(element) == false ||
                !(element.getValue().equals(VsdxConst.DOC_PROPERTIES) ||
                  element.getValue().equals(VsdxConst.DOC_CORE_PROPERTIES))) {
                Except.diagramException(Resource.getString("noexpelem", VsdxConst.DOC_PROPERTIES));
            }

            while (m_vsdxXmlHelperR.readElement(element, getNode().getNodeName())) {
                switch (element.getValue()) {
                    case DocPropConst.Vsdx.TITLE:
                        loadTitle();
                        break;
                    case DocPropConst.Vsdx.SUBJECT:
                        loadSubject();
                        break;
                    case DocPropConst.Vsdx.CREATOR:
                        loadCreator();
                        break;
                    case DocPropConst.Vsdx.KEYWORDS:
                        loadKeywords();
                        break;
                    case DocPropConst.Vsdx.TIME_PRINTED:
                        loadTimePrinted();
                        break;
                    case DocPropConst.Vsdx.TIME_CREATED:
                        loadTimeCreated();
                        break;
                    case DocPropConst.Vsdx.TIME_SAVED:
                        loadTimeSaved();
                        break;
                    case DocPropConst.Vsdx.CATEGORY:
                        loadCategory();
                        break;
                    case DocPropConst.Vsdx.LANGUAGE:
                        loadLanguage();
                        break;
                    case DocPropConst.Vsdx.DESC:
                        loadDesc();
                        break;
                    case DocPropConst.TEMPLATE:
                        loadTemplate();
                        break;
                    case DocPropConst.MANAGER:
                        loadManager();
                        break;
                    case DocPropConst.COMPANY:
                        loadCompany();
                        break;
                    case DocPropConst.HYPERLINK_BASE:
                        loadHyperlinkBase();
                        break;
                    default:
                        // unknown element – ignore
                        break;
                }
            }
        } finally {
            getXmlHelperR().dispose();
        }
    }

    // ------------------------------------------------------------------------
    // Load helper methods
    // ------------------------------------------------------------------------

    void loadTitle() {
        m_dp.setTitle(getXmlHelperR().readTextValue());
    }

    void loadSubject() {
        m_dp.setSubject(getXmlHelperR().readTextValue());
    }

    void loadCreator() {
        m_dp.setCreator(getXmlHelperR().readTextValue());
    }

    void loadManager() {
        m_dp.setManager(getXmlHelperR().readTextValue());
    }

    void loadLanguage() {
        m_dp.setLanguage(getXmlHelperR().readTextValue());
    }

    void loadCompany() {
        m_dp.setCompany(getXmlHelperR().readTextValue());
    }

    void loadCategory() {
        m_dp.setCategory(getXmlHelperR().readTextValue());
    }

    void loadKeywords() {
        m_dp.setKeywords(getXmlHelperR().readTextValue());
    }

    void loadHyperlinkBase() {
        m_dp.setHyperlinkBase(getXmlHelperR().readTextValue()); // ReadAttribute(DocPropConst.href, m_dp.HyperlinkBase);
    }

    void loadTemplate() {
        m_dp.setTemplate(getXmlHelperR().readTextValue());
    }

    void loadTimeCreated() {
        m_dp.setTimeCreated(getXmlHelperR().readDateTimeUTCValue(m_dp.getTimeCreated()));
    }

    void loadTimeSaved() {
        m_dp.setTimeSaved(getXmlHelperR().readDateTimeUTCValue(m_dp.getTimeSaved()));
    }

    void loadTimePrinted() {
        m_dp.setTimePrinted(getXmlHelperR().readDateTimeUTCValue(m_dp.getTimePrinted()));
    }

    void loadDesc() {
        m_dp.setDesc(getXmlHelperR().readTextValue());
    }

  
}
