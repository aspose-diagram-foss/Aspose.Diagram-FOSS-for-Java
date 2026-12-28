package org.aspose.diagram;

/**
 * Mapper for EventItem class (Vsdx).
 */
class EventItemMapperVsdx extends VsdxMapper {

    // Private fields
    private EventItem m_EventItem;

    // Public Constructors
    EventItemMapperVsdx(EventItem eventItem, VsdxXmlHelper xmlHelper) {
        super(eventItem.getNode(), xmlHelper);
        this.m_EventItem = eventItem;
    }

    // Protected methods
    @Override
    protected void readAttributes() {
        m_EventItem.setID(getXmlHelperR().readAttributeInt(EventItemConst.ID, m_EventItem.getID()));
        m_EventItem.setAction(getXmlHelperR().readAttributeInt(EventItemConst.ACTION, m_EventItem.getAction()));
        m_EventItem.setEventCode(getXmlHelperR().readAttributeInt(EventItemConst.EVENT_CODE, m_EventItem.getEventCode()));
        m_EventItem.setTarget(getXmlHelperR().readAttribute(EventItemConst.TARGET, m_EventItem.getTarget()));
        m_EventItem.setTargetArgs(getXmlHelperR().readAttribute(EventItemConst.TARGET_ARGS, m_EventItem.getTargetArgs()));
        m_EventItem.setEnabled(getXmlHelperR().readAttributeBool(EventItemConst.ENABLED, m_EventItem.getEnabled()));
    }
}
