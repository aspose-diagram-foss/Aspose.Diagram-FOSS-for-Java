package org.aspose.diagram;


class ExpMaster {
    private Master m_master;
    private XmlTextWriter m_writer;

    ExpMaster(Master master, XmlTextWriter writer) {
        this.m_master = master;
        this.m_writer = writer;
    }

    void write() {
        m_writer.writeStartElement(MasterConst.MASTER);
        saveAttributes();
        writePageSheet();
        writeIcon();
        writeRel();
        m_writer.writeEndElement();
    }

    private void saveAttributes() {
        m_writer.writeAttribute(MasterConst.ID, m_master.getID());
        m_writer.writeAttribute(MasterConst.BASE_ID, m_master.getBaseID());
        m_writer.writeAttribute(MasterConst.UNIQUE_ID, m_master.getUniqueID());
        m_writer.writeBoolAttribute(MasterConst.MATCH_BY_NAME, m_master.getMatchByName());
        m_writer.writeAttributeString(MasterConst.NAME, m_master.getName());
        m_writer.writeAttributeString(MasterConst.NAME_U, m_master.getNameU());
        m_writer.writeAttribute(MasterConst.ICON_SIZE, (int) m_master.getIconSize());
        m_writer.writeAttribute(MasterConst.PATTERN_FLAGS, m_master.getPatternFlags());
        m_writer.writeAttributeString(MasterConst.PROMPT, m_master.getPrompt());
        m_writer.writeBoolAttribute(MasterConst.HIDDEN, m_master.getHidden());
        m_writer.writeBoolAttribute(MasterConst.ICON_UPDATE, m_master.getIconUpdate());
        m_writer.writeAttribute(MasterConst.ALIGN_NAME, (int) m_master.getAlignName());
        m_writer.writeAttribute(MasterConst.MASTER_TYPE, m_master.getMasterType());
    }

    void writePageSheet() {
        new ExpPageSheet(m_master.getPageSheet(), m_writer).write();
    }

    void writeIcon() {
        byte[] icon = m_master.getIcon();
        m_writer.writeElementValue(MasterConst.ICON, icon);
    }

    private void writeRel() {
        m_writer.writeStartElement(VsdxConst.REL);
        m_writer.writeAttributeString(VsdxConst.REL_ID, m_master.getRelId());
        m_writer.writeEndElement();
    }
}
