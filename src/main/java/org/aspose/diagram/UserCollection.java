package org.aspose.diagram;

/**
 * User collection.
 */
public class UserCollection extends Collection<User> {
    // Private fields
    private Node m_parent;

    UserCollection(Node parent) {
        this.m_parent = parent;
    }

    /**
     * Add the User object in the collection.
     *
     * @param item the User to add
     * @return the index at which the user was added
     */
    public int add(User item) {
        if (item.getNode() != null) {
            item.getNode().setParent(this.m_parent);
        }
        getInnerList().add(item);
        int index = getCount() - 1;
        return index;
    }

    /**
     * Remove the User object from the collection.
     *
     * @param item the User to remove
     */
    public void remove(User item) {
        if (m_parent instanceof Shape.ShapeNode) {
            Shape shape = ((Shape.ShapeNode) m_parent).getObj();
            if (shape.getMasterShape() != null) {
                User user = shape.getMasterShape().getUsers().getUser(item.getName());
                if (user != null) {
                    item.setDel(BOOL.TRUE);
                    return;
                }
            }
        }
        getInnerList().remove(item);
    }

    /**
     * Gets the element with the specified name.
     *
     * @param name the name to search for
     * @return the matching User or null if not found
     */
    public User getUser(String name) {
        User ret = null;
        for (User user : getInnerList()) {
            if (user.getName().equals(name) || user.getNameU().equals(name)) {
                ret = user;
                break;
            }
        }
        return ret;
    }

    /**
     * Gets the element with the specified ID.
     *
     * @param ID the ID to search for
     * @return the matching User or null if not found
     */
    public User getUser(int ID) {
        User ret = null;
        for (User user : getInnerList()) {
            if (user.getID() == ID) {
                ret = user;
                break;
            }
        }
        return ret;
    }

    /**
     * Determines whether an element is in the collection.
     *
     * @param user the User to check
     * @return true if exists, otherwise false
     */
    public boolean contains(User user) {
        return getInnerList().contains(user);
    }

    /**
     * Determines whether an element with such NameU is in the collection.
     *
     * @param nameU the NameU to check
     * @return true if exists, otherwise false
     */
    boolean containsNameU(String nameU) {
        boolean result = false;
        for (User user : getInnerList()) {
            if (user.getNameU().equals(nameU)) {
                result = true;
                break;
            }
        }
        return result;
    }

    /**
     * Get user by name.
     *
     * @param name the name to search for
     * @return the matching User or null if not found
     */
    User getUserByName(String name) {
        User ret = null;
        if (name != null && !name.equals(ShareConst.EMPTY)) {
            for (User user : getInnerList()) {
                if (user.getName().equals(name) || user.getNameU().equals(name)) {
                    ret = user;
                    break;
                }
            }
        }
        return ret;
    }
}
