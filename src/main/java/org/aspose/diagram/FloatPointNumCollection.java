package org.aspose.diagram;

/**
 * Contains a collection of doubling point numbers.
 */
public class FloatPointNumCollection extends Collection<Double> {

    /** Constructor. */
    public FloatPointNumCollection() {
        super();
    }

    /**
     * Adds the double precision point number to the collection.
     *
     * @param number the number to add
     * @return the index of the newly added element
     */
    public int add(double number) {
        getInnerList().add(number);
        int index = getInnerList().size() - 1;
        return index;
    }

    /**
     * Removes the specified double precision point number from the collection.
     *
     * @param number the number to remove
     */
    public void remove(double number) {
        getInnerList().remove(number);
    }
}
