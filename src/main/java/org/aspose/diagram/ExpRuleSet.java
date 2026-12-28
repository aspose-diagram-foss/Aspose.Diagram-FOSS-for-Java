package org.aspose.diagram;

/**
 */
class ExpRuleSet {
    private RuleSet m_RuleSet;
    private XmlTextWriter m_writer;

    /**
     */
    ExpRuleSet(RuleSet ruleset, XmlTextWriter writer) {
        this.m_RuleSet = ruleset;
        this.m_writer = writer;
    }

    /**
     */
    void write() {
        m_writer.writeStartElement(ValidationConst.RULE_SET);
        writeAttributes();
        writeRuleSetFlags();
        writeRule();
        m_writer.writeEndElement();
    }

    void writeAttributes() {
        m_writer.writeAttribute(ValidationConst.ID, m_RuleSet.getID());
        m_writer.writeAttributeString(ValidationConst.NAME_U, m_RuleSet.getNameU());
        m_writer.writeAttributeString(ValidationConst.NAME, m_RuleSet.getName());
        m_writer.writeAttributeString(ValidationConst.DESCRIPTION, m_RuleSet.getDescription());
        m_writer.writeBoolAttribute(ValidationConst.ENABLED, m_RuleSet.getEnabled());
    }

    void writeRuleSetFlags() {
        if (m_RuleSet.getRuleSetFlags() != ShareConst.BoolDefault) {
            m_writer.writeStartElement(ValidationConst.RULE_SET_FLAGS);
            m_writer.writeBoolAttribute(ValidationConst.HIDDEN, m_RuleSet.getRuleSetFlags());
            m_writer.writeEndElement();
        }
    }

    void writeRule() {
        for (Rule rule : m_RuleSet.getRules()) {
            ExpRule expRule = new ExpRule(rule, m_writer);
            expRule.write();
        }
    }
}
