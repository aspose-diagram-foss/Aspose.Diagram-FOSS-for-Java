package org.aspose.diagram;

/**
 */
class ExpAct {
    private Act m_act;
    private XmlTextWriter m_writer;

    ExpAct(Act act, XmlTextWriter writer) {
        this.m_act = act;
        this.m_writer = writer;
    }

    void write() {
        m_writer.writeStartElement(VsdxConst.ROW);
        m_writer.writeAttributeString(VsdxConst.N, m_act.getName());
        m_writer.writeBoolAttribute(DGConst.DEL, m_act.getDel());
        writeMenu();
        writeAction();
        writeChecked();
        writeDisabled();
        writeReadOnly();
        writeInvisible();
        writeBeginGroup();
        writeTagName();
        writeButtonFace();
        writeSortKey();
        m_writer.writeEndElement();
    }

    void writeMenu() {
        m_writer.saveValue(DGConst.ActConst.MENU, m_act.getMenu());
    }

    void writeAction() {
        m_writer.saveValue(DGConst.ActConst.ACTION, m_act.getAction());
    }

    void writeChecked() {
        m_writer.saveValue(DGConst.ActConst.CHECKED, m_act.getChecked());
    }

    void writeDisabled() {
        m_writer.saveValue(DGConst.ActConst.DISABLED, m_act.getDisabled());
    }

    void writeReadOnly() {
        m_writer.saveValue(DGConst.ActConst.READ_ONLY, m_act.getReadOnly());
    }

    void writeInvisible() {
        m_writer.saveValue(DGConst.ActConst.INVISIBLE, m_act.getInvisible());
    }

    void writeBeginGroup() {
        m_writer.saveValue(DGConst.ActConst.BEGIN_GROUP, m_act.getBeginGroup());
    }

    void writeTagName() {
        m_writer.saveValue(DGConst.ActConst.TAG_NAME, m_act.getTagName());
    }

    void writeButtonFace() {
        m_writer.saveValue(DGConst.ActConst.BUTTON_FACE, m_act.getButtonFace());
    }

    void writeSortKey() {
        m_writer.saveValue(DGConst.ActConst.SORT_KEY, m_act.getSortKey());
    }
}
