package org.aspose.diagram;

/**
 * Annotation collection.
 */
public class AnnotationCollection extends Collection<Annotation> {
    // Private fields
    private Node m_parent;

    /**
     * Constructor.
     */
    AnnotationCollection(Node parent) {
        this.m_parent = parent;
    }

    /**
     * Add the Annotation object in the collection.
     *
     * @param item the annotation to add
     * @return the index at which the annotation was added
     */
    public int add(Annotation item) {
        if (item != null) {
                if (item.getNode() != null) {
                item.getNode().setParent(this.m_parent);
            }
        }
        this.getInnerList().add(item);
        int index = this.getInnerList().size() - 1;
        return index;
    }

    /**
     * Remove the Annotation object from the collection.
     *
     * @param item the annotation to remove
     */
    public void remove(Annotation item) {
        this.getInnerList().remove(item);
    }
}
