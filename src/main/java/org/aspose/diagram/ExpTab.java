package org.aspose.diagram;

/**
 */
class ExpTab {
    private Tab m_tab;
    private XmlTextWriter m_writer;
    private VSDXWriterHelper m_helper;

    ExpTab(Tab tab, XmlTextWriter writer) {
        this.m_tab = tab;
        this.m_writer = writer;
        this.m_helper = new VSDXWriterHelper(writer);
    }

    void write(int num) {
        writePositions(num);
        writeAlignments(num);
        writeLeader();
    }

    void writePositions(int i) {
        m_writer.saveValue(DGConst.TabsConst.POSITION + i, m_tab.getPosition());
    }

    void writeAlignments(int i) {
        m_writer.saveValue(DGConst.TabsConst.ALIGNMENT + i,
                m_tab.getAlignment().getUfe(),
                (int) m_tab.getAlignment().getValue());
    }

    void writeLeader() {
        m_writer.saveValue(DGConst.TabsConst.LEADER, m_tab.getLeader());
    }
}
