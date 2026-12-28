package org.aspose.diagram;

/**
 * Control collection.
 */
public class ControlCollection extends Collection<Control> {
    // Private fields
    private Node m_parent;

    /**
     *
     * @param parent the parent node
     */
    ControlCollection(Node parent) {
        this.m_parent = parent;
    }

    /**
     * Adds the Control object to the collection.
     * This method hides the base class add method.
     *
     * @param item the control to add
     * @return the index at which the control was added
     */
    public int add(Control item) {
        item.getNode().setParent(this.m_parent);
        this.getInnerList().add(item);
        int index = this.getInnerList().size() - 1;
        return index;
    }

    /**
     * Removes the Control object from the collection.
     *
     * @param item the control to remove
     */
    public void remove(Control item) {
        this.getInnerList().remove(item);
    }

    /**
     * Gets the element at the specified index.
     *
     * @param IX the index
     * @return the control at the given index, or null if not found
     */
    public Control getControl(int IX) {
        Control ret = null;
        if (isExist(IX)) {
            ret = this.get(IX);
        }
        return ret;
    }

    /**
     * Gets the element with the specified ID.
     *
     * @param ID the control ID
     * @return the control with the given ID, or null if not found
     */
    public Control getControlFromId(int ID) {
        Control ret = null;
        for (Control control : this.getInnerList()) {
            if (control.getID() == ID) {
                ret = control;
                break;
            }
        }
        return ret;
    }

    /**
     * Gets the element with the specified name.
     *
     * @param name the control name
     * @return the control with the given name, or null if not found
     */
    public Control getControlFromName(String name) {
        Control ret = null;
        for (Control control : this.getInnerList()) {
            if (control.getName().equals(name)) {
                ret = control;
                break;
            }
        }
        return ret;
    }
}
