package org.aspose.diagram;


class ExpEventItem {

    private EventItem m_EventItem;
    private XmlTextWriter m_writer;

    ExpEventItem(EventItem eventItem, XmlTextWriter writer) {
        this.m_EventItem = eventItem;
        this.m_writer = writer;
    }

    void write() {
        m_writer.writeStartElement(EventItemConst.EVENT_ITEM);
        saveAttributes();
        m_writer.writeEndElement();
    }

    private void saveAttributes() {
        m_writer.writeAttribute(EventItemConst.ID, m_EventItem.getID());
        m_writer.writeAttribute(EventItemConst.ACTION, m_EventItem.getAction());
        m_writer.writeAttribute(EventItemConst.EVENT_CODE, m_EventItem.getEventCode());
        m_writer.writeAttributeString(EventItemConst.TARGET, m_EventItem.getTarget());
        m_writer.writeAttributeString(EventItemConst.TARGET_ARGS, m_EventItem.getTargetArgs());
        m_writer.writeBoolAttribute(EventItemConst.ENABLED, m_EventItem.getEnabled());
    }
}
