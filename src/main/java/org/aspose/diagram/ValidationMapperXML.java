package org.aspose.diagram;

import java.util.Date;

/**
 * Mapper for Validation class (XML).
 */
class ValidationMapperXML extends XMLMapper {

    private Validation m_Validation;
    private XMLHelper m_xmlHelper;

    ValidationMapperXML(Validation validation, XMLHelper xmlHelper) {
        super(validation.getNode(), xmlHelper);
        this.m_Validation = validation;
        this.m_xmlHelper = xmlHelper;
    }

    @Override
    protected void readChildElements() {
        NullableString element = new NullableString();

        while (getXmlHelperR().readElement(element, DiagramConst.VALIDATION)) {
            String value = element.getValue();
            if (value == null) {
                continue;
            }
            switch (value) {
                case ValidationConst.VALIDATION_PROPERTIES:
                    loadValidationProperties();
                    break;
                case ValidationConst.RULE_SET:
                    loadRuleSet();
                    break;
                case ValidationConst.ISSUE:
                    loadIssue();
                    break;
                default:
                    // unknown element – ignore
                    break;
            }
        }
    }

    @Override
    protected void saveChildElements() {
        saveValidationProperties(ValidationConst.VALIDATION_PROPERTIES);
        saveRuleSets(ValidationConst.RULE_SETS);
        saveIssues(ValidationConst.ISSUES);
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


    void loadValidationProperties() {
        m_Validation.getValidationProperties().setLastValidated(
                getXmlHelperR().readAttributeDateTime(
                        ValidationConst.LAST_VALIDATED,
                        m_Validation.getValidationProperties().getLastValidated()));
        m_Validation.getValidationProperties().setShowIgnored(
                getXmlHelperR().readAttributeBool(
                        ValidationConst.SHOW_IGNORED,
                        m_Validation.getValidationProperties().getShowIgnored()));
    }

    void loadRuleSets() {
    }

    void loadRuleSet() {
        RuleSet ruleSet = new RuleSet(m_Validation.getRuleSets().getNode());
        new RuleSetMapperXML(ruleSet, m_xmlHelper).load();
        m_Validation.getRuleSets().add(ruleSet);
    }

    void loadIssues() {
    }

    void loadIssue() {
        Issue issue = new Issue(m_Validation.getIssues().getNode());
        new IssueMapperXML(issue, m_xmlHelper).load();
        m_Validation.getIssues().add(issue);
    }



    void saveValidationProperties(String element) {
        Date lastValidated = m_Validation.getValidationProperties().getLastValidated();
        int showIgnored = m_Validation.getValidationProperties().getShowIgnored();
        if (lastValidated != ShareConst.dateDefault || showIgnored != ShareConst.BOOL_DEFAULT) {
            getXmlHelperW().writeElementStart(element, Ns.NS2010);
            getXmlHelperW().writeAttribute(ValidationConst.LAST_VALIDATED, lastValidated);
            getXmlHelperW().writeAttributeBool(ValidationConst.SHOW_IGNORED, showIgnored);
            getXmlHelperW().writeElementEnd();
        }
    }

    void saveRuleSets(String element) {
        if (!m_Validation.getRuleSets().isDefault()) {
            getXmlHelperW().writeElementStart(element, Ns.NS2010);
            saveRuleSet();
            getXmlHelperW().writeElementEnd();
        }
    }

    void saveRuleSet() {
        for (RuleSet ruleSet : m_Validation.getRuleSets()) {
            new RuleSetMapperXML(ruleSet, m_xmlHelper).save();
        }
    }

    void saveIssues(String element) {
        if (!m_Validation.getIssues().isDefault()) {
            getXmlHelperW().writeElementStart(element, Ns.NS2010);
            saveIssue();
            getXmlHelperW().writeElementEnd();
        }
    }

    void saveIssue() {
        for (Issue issue : m_Validation.getIssues()) {
            new IssueMapperXML(issue, m_xmlHelper).save();
        }
    }
}
