package org.aspose.diagram;

/**
 * Represents the gradient stop collection.
 */
public class GradientStopCollection extends Collection<GradientStop> {
    private GradientFill m_Fill;
    private Node m_parent;

    /**
     * Gets the associated GradientFill.
     */
    GradientFill getGradientFill() {
        return this.m_Fill;
    }

    /**
     * Constructor.
     *
     * @param parent the parent node
     */
    GradientStopCollection(Node parent) {
        this.m_parent = parent;
        init();
    }

    private void init() {
    }

    /**
     * Add a gradient stop.
     *
     * @param position the position of the stop, in unit of percentage
     * @param color    the color of the stop
     */
    public void add(DoubleValue position, ColorValue color) {
        GradientStop stop = new GradientStop();
        stop.setPosition(position);
        stop.setColor(color);
        // Call the base collection's add method to avoid recursion.
        super.add(stop);
    }

    /**
     * Gets the gradient stop by the index.
     *
     * @param index the index
     * @return the gradient stop
     */
    @Override
    public GradientStop get(int index) {
        return (GradientStop) this.getInnerList().get(index);
    }

    /**
     * Sets the gradient stop at the specified index.
     *
     * @param index the index
     * @param value the gradient stop to set
     */
    @Override
    public void set(int index, GradientStop value) {
        this.getInnerList().set(index, value);
    }

    /**
     * Inserts a gradient stop at the specified index.
     *
     * @param index the index at which to insert
     * @param stop  the gradient stop to insert
     */
    void insert(int index, GradientStop stop) {
        this.getInnerList().add(index, stop);
    }

    /**
     * Returns the count of gradient stops that are not default or themed.
     *
     * @return the internal count
     */
    int getInternalCount() {
        int count = 0;
        for (int i = 0; i < this.getCount(); i++) {
            GradientStop stop = this.get(i);
            if (stop.getPosition().isDefault()
                    || stop.getColor().isThemed()
                    || stop.getColor().isDefault()) {
                continue;
            }
            count++;
        }
        return count;
    }
}
