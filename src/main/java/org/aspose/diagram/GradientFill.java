package org.aspose.diagram;

/**
 * Represents the gradient fill.
 */
public class GradientFill implements Cloneable {

    private GradientStopCollection m_GradientStops;
    private IntValue m_GradientDir = new IntValue(ShareConst.INT_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_GradientAngle = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_GradientEnabled = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private Node m_Node;

    /**
     * Gets the underlying node.
     */
    Node getNode() {
        return m_Node;
    }

    /**
     * Gets the node name.
     */
    String getNodeName() {
        return DGConst.FillConst.FILL_GRADIENT;
    }

    /**
     */
    GradientFill(Node parent) {
        m_Node = new GradientFillNode(this, parent);
        m_GradientStops = new GradientStopCollection(getNode());
    }

    /**
     * Indicates whether the object is in its default state.
     */
    boolean isDefault() {
        return m_GradientDir.isDefault()
                && m_GradientAngle.isDefault()
                && m_GradientEnabled.isDefault();
    }

    /**
     * Creates a deep copy of this instance.
     * MemberwiseClone has no direct Java equivalent; using Object.clone() for shallow copy.
     */
    @Override
    protected Object clone() {
        try {
            GradientFill copy = (GradientFill) super.clone(); // shallow copy
            CloneHelper.createDeepCopy(copy);
            return copy;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Gets the gradient stop collection.
     *
     * @return the gradient stop collection.
     */
    public GradientStopCollection getGradientStops() {
        return this.m_GradientStops;
    }

    /**
     * Gets or sets the type of the fill color gradient.
     *
     * @return the type of the fill color gradient.
     */
    public IntValue getGradientDir() {
        return this.m_GradientDir;
    }

    /**
     * Sets the type of the fill color gradient.
     *
     * @param value the new type of the fill color gradient.
     */
    public void setGradientDir(IntValue value) {
        this.m_GradientDir = value;
    }

    /**
     * Gets or sets the orientation of the fill color gradient.
     *
     * @return the orientation of the fill color gradient.
     */
    public DoubleValue getGradientAngle() {
        return this.m_GradientAngle;
    }

    /**
     * Sets the orientation of the fill color gradient.
     *
     * @param value the new orientation of the fill color gradient.
     */
    public void setGradientAngle(DoubleValue value) {
        this.m_GradientAngle = value;
    }

    /**
     * Gets or sets whether the fill color gradient is visible.
     *
     * @return the fill color gradient is visible.
     */
    public BoolValue getGradientEnabled() {
        return this.m_GradientEnabled;
    }

    /**
     * Sets whether the fill color gradient is visible.
     *
     * @param value the new fill color gradient is visible.
     */
    public void setGradientEnabled(BoolValue value) {
        this.m_GradientEnabled = value;
    }

    /**
     */
    static class GradientFillNode extends Node {

        private GradientFill m_obj;

        /**
         */
        GradientFillNode(GradientFill obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        /**
         * Constructor delegating to the two‑argument version.
         */
        GradientFillNode(GradientFill obj) {
            this(obj, null);
        }

        /**
         * Overrides Node.isDefault().
         */
        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }
    }
}
