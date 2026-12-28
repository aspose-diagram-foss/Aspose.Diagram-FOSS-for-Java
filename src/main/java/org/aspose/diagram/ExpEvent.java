package org.aspose.diagram;

/**
 */
class ExpEvent {
    private Event m_event;
    private XmlTextWriter m_writer;

    ExpEvent(Event e, XmlTextWriter writer) {
        this.m_event = e;
        this.m_writer = writer;
    }

    void write() {
        writeTheData();
        writeTheText();
        writeEventDblClick();
        writeEventXFMod();
        writeEventDrop();
        writeEventMultiDrop();
    }

    void writeTheData() {
        m_writer.saveValue(DGConst.EventConst.THE_DATA, m_event.getTheData());
    }

    void writeTheText() {
        m_writer.saveValue(DGConst.EventConst.THE_TEXT, m_event.getTheText());
    }

    void writeEventDblClick() {
        if (!m_event.getEventDblClick().isDefault()) {
            m_writer.saveValue(DGConst.EventConst.EVENT_DBL_CLICK, m_event.getEventDblClick());
        }
    }

    void writeEventXFMod() {
        m_writer.saveValue(DGConst.EventConst.EVENT_XF_MOD, m_event.getEventXFMod());
    }

    void writeEventDrop() {
        m_writer.saveValue(DGConst.EventConst.EVENT_DROP, m_event.getEventDrop());
    }

    void writeEventMultiDrop() {
        m_writer.saveValue(DGConst.EventConst.EVENT_MULTI_DROP, m_event.getEventMultiDrop());
    }
}
