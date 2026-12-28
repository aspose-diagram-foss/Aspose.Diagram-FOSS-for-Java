package org.aspose.diagram;

/**
 * Mapper for Event class (vsdx).
 */
class EventMapperVsdx extends VsdxMapper {

    // Private fields
    private Event m_Event;

    // Public Constructors
    EventMapperVsdx(Event event_, VsdxXmlHelper xmlHelper) {
        super(event_.getNode(), xmlHelper);
        this.m_Event = event_;
    }

    void loadChildElements(String value) {
        switch (value) {
            case DGConst.EventConst.THE_DATA:
                loadTheData();
                break;
            case DGConst.EventConst.THE_TEXT:
                loadTheText();
                break;
            case DGConst.EventConst.EVENT_DBL_CLICK:
                loadEventDblClick();
                break;
            case DGConst.EventConst.EVENT_XF_MOD:
                loadEventXFMod();
                break;
            case DGConst.EventConst.EVENT_DROP:
                loadEventDrop();
                break;
            case DGConst.EventConst.EVENT_MULTI_DROP:
                loadEventMultiDrop();
                break;
            default:
                // No action for unrecognized element
                break;
        }
    }

    // -----------------------------------------------------------------
    // Load methods
    // -----------------------------------------------------------------
    void loadTheData() {
        loadValue(m_Event.getTheData());
    }

    void loadTheText() {
        loadValue(m_Event.getTheText());
    }

    void loadEventDblClick() {
        loadValue(m_Event.getEventDblClick());
    }

    void loadEventXFMod() {
        loadValue(m_Event.getEventXFMod());
    }

    void loadEventDrop() {
        loadValue(m_Event.getEventDrop());
    }

    void loadEventMultiDrop() {
        loadValue(m_Event.getEventMultiDrop());
    }
}
