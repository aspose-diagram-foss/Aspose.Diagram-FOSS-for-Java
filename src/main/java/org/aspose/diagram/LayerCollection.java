package org.aspose.diagram;

/**
 * Layer collection.
 */
public class LayerCollection extends Collection<Layer> {
    // Private fields
    private Node m_parent;

    LayerCollection(Node parent) {
        this.m_parent = parent;
    }

    /**
     * Add the Layer object in the collection.
     *
     * @param item the layer to add
     * @return the index at which the layer was added
     */
    public int add(Layer item) {
        item.getNode().setParent(this.m_parent);
        item.setIX(this.getCount());
        this.getInnerList().add(item);
        int index = this.getInnerList().size() - 1;
        return index;
    }

    /**
     * Remove the Layer object from the collection.
     *
     * @param item the layer to remove
     */
    public void remove(Layer item) {
        this.getInnerList().remove(item);
    }

}
