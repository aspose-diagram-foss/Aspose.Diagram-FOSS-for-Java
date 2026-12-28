package org.aspose.diagram;

/**
 * Reviewer collection.
 */
public class ReviewerCollection extends Collection<Reviewer> {
    // Private fields
    private Node m_parent;

    // Public Constructors
    ReviewerCollection(Node parent) {
        this.m_parent = parent;
    }

    /**
     * Add the Reviewer object in the collection.
     *
     * @param item the Reviewer to add
     * @return the index at which the Reviewer was added
     */
    public int add(Reviewer item) {
        item.getNode().setParent(this.m_parent);
        this.getInnerList().add(item);
        int index = this.getInnerList().size() - 1;
        return index;
    }

    /**
     * Remove the Reviewer object from the collection.
     *
     * @param item the Reviewer to remove
     */
    public void remove(Reviewer item) {
        this.getInnerList().remove(item);
    }

    /**
     * Gets the element at the specified ID.
     *
     * @param ID the reviewer ID
     * @return the matching Reviewer or {@code null} if not found
     */
    public Reviewer getReviewer(int ID) {
        Reviewer ret = null;
        for (Object obj : this.getInnerList()) {
            Reviewer r = (Reviewer) obj;
            if (r.getReviewerID().getValue() == ID) {
                ret = r;
                break;
            }
        }
        return ret;
    }

    /**
     * Gets the element at the specified name.
     *
     * @param name the reviewer name
     * @return the matching Reviewer or {@code null} if not found
     */
    public Reviewer getReviewer(String name) {
        Reviewer ret = null;
        for (Object obj : this.getInnerList()) {
            Reviewer r = (Reviewer) obj;
            if (r.getName().getValue().equals(name)) {
                ret = r;
                break;
            }
        }
        return ret;
    }
}
