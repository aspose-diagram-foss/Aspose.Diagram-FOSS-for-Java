package org.aspose.diagram;

/**
 * Mapper for Page object.
 */
class PageMapperVsdx extends VsdxMapper {
    // Private fields
    private Page m_Page;
    private Diagram m_diagram;

    /**
     * Constructor.
     *
     * @param diagram   the diagram instance
     * @param page      the page instance
     * @param xmlHelper the XML helper
     */
    PageMapperVsdx(Diagram diagram, Page page, VsdxXmlHelper xmlHelper) {
        super(page.getNode(), xmlHelper);
        this.m_diagram = diagram;
        this.m_Page = page;
    }

    @Override
    protected void readChildElements() throws Exception {
        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readElement(element, getNode().getNodeName())) {
            if (element.getValue().equals(PageSheetConst.PAGE_SHEET)) {
                loadPageSheet();
            } else if (element.getValue().equals(VsdxConst.REL)) {
                loadRelId();
            }
        }
    }

    @Override
    protected void readAttributes() {
        m_Page.setID(getXmlHelperR().readAttributeInt(PageConst.ID, m_Page.getID()));
        m_Page.setName(getXmlHelperR().readAttribute(PageConst.NAME, m_Page.getName()));
        m_Page.setNameU(getXmlHelperR().readAttribute(PageConst.NAME_U, m_Page.getNameU()));
        m_Page.setBackground(getXmlHelperR().readAttributeBool(PageConst.BACKGROUND, m_Page.getBackground()));
        m_Page.setBackPageID(getXmlHelperR().readAttributeInt(PageConst.BACK_PAGE, ShareConst.INT_DEFAULT_));
        m_Page.setViewScale(getXmlHelperR().readAttributeDouble(PageConst.VIEW_SCALE, m_Page.getViewScale()));
        m_Page.setViewCenterX(getXmlHelperR().readAttributeDouble(PageConst.VIEW_CENTER_X, m_Page.getViewCenterX()));
        m_Page.setViewCenterY(getXmlHelperR().readAttributeDouble(PageConst.VIEW_CENTER_Y, m_Page.getViewCenterY()));
        m_Page.setReviewerID(getXmlHelperR().readAttributeInt(PageConst.REVIEWER_ID, m_Page.getReviewerID()));
    }

    /**
     * Loads the page sheet and associated theme.
     * @throws Exception 
     */
    void loadPageSheet() throws Exception {
        new PageSheetMapperVsdx(m_diagram, m_Page.getPageSheet(), getXmlHelperR()).load();
        m_Page.setTheme(m_diagram.getThemes().getThemeByThemeProps(m_Page.getPageSheet().getThemeProps()));
    }

    /**
     * Loads the relationship identifier.
     */
    void loadRelId() {
        m_Page.setRelId(getXmlHelperR().readAttribute(VsdxConst.REL_ID, ""));
    }
}
