package org.aspose.diagram;

class ExpIssue {
    private Issue m_issue;
    private XmlTextWriter m_writer;

    ExpIssue(Issue issue, XmlTextWriter writer) {
        this.m_issue = issue;
        this.m_writer = writer;
    }

    void write() {
        m_writer.writeStartElement(ValidationConst.ISSUE);
        writeAttributes();
        writeIssueTarget();
        writeRuleInfo();
        m_writer.writeEndElement();
    }

    void writeAttributes() {
        m_writer.writeAttribute(ValidationConst.ID, m_issue.getID());
        m_writer.writeBoolAttribute(ValidationConst.IGNORED, m_issue.getIgnored());
    }

    void writeIssueTarget() {
        if (!m_issue.getIssueTarget().isDefault()) {
            m_writer.writeStartElement(ValidationConst.ISSUE_TARGET);
            m_writer.writeAttribute(ValidationConst.PAGE_ID, m_issue.getIssueTarget().getPageId());
            m_writer.writeAttribute(ValidationConst.SHAPE_ID, m_issue.getIssueTarget().getShapeId());
            m_writer.writeEndElement();
        }
    }

    void writeRuleInfo() {
        if (!m_issue.getRuleInfo().isDefault()) {
            m_writer.writeStartElement(ValidationConst.RULE_INFO);
            m_writer.writeAttribute(ValidationConst.RULE_SET_ID, m_issue.getRuleInfo().getRuleSetId());
            m_writer.writeAttribute(ValidationConst.RULE_ID, m_issue.getRuleInfo().getRuleId());
            m_writer.writeEndElement();
        }
    }
}
