package org.aspose.diagram;

class ExpUser {
    private User m_user;
    private User m_masteruser;
    private XmlTextWriter m_writer;

    ExpUser(User user, XmlTextWriter writer, User masteruser) {
        this.m_user = user;
        this.m_masteruser = masteruser;
        this.m_writer = writer;
    }

    void write() {
        m_writer.writeStartElement(VsdxConst.ROW);
        if (m_user.getNameU().length() > 0) {
            m_writer.writeAttributeString(VsdxConst.N, m_user.getNameU());
        }

        if (m_user.getName().length() > 0) {
            m_writer.writeAttributeString(VsdxConst.LOCAL_NAME, m_user.getName());
        }

        m_writer.writeBoolAttribute(DGConst.DEL, m_user.getDel());
        if (m_masteruser == null || !m_user.getValue().equals(m_masteruser.getValue())) {
            writeValue();
        }
        if (m_masteruser == null || !m_user.getPrompt().equals(m_masteruser.getPrompt())) {
            writePrompt();
        }
        m_writer.writeEndElement();
    }

    void writeValue() {
        m_writer.saveValue(DGConst.UserConst.VALUE, m_user.getValue());
    }

    void writePrompt() {
        m_writer.saveValue(DGConst.UserConst.PROMPT, m_user.getPrompt());
    }
}
