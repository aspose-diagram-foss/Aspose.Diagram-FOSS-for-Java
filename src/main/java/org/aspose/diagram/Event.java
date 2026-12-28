package org.aspose.diagram;

/**
 * Contains elements that specify formulas that control shape events.
 */
public class Event implements Cloneable {

    // Private fields
    private int m_Del = ShareConst.BOOL_DEFAULT;
    private Node m_Node;
    private DoubleValue m_TheData = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_TheText = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_EventDblClick = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_EventXFMod = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_EventDrop = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_EventMultiDrop = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);

    Event(Node parent) {
        m_Node = new EventNode(this, parent);
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return DGConst.EventConst.EVENT;
    }

    boolean isDefault() {
        return m_Del == ShareConst.BOOL_DEFAULT &&
               m_TheData.isDefault() &&
               m_TheText.isDefault() &&
               m_EventDblClick.isDefault() &&
               m_EventXFMod.isDefault() &&
               m_EventDrop.isDefault() &&
               m_EventDrop.isDefault(); // note: original repeats EventDrop
    }

    /**
     * A flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     *
     * @return a flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     */
    public int getDel() {
        return m_Del;
    }

    /**
     * Sets the flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     *
     * @param value the new flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     */
    public void setDel(int value) {
        m_Del = value;
    }

    /**
     * Reserved for future use.
     *
     * @return reserved for future use.
     */
    public DoubleValue getTheData() {
        return m_TheData;
    }

    /**
     * Sets the data.
     *
     * @param value the new data.
     */
    public void setTheData(DoubleValue value) {
        m_TheData = value;
    }

    /**
     * An event element that is evaluated when a shape's text or text composition changes.
     *
     * @return an event element that is evaluated when a shape's text or text composition changes.
     */
    public DoubleValue getTheText() {
        return m_TheText;
    }

    /**
     * Sets the event element that is evaluated when a shape's text or text composition changes.
     *
     * @param value the new event element that is evaluated when a shape's text or text composition changes.
     */
    public void setTheText(DoubleValue value) {
        m_TheText = value;
    }

    /**
     * An event element that is evaluated when a shape is double-clicked.
     *
     * @return an event element that is evaluated when a shape is double-clicked.
     */
    public DoubleValue getEventDblClick() {
        return m_EventDblClick;
    }

    /**
     * Sets the event element that is evaluated when a shape is double-clicked.
     *
     * @param value the new event element that is evaluated when a shape is double-clicked.
     */
    public void setEventDblClick(DoubleValue value) {
        m_EventDblClick = value;
    }

    /**
     * An event element that is evaluated when a shape's position or orientation on the page is transformed.
     *
     * @return an event element that is evaluated when a shape's position or orientation on the page is transformed.
     */
    public DoubleValue getEventXFMod() {
        return m_EventXFMod;
    }

    /**
     * Sets the event element that is evaluated when a shape's position or orientation on the page is transformed.
     *
     * @param value the new event element that is evaluated when a shape's position or orientation on the page is transformed.
     */
    public void setEventXFMod(DoubleValue value) {
        m_EventXFMod = value;
    }

    /**
     * An event element that is evaluated when a shape is dropped on the drawing page, either as an instance or when a shape is duplicated or pasted.
     *
     * @return an event element that is evaluated when a shape is dropped on the drawing page, either as an instance or when a shape is duplicated or pasted.
     */
    public DoubleValue getEventDrop() {
        return m_EventDrop;
    }

    /**
     * Sets the event element that is evaluated when a shape is dropped on the drawing page, either as an instance or when a shape is duplicated or pasted.
     *
     * @param value the new event element that is evaluated when a shape is dropped on the drawing page, either as an instance or when a shape is duplicated or pasted.
     */
    public void setEventDrop(DoubleValue value) {
        m_EventDrop = value;
    }

    /**
     * EventMultiDrop.
     *
     * @return eventMultiDrop.
     */
    public DoubleValue getEventMultiDrop() {
        return m_EventMultiDrop;
    }

    /**
     * Sets the event multi drop.
     *
     * @param value the new event multi drop.
     */
    public void setEventMultiDrop(DoubleValue value) {
        m_EventMultiDrop = value;
    }

    public Object clone() {
        // shallow copy constructor with null parent (parent can be set later if needed)
        Event copy = new Event(null);
        copy.m_Del = this.m_Del;
        copy.m_Node = this.m_Node;
        copy.m_TheData = this.m_TheData;
        copy.m_TheText = this.m_TheText;
        copy.m_EventDblClick = this.m_EventDblClick;
        copy.m_EventXFMod = this.m_EventXFMod;
        copy.m_EventDrop = this.m_EventDrop;
        copy.m_EventMultiDrop = this.m_EventMultiDrop;
        CloneHelper.createDeepCopy(copy);
        return copy;
    }

    /**
     * Internal class representing the node for an Event.
     */
    static class EventNode extends Node {
        private Event m_obj;

        EventNode(Event obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        EventNode(Event obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }
    }
}
