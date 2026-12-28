package org.aspose.diagram;

/**
 * Mapper for Rule class (XML).
 */
class RuleMapperXML extends XMLMapper {
    private Rule m_Rule;

    RuleMapperXML(Rule rule, XMLHelper xmlHelper) {
        super(rule.getNode(), xmlHelper);
        this.m_Rule = rule;
    }

    @Override
    protected void readChildElements() {
        NullableString element = new NullableString();

        while (getXmlHelperR().readElement(element, ValidationConst.RULE)) {
            String value = element.getValue();
            if (ValidationConst.RULE_FILTER.equals(value)) {
                loadRuleFilter();
            } else if (ValidationConst.RULE_TEST.equals(value)) {
                loadRuleTest();
            }
        }
    }

    @Override
    protected void saveChildElements() {
        saveRuleFilter(ValidationConst.RULE_FILTER);
        saveRuleTest(ValidationConst.RULE_TEST);
    }

    @Override
    protected void readAttributes() {
        m_Rule.setID(getXmlHelperR().readAttributeLong(ValidationConst.ID, m_Rule.getID()));
        m_Rule.setNameU(getXmlHelperR().readAttribute(ValidationConst.NAME_U, m_Rule.getNameU()));
        m_Rule.setCategory(getXmlHelperR().readAttribute(ValidationConst.CATEGORY, m_Rule.getCategory()));
        m_Rule.setDescription(getXmlHelperR().readAttribute(ValidationConst.DESCRIPTION, m_Rule.getDescription()));
        m_Rule.setRuleTarget(getXmlHelperR().readAttributeInt(ValidationConst.RULE_TARGET, m_Rule.getRuleTarget()));
        m_Rule.setIgnored(getXmlHelperR().readAttributeBool(ValidationConst.IGNORED, m_Rule.getIgnored()));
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
        getXmlHelperW().writeAttribute(ValidationConst.ID, m_Rule.getID());
        getXmlHelperW().writeAttribute(ValidationConst.NAME_U, m_Rule.getNameU());
        getXmlHelperW().writeAttribute(ValidationConst.CATEGORY, m_Rule.getCategory());
        getXmlHelperW().writeAttribute(ValidationConst.DESCRIPTION, m_Rule.getDescription());
        getXmlHelperW().writeAttribute(ValidationConst.RULE_TARGET, m_Rule.getRuleTarget());
        getXmlHelperW().writeAttributeBool(ValidationConst.IGNORED, m_Rule.getIgnored());
    }

    void loadRuleFilter() {
        RuleValue filter = m_Rule.getRuleFilter();
        filter.setFormula(getXmlHelperR().readAttribute(ValidationConst.FORMULA, filter.getFormula()));
        filter.setValue(getXmlHelperR().readTextValue());
    }

    void loadRuleTest() {
        RuleValue test = m_Rule.getRuleTest();
        test.setFormula(getXmlHelperR().readAttribute(ValidationConst.FORMULA, test.getFormula()));
        test.setValue(getXmlHelperR().readTextValue());
    }

    void saveRuleFilter(String element) {
        RuleValue filter = m_Rule.getRuleFilter();
        if (!ShareConst.EMPTY.equals(filter.getValue())) {
            getXmlHelperW().writeElementStart(element, Ns.NS2010);
            getXmlHelperW().writeAttribute(ValidationConst.FORMULA, filter.getFormula());
            getXmlHelperW().writeElementValue(filter.getValue());
            getXmlHelperW().writeElementEnd();
        }
    }

    void saveRuleTest(String element) {
        RuleValue test = m_Rule.getRuleTest();
        if (!ShareConst.EMPTY.equals(test.getValue())) {
            getXmlHelperW().writeElementStart(element, Ns.NS2010);
            getXmlHelperW().writeAttribute(ValidationConst.FORMULA, test.getFormula());
            getXmlHelperW().writeElementValue(test.getValue());
            getXmlHelperW().writeElementEnd();
        }
    }
}
