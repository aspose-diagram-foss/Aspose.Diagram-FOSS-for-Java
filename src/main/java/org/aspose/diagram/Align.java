package org.aspose.diagram;

/**
 * Indicates the alignment of a shape with respect to the guide or guide point to which the shape is glued.
 * The Align element appears only for shapes that are glued to guides or guide points.
 */
public class Align implements Cloneable {

    // Private fields
    private int m_Del = ShareConst.BOOL_DEFAULT;
    private Node m_Node;
    private DoubleValue m_AlignLeft = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_AlignCenter = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_AlignRight = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_AlignTop = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_AlignMiddle = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_AlignBottom = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);

    /**
     * Indicates the alignment of a shape with respect to the guide or guide point to which the shape is glued. The Align element appears only for shapes that are glued to guides or guide points.
     */
    Align(Node parent) {
        m_Node = new AlignNode(this, parent);
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return DGConst.AlignConst.ALIGN;
    }

    /**
     * A flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     *
     * @return a flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     */
    public int getDel() {
        return m_Del;
    }

    /**
     * Sets the flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     *
     * @param value the new flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     */
    public void setDel(int value) {
        m_Del = value;
    }

    /**
     * Is default state of object.
     */
    boolean isDefault() {
        return m_Del == ShareConst.BOOL_DEFAULT &&
               m_AlignLeft.isDefault() &&
               m_AlignCenter.isDefault() &&
               m_AlignRight.isDefault() &&
               m_AlignTop.isDefault() &&
               m_AlignMiddle.isDefault() &&
               m_AlignBottom.isDefault();
    }

    /**
     * Determines the horizontal position, relative to the origin of its parent, of a vertical guide or guide point to which the shape's left border is aligned.
     *
     * @return the horizontal position, relative to the origin of its parent, of a vertical guide or guide point to which the shape's left border is aligned.
     */
    public DoubleValue getAlignLeft() {
        return m_AlignLeft;
    }

    /**
     * Determines the horizontal position, relative to the origin of its parent, of a vertical guide or guide point to which the shape's horizontal center is aligned.
     *
     * @return the horizontal position, relative to the origin of its parent, of a vertical guide or guide point to which the shape's horizontal center is aligned.
     */
    public DoubleValue getAlignCenter() {
        return m_AlignCenter;
    }

    /**
     * Determines the horizontal position, relative to the origin of its parent, of a vertical guide or guide point to which the shape's right border is aligned.
     *
     * @return the horizontal position, relative to the origin of its parent, of a vertical guide or guide point to which the shape's right border is aligned.
     */
    public DoubleValue getAlignRight() {
        return m_AlignRight;
    }

    /**
     * Determines the vertical position, relative to the origin of its parent, of a horizontal guide or guide point to which the shape's top border is aligned.
     *
     * @return the vertical position, relative to the origin of its parent, of a horizontal guide or guide point to which the shape's top border is aligned.
     */
    public DoubleValue getAlignTop() {
        return m_AlignTop;
    }

    /**
     * Determines the vertical position, relative to the origin of its parent, of a horizontal guide or guide point to which the shape's vertical center is aligned.
     *
     * @return the vertical position, relative to the origin of its parent, of a horizontal guide or guide point to which the shape's vertical center is aligned.
     */
    public DoubleValue getAlignMiddle() {
        return m_AlignMiddle;
    }

    /**
     * Determines the vertical position, relative to the origin of its parent, of a horizontal guide or guide point to which the shape's bottom border is aligned.
     *
     * @return the vertical position, relative to the origin of its parent, of a horizontal guide or guide point to which the shape's bottom border is aligned.
     */
    public DoubleValue getAlignBottom() {
        return m_AlignBottom;
    }

    /**
     * Creates deep copy of this instance.
     */
    @Override
    public Object clone() {
        Align copy = new Align(getNode());

        copy.m_AlignLeft = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
        copy.m_AlignLeft = (DoubleValue) this.m_AlignLeft.clone();

        copy.m_AlignCenter = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
        copy.m_AlignCenter = (DoubleValue) this.m_AlignCenter.clone();

        copy.m_AlignRight = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
        copy.m_AlignRight = (DoubleValue) this.m_AlignRight.clone();

        copy.m_AlignTop = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
        copy.m_AlignTop = (DoubleValue) this.m_AlignTop.clone();

        copy.m_AlignMiddle = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
        copy.m_AlignMiddle = (DoubleValue) this.m_AlignMiddle.clone();

        copy.m_AlignBottom = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
        copy.m_AlignBottom = (DoubleValue) this.m_AlignBottom.clone();

        copy.m_Del = this.m_Del;
        return copy;
    }

    static class AlignNode extends Node {
        private Align m_obj;

        AlignNode(Align obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        AlignNode(Align obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }
    }
}
