package org.aspose.diagram;

/**
 * Field collection.
 */
public class FieldCollection extends Collection<Field> {
    // Private fields
    private Node m_parent;

    FieldCollection(Node parent) {
        this.m_parent = parent;
    }

    /**
     * Add the Field object in the collection.
     *
     * @param item the field to add
     * @return the index at which the field was added
     */
    public int add(Field item) {
        item.getNode().setParent(this.m_parent);
        this.getInnerList().add(item);
        int index = this.getInnerList().size() - 1;
        return index;
    }

    /**
     * Remove the Field object from the collection.
     *
     * @param item the field to remove
     */
    public void remove(Field item) {
        this.getInnerList().remove(item);
    }

    /**
     * Find a field by its internal index (IX).
     *
     * @param ix the internal index to search for
     * @return the matching Field or null if not found
     */
    Field getFieldByIx(int ix) {
        for (int i = 0; i < this.getCount(); i++) {
            Field fld = (Field) this.getInnerList().get(i);
            if (fld.getIX() == ix) {
                return fld;
            }
        }
        return null;
    }

    /**
     * Get a field by its collection index.
     *
     * @param IX the collection index
     * @return the Field at the given index, or null if it does not exist
     */
    Field getField(int IX) {
        Field ret = null;
        if (isExist(IX)) {
            ret = this.get(IX);
        }
        return ret;
    }
}
