package org.aspose.diagram;

/**
 * EventItem collection.
 */
public class EventItemCollection extends Collection<EventItem> {

    // Private field
    private Node m_Node;

    EventItemCollection(Node parent) {
        m_Node = new EventItemCollectionNode(this, parent);
    }

    // Public constructor
    public EventItemCollection() {
        this(null);
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return DiagramConst.EVENT_LIST;
    }

    /**
     * Add the eventItem in the collection.
     *
     * @param eventItem the item to add
     * @return the index at which the item was added
     */
    @Override
    public int add(EventItem eventItem) {
        if (eventItem != null && eventItem.getNode() != null) {
            eventItem.getNode().setParent(getNode());
        }
        this.getInnerList().add(eventItem);
        int index = this.getInnerList().size() - 1;
        return index;
    }

    /**
     * Remove the eventItem from the collection.
     *
     * @param eventItem the item to remove
     */
    @Override
    public void remove(EventItem eventItem) {
        this.getInnerList().remove(eventItem);
    }

    // ------------------------------------------------------------------------
    // ------------------------------------------------------------------------
    static class EventItemCollectionNode extends Node {

        // Private field
        private EventItemCollection m_obj;

        EventItemCollectionNode(EventItemCollection obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        EventItemCollectionNode(EventItemCollection obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }
    }
}
