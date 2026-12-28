package org.aspose.diagram;

import java.util.Date;

/**
 * Write Validation for vsdx
 */
class ExpValidation {
    private Validation m_validation;

    ExpValidation(Validation validation) {
        this.m_validation = validation;
    }

    void write(XmlTextWriter writer) {
        writer.writeStartDocument(false);
        writer.writeStartElement("Validation");

        writeValidationProperties(writer);
        writeRuleSets(writer);
        writeIssues(writer);

        writer.writeEndElement(); // end of root element
        writer.writeEndDocument();

        writer.flush();
    }

    private void writeValidationProperties(XmlTextWriter writer) {
        Date lastValidated = m_validation.getValidationProperties().getLastValidated();
        int showIgnored = m_validation.getValidationProperties().getShowIgnored();

        // Compare with default constants
        if (!lastValidated.equals(ShareConst.DATE_DEFAULT) || showIgnored != ShareConst.BOOL_DEFAULT) {
            writer.writeStartElement(ValidationConst.VALIDATION_PROPERTIES);
            writer.writeAttributeDate(ValidationConst.LAST_VALIDATED, lastValidated);
            writer.writeBoolAttribute(ValidationConst.SHOW_IGNORED, showIgnored);
            writer.writeEndElement();
        }
    }

    private void writeRuleSets(XmlTextWriter writer) {
        if (!m_validation.getRuleSets().isDefault()) {
            writer.writeStartElement(ValidationConst.RULE_SETS);
            writeRuleSet(writer);
            writer.writeEndElement();
        }
    }

    void writeRuleSet(XmlTextWriter writer) {
        for (RuleSet ruleSet : m_validation.getRuleSets()) {
            ExpRuleSet expRuleSet = new ExpRuleSet(ruleSet, writer);
            expRuleSet.write();
        }
    }

    private void writeIssues(XmlTextWriter writer) {
        if (!m_validation.getIssues().isDefault()) {
            writer.writeStartElement(ValidationConst.ISSUES);
            writeIssue(writer);
            writer.writeEndElement();
        }
    }

    void writeIssue(XmlTextWriter writer) {
        for (Issue issue : m_validation.getIssues()) {
            ExpIssue expIssue = new ExpIssue(issue, writer);
            expIssue.write();
        }
    }
}
