package org.aspose.diagram;

/**
 * Mapper for Master class (Vsdx).
 */
class MasterMapperVsdx extends VsdxMapper {
    // Private fields
    private Master m_Master;
    private Diagram m_diagram;

    // Public constructor
    MasterMapperVsdx(Diagram diagram, Master master, VsdxXmlHelper xmlHelper) {
        super(master.getNode(), xmlHelper);
        this.m_Master = master;
        this.m_diagram = diagram;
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
            } else if (element.getValue().equals(MasterConst.ICON)) {
                loadIcon();
            }
        }
    }

    @Override
    protected void readAttributes() {
        m_Master.setID(getXmlHelperR().readAttributeInt(MasterConst.ID, m_Master.getID()));
        m_Master.setBaseID(getXmlHelperR().readAttributeGuid(MasterConst.BASE_ID, m_Master.getBaseID()));

        m_Master.setUniqueID(getXmlHelperR().readAttributeGuid(MasterConst.UNIQUE_ID, m_Master.getUniqueID()));
        m_Master.setMatchByName(getXmlHelperR().readAttributeBool(MasterConst.MATCH_BY_NAME, m_Master.getMatchByName()));

        m_Master.setName(getXmlHelperR().readAttribute(MasterConst.NAME, m_Master.getName()));
        m_Master.setNameU(getXmlHelperR().readAttribute(MasterConst.NAME_U, m_Master.getNameU()));

        m_Master.setIconSize(getXmlHelperR().readAttributeInt(MasterConst.ICON_SIZE, m_Master.getIconSize()));
        m_Master.setPatternFlags(getXmlHelperR().readAttributeInt(MasterConst.PATTERN_FLAGS, m_Master.getPatternFlags()));

        m_Master.setPrompt(getXmlHelperR().readAttribute(MasterConst.PROMPT, m_Master.getPrompt()));
        m_Master.setHidden(getXmlHelperR().readAttributeBool(MasterConst.HIDDEN, m_Master.getHidden()));

        m_Master.setIconUpdate(getXmlHelperR().readAttributeBool(MasterConst.ICON_UPDATE, m_Master.getIconUpdate()));
        m_Master.setAlignName(getXmlHelperR().readAttributeInt(MasterConst.ALIGN_NAME, m_Master.getAlignName()));
        m_Master.setMasterType(getXmlHelperR().readAttributeInt(MasterConst.MASTER_TYPE, m_Master.getMasterType()));
    }

    void loadPageSheet() throws Exception {
        new PageSheetMapperVsdx(this.m_diagram, this.m_Master.getPageSheet(), getXmlHelperR()).load();
    }

    void loadIcon() {
        m_Master.setIcon(getXmlHelperR().readBase64Value());
    }

    void loadRelId() {
        m_Master.setRelId(getXmlHelperR().readAttribute(VsdxConst.REL_ID, ""));
    }
}
