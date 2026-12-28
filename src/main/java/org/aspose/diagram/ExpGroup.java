package org.aspose.diagram;

/**
 */
class ExpGroup {
    private Group m_group;
    private XmlTextWriter m_writer;

    ExpGroup(Group group, XmlTextWriter writer) {
        this.m_group = group;
        this.m_writer = writer;
    }

    void write() {
        writeSelectMode();
        writeDisplayMode();
        writeIsDropTarget();
        writeIsSnapTarget();
        writeIsTextEditTarget();
        writeDontMoveChildren();
    }

    void writeSelectMode() {
        m_writer.saveValue(DGConst.GroupConst.SELECT_MODE,
                m_group.getSelectMode().getUfe(),
                (int) m_group.getSelectMode().getValue());
    }

    void writeDisplayMode() {
        m_writer.saveValue(DGConst.GroupConst.DISPLAY_MODE,
                m_group.getDisplayMode().getUfe(),
                (int) m_group.getDisplayMode().getValue());
    }

    void writeIsDropTarget() {
        m_writer.saveValue(DGConst.GroupConst.IS_DROP_TARGET, m_group.getIsDropTarget());
    }

    void writeIsSnapTarget() {
        m_writer.saveValue(DGConst.GroupConst.IS_SNAP_TARGET, m_group.getIsSnapTarget());
    }

    void writeIsTextEditTarget() {
        m_writer.saveValue(DGConst.GroupConst.IS_TEXT_EDIT_TARGET, m_group.getIsTextEditTarget());
    }

    void writeDontMoveChildren() {
        m_writer.saveValue(DGConst.GroupConst.DONT_MOVE_CHILDREN, m_group.getDontMoveChildren());
    }
}
