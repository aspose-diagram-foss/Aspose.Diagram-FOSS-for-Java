package org.aspose.diagram;

/**
 * Mapper for IssueSet class (XML).
 */
class IssueMapperXML extends XMLMapper {

    // Private fields
    private Issue m_Issue;

    // Public Constructors
    IssueMapperXML(Issue issue, XMLHelper xmlHelper) {
        super(issue.getNode(), xmlHelper);
        this.m_Issue = issue;
    }

    // Protected methods

    @Override
    protected void readChildElements() {
        NullableString element = new NullableString();

        while (getXmlHelperR().readElement(element, ValidationConst.ISSUE)) {
            switch (element.getValue()) {
                case ValidationConst.ISSUE_TARGET:
                    loadIssueTarget();
                    break;
                case ValidationConst.RULE_INFO:
                    loadRuleInfo();
                    break;
                default:
                    // no action
                    break;
            }
        }
    }

    @Override
    protected void saveChildElements() {
        saveIssueTarget(ValidationConst.ISSUE_TARGET);
        saveRuleInfo(ValidationConst.RULE_INFO);
    }

    @Override
    protected void readAttributes() {
        m_Issue.setID(getXmlHelperR().readAttributeLong(ValidationConst.ID, m_Issue.getID()));
        m_Issue.setIgnored(getXmlHelperR().readAttributeBool(ValidationConst.IGNORED, m_Issue.getIgnored()));
    }

    @Override
    void save() {
        if (!getNode().isDefault()) {
            getXmlHelperW().writeElementStart(getNode().getNodeName(), Ns.NS2010);
            saveAttributes();
            saveChildElements();
            getXmlHelperW().writeElementEnd();
        }
    }

    @Override
    protected void saveAttributes() {
        getXmlHelperW().writeAttribute(ValidationConst.ID, m_Issue.getID());
        getXmlHelperW().writeAttributeBool(ValidationConst.IGNORED, m_Issue.getIgnored());
    }

    // Private Methods

    void loadIssueTarget() {
        m_Issue.getIssueTarget().setPageId(
                getXmlHelperR().readAttributeLong(ValidationConst.PAGE_ID,
                        m_Issue.getIssueTarget().getPageId()));
        m_Issue.getIssueTarget().setShapeId(
                getXmlHelperR().readAttributeLong(ValidationConst.SHAPE_ID,
                        m_Issue.getIssueTarget().getShapeId()));
    }

    void loadRuleInfo() {
        m_Issue.getRuleInfo().setRuleSetId(
                getXmlHelperR().readAttributeLong(ValidationConst.RULE_SET_ID,
                        m_Issue.getRuleInfo().getRuleSetId()));
        m_Issue.getRuleInfo().setRuleId(
                getXmlHelperR().readAttributeLong(ValidationConst.RULE_ID,
                        m_Issue.getRuleInfo().getRuleId()));
    }

    void saveIssueTarget(String element) {
        if (!m_Issue.getIssueTarget().isDefault()) {
            getXmlHelperW().writeElementStart(ValidationConst.ISSUE_TARGET, Ns.NS2010);
            getXmlHelperW().writeAttribute(ValidationConst.PAGE_ID, m_Issue.getIssueTarget().getPageId());
            getXmlHelperW().writeAttribute(ValidationConst.SHAPE_ID, m_Issue.getIssueTarget().getShapeId());
            getXmlHelperW().writeElementEnd();
        }
    }

    void saveRuleInfo(String element) {
        if (!m_Issue.getRuleInfo().isDefault()) {
            getXmlHelperW().writeElementStart(ValidationConst.RULE_INFO, Ns.NS2010);
            getXmlHelperW().writeAttribute(ValidationConst.RULE_SET_ID, m_Issue.getRuleInfo().getRuleSetId());
            getXmlHelperW().writeAttribute(ValidationConst.RULE_ID, m_Issue.getRuleInfo().getRuleId());
            getXmlHelperW().writeElementEnd();
        }
    }
}
