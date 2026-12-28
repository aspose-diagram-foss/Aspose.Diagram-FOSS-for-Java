package org.aspose.diagram;

/**
 * Mapper for RuleSet class (XML).
 */
class RuleSetMapperXML extends XMLMapper {
    private RuleSet m_RuleSet;
    private XMLHelper m_xmlHelper;

    RuleSetMapperXML(RuleSet ruleSet, XMLHelper xmlHelper) {
        super(ruleSet.getNode(), xmlHelper);
        this.m_RuleSet = ruleSet;
        this.m_xmlHelper = xmlHelper;
    }

    @Override
    protected void readAttributes() {
        m_RuleSet.setID(getXmlHelperR().readAttributeLong(ValidationConst.ID, m_RuleSet.getID()));
        m_RuleSet.setNameU(getXmlHelperR().readAttribute(ValidationConst.NAME_U, m_RuleSet.getNameU()));
        m_RuleSet.setName(getXmlHelperR().readAttribute(ValidationConst.NAME, m_RuleSet.getName()));
        m_RuleSet.setDescription(getXmlHelperR().readAttribute(ValidationConst.DESCRIPTION, m_RuleSet.getDescription()));
        m_RuleSet.setEnabled(getXmlHelperR().readAttributeBool(ValidationConst.ENABLED, m_RuleSet.getEnabled()));
    }

    @Override
    protected void readChildElements() {
        NullableString element = new NullableString();

        while (getXmlHelperR().readElement(element, ValidationConst.RULE_SET)) {
            switch (element.getValue()) {
                case ValidationConst.RULE_SET_FLAGS:
                    loadRuleSetFlags();
                    break;
                case ValidationConst.RULE:
                    loadRule();
                    break;
                default:
                    // no action
                    break;
            }
        }
    }

    @Override
    protected void saveChildElements() {
        saveRuleSetFlags(ValidationConst.RULE_SET_FLAGS);
        saveRule(ValidationConst.RULE);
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
        getXmlHelperW().writeAttribute(ValidationConst.ID, m_RuleSet.getID());
        getXmlHelperW().writeAttribute(ValidationConst.NAME_U, m_RuleSet.getNameU());
        getXmlHelperW().writeAttribute(ValidationConst.NAME, m_RuleSet.getName());
        getXmlHelperW().writeAttribute(ValidationConst.DESCRIPTION, m_RuleSet.getDescription());
        getXmlHelperW().writeAttributeBool(ValidationConst.ENABLED, m_RuleSet.getEnabled());
    }

    void loadRuleSetFlags() {
        m_RuleSet.setRuleSetFlags(getXmlHelperR().readAttributeBool(ValidationConst.HIDDEN, m_RuleSet.getRuleSetFlags()));
    }

    void loadRule() {
        Rule rule = new Rule(m_RuleSet.getNode());
        new RuleMapperXML(rule, m_xmlHelper).load();
        m_RuleSet.getRules().add(rule);
    }

    void saveRuleSetFlags(String element) {
        if (m_RuleSet.getRuleSetFlags() != ShareConst.BOOL_DEFAULT) {
            getXmlHelperW().writeElementStart(element, Ns.NS2010);
            getXmlHelperW().writeAttributeBool(ValidationConst.HIDDEN, m_RuleSet.getRuleSetFlags());
            getXmlHelperW().writeElementEnd();
        }
    }

    void saveRule(String element) {
        for (Rule rule : m_RuleSet.getRules()) {
            new RuleMapperXML(rule, m_xmlHelper).save();
        }
    }
}
