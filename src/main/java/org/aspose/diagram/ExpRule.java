package org.aspose.diagram;

class ExpRule {
    private Rule m_rule;
    private XmlTextWriter m_writer;

    ExpRule(Rule rule, XmlTextWriter writer) {
        this.m_rule = rule;
        this.m_writer = writer;
    }

    void write() {
        m_writer.writeStartElement(ValidationConst.RULE);
        writeAttributes();
        writeRuleFilter();
        writeRuleSet();
        m_writer.writeEndElement();
    }

    void writeAttributes() {
        m_writer.writeAttribute(ValidationConst.ID, m_rule.getID());
        m_writer.writeAttributeString(ValidationConst.NAME_U, m_rule.getNameU());
        m_writer.writeAttributeString(ValidationConst.CATEGORY, m_rule.getCategory());
        m_writer.writeAttributeString(ValidationConst.DESCRIPTION, m_rule.getDescription());
        m_writer.writeAttribute(ValidationConst.RULE_TARGET, (int) m_rule.getRuleTarget());
        m_writer.writeBoolAttribute(ValidationConst.IGNORED, m_rule.getIgnored());
    }

    void writeRuleFilter() {
        if (m_rule.getRuleFilter().getValue() != ShareConst.Empty) {
            m_writer.writeStartElement(ValidationConst.RULE_FILTER);
            m_writer.writeAttributeString(ValidationConst.FORMULA, m_rule.getRuleFilter().getFormula());
            m_writer.writeString(m_rule.getRuleFilter().getValue());
            m_writer.writeEndElement();
        }
    }

    void writeRuleSet() {
        if (m_rule.getRuleTest().getValue() != ShareConst.Empty) {
            m_writer.writeStartElement(ValidationConst.RULE_SET);
            m_writer.writeAttributeString(ValidationConst.FORMULA, m_rule.getRuleTest().getFormula());
            m_writer.writeString(m_rule.getRuleTest().getValue());
            m_writer.writeEndElement();
        }
    }
}
