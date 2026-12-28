package org.aspose.diagram;

/**
 * Encapsulates an event code. An EventItem element can trigger two kinds of actions:
 * it can run an add‑on, or it can send a notification of the event to the calling program.
 */
public class EventItem {

    // Private fields
    private int m_Id = ShareConst.INT_DEFAULT;
    private int m_Action = ShareConst.INT_DEFAULT;
    private int m_EventCode = ShareConst.INT_DEFAULT;
    private String m_Target = ShareConst.EMPTY;
    private String m_TargetArgs = null; // Empty is not default for it element
    private int m_Enabled = ShareConst.BOOL_DEFAULT;
    private Node m_Node;

    // ------------------------------------------------------------------------
    // Constructors
    // ------------------------------------------------------------------------

    EventItem(Node parent) {
        m_Node = new EventItemNode(this, parent);
    }

    /**
     * Constructor.
     */
    public EventItem() {
        m_Node = new Node(EventItemConst.EVENT_ITEM);
    }

    // ------------------------------------------------------------------------
    // ------------------------------------------------------------------------

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return EventItemConst.EVENT_ITEM;
    }

    boolean isDefault() {
        return m_Id == ShareConst.INT_DEFAULT &&
               m_Action == ShareConst.INT_DEFAULT &&
               m_EventCode == ShareConst.INT_DEFAULT &&
               m_Target.equals(ShareConst.EMPTY) &&
               m_TargetArgs == null &&
               m_Enabled == ShareConst.BOOL_DEFAULT;
    }

    /**
     * The ID of the event.
     *
     * @return the ID of the event.
     */
    public int getID() {
        return m_Id;
    }

    /**
     * Sets the ID of the event.
     *
     * @param value the new ID of the event.
     */
    public void setID(int value) {
        m_Id = value;
    }

    /**
     * Specifies the action code of the parent EventItem element.For an EventItem element to be saved in a DatadiagramML file, it must be persistable. Currently, the only valid action code a persistable event can have is 1 (ONEVENT_ACT_RUNADDON).
     *
     * @return the action code of the parent EventItem element.For an EventItem element to be saved in a DatadiagramML file, it must be persistable. Currently, the only valid action code a persistable event can have is 1 (ONEVENT_ACT_RUNADDON).
     */
    public int getAction() {
        return m_Action;
    }

    /**
     * Sets the action code of the parent EventItem element.For an EventItem element to be saved in a DatadiagramML file, it must be persistable. Currently, the only valid action code a persistable event can have is 1 (ONEVENT_ACT_RUNADDON).
     *
     * @param value the new action code of the parent EventItem element.For an EventItem element to be saved in a DatadiagramML file, it must be persistable. Currently, the only valid action code a persistable event can have is 1 (ONEVENT_ACT_RUNADDON).
     */
    public void setAction(int value) {
        m_Action = value;
    }

    /**
     * A code indicating the event that triggers the add-on. For more information on event codes, see Event Codes in the Microsoft Visio 2007 Automation Reference.
     *
     * @return a code indicating the event that triggers the add-on. For more information on event codes, see Event Codes in the Microsoft Visio 2007 Automation Reference.
     */
    public int getEventCode() {
        return m_EventCode;
    }

    /**
     * Sets the code indicating the event that triggers the add-on. For more information on event codes, see Event Codes in the Microsoft Visio 2007 Automation Reference.
     *
     * @param value the new code indicating the event that triggers the add-on. For more information on event codes, see Event Codes in the Microsoft Visio 2007 Automation Reference.
     */
    public void setEventCode(int value) {
        m_EventCode = value;
    }

    /**
     * Specifies the target of an event.
     *
     * @return the target of an event.
     */
    public String getTarget() {
        return m_Target;
    }

    /**
     * Sets the target of an event.
     *
     * @param value the new target of an event.
     */
    public void setTarget(String value) {
        m_Target = value;
    }

    /**
     * Specifies a string containing arguments to be sent to the target of an event.
     *
     * @return a string containing arguments to be sent to the target of an event.
     */
    public String getTargetArgs() {
        return m_TargetArgs;
    }

    /**
     * Sets a string containing arguments to be sent to the target of an event.
     *
     * @param value the new string containing arguments to be sent to the target of an event.
     */
    public void setTargetArgs(String value) {
        m_TargetArgs = value;
    }

    /**
     * Represents a flag indicating if the event is enabled or disabled.
     *
     * @return a flag indicating if the event is enabled or disabled.
     */
    public int getEnabled() {
        return m_Enabled;
    }

    /**
     * Sets a flag indicating if the event is enabled or disabled.
     *
     * @param value the new flag indicating if the event is enabled or disabled.
     */
    public void setEnabled(int value) {
        m_Enabled = value;
    }

    // ------------------------------------------------------------------------
    // Nested class EventItemNode
    // ------------------------------------------------------------------------
    static class EventItemNode extends Node {

        private EventItem m_obj;

        EventItemNode(EventItem obj, Node parent) {
            super(obj.getNodeName(), parent);
            m_obj = obj;
        }

        EventItemNode(EventItem obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }

        @Override
        protected String getInternalPath() {
            return super.getInternalPath() + String.format(ShareConst.INDEX, m_obj.getID());
        }
    }
}
