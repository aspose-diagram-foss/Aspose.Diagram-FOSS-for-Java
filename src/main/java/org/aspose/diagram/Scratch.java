package org.aspose.diagram;

/**
 * Contains a work area for entering and testing formulas that are referred to by other elements.
 * This element is typically used to isolate repeated complex calculations.
 */
public class Scratch implements Cloneable {

    // Private fields
    private int m_Del = ShareConst.BOOL_DEFAULT;
    private int m_IX = ShareConst.INT_DEFAULT;
    private Node m_Node;
    private Value m_A;
    private Value m_B;
    private Value m_C;
    private Value m_D;
    private DoubleValue m_X = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_Y = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);

    // Constructors
    /**
     * Constructor.
     */
    public Scratch() {
        this(null);
    }

    Scratch(Node parent) {
        m_Node = new ScratchNode(this, parent);
        init();
    }

    // Public properties

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return DGConst.ScratchConst.SCRATCH;
    }

    /**
     * Is default state of object
     */
    boolean isDefault() {
        return m_Del == ShareConst.BOOL_DEFAULT &&
               m_IX == ShareConst.INT_DEFAULT &&
               m_X.isDefault() &&
               m_Y.isDefault() &&
               m_A.isDefault() &&
               m_A.isDefault() &&
               m_B.isDefault() &&
               m_B.isDefault() &&
               m_C.isDefault() &&
               m_C.isDefault() &&
               m_D.isDefault() &&
               m_D.isDefault();
    }

    /**
     * The zero-based index of the element within its parent element.
     *
     * @return the zero-based index of the element within its parent element.
     */
    public int getIX() {
        return m_IX;
    }

    /**
     * Sets the zero-based index of the element within its parent element.
     *
     * @param value the new zero-based index of the element within its parent element.
     */
    public void setIX(int value) {
        m_IX = value;
    }

    /**
     * A flag indicating whether the element has been deleted locally.
     * A value of 1 indicates that the element was deleted locally.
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
     * A general-purpose element.
     *
     * @return a general-purpose element.
     */
    public Value getA() {
        return m_A;
    }

    /**
     * Sets the general-purpose element.
     *
     * @param value the new general-purpose element.
     */
    public void setA(Value value) {
        m_A = value;
    }

    /**
     * A general-purpose scratch element.
     *
     * @return a general-purpose scratch element.
     */
    public Value getB() {
        return m_B;
    }

    /**
     * Sets the general-purpose scratch element.
     *
     * @param value the new general-purpose scratch element.
     */
    public void setB(Value value) {
        m_B = value;
    }

    /**
     * A general-purpose element.
     *
     * @return a general-purpose element.
     */
    public Value getC() {
        return m_C;
    }

    /**
     * Sets the general-purpose element.
     *
     * @param value the new general-purpose element.
     */
    public void setC(Value value) {
        m_C = value;
    }

    /**
     * A general-purpose element.
     *
     * @return a general-purpose element.
     */
    public Value getD() {
        return m_D;
    }

    /**
     * Sets the general-purpose element.
     *
     * @param value the new general-purpose element.
     */
    public void setD(Value value) {
        m_D = value;
    }

    /**
     * Specifies an x-coordinate on a shape in local coordinates. The following table describes the X element based on the element that contains it.
     *
     * @return an x-coordinate on a shape in local coordinates. The following table describes the X element based on the element that contains it.
     */
    public DoubleValue getX() {
        return m_X;
    }

    /**
     * Sets an x-coordinate on a shape in local coordinates. The following table describes the X element based on the element that contains it.
     *
     * @param value the new x-coordinate on a shape in local coordinates. The following table describes the X element based on the element that contains it.
     */
    public void setX(DoubleValue value) {
        m_X = value;
    }

    /**
     * Specifies a y-coordinate on a shape in local coordinates.
     * Local coordinates are those whose frame of reference is the shape, instead of the page.
     *
     * @return a y-coordinate on a shape in local coordinates. Local coordinates are those whose frame of reference is the shape, instead of the page.
     */
    public DoubleValue getY() {
        return m_Y;
    }

    /**
     * Sets a y-coordinate on a shape in local coordinates. Local coordinates are those whose frame of reference is the shape, instead of the page.
     *
     * @param value the new y-coordinate on a shape in local coordinates. Local coordinates are those whose frame of reference is the shape, instead of the page.
     */
    public void setY(DoubleValue value) {
        m_Y = value;
    }

    // Private methods
    private void init() {
        m_A = new Value(DGConst.ScratchConst.A, m_Node);
        m_B = new Value(DGConst.ScratchConst.B, m_Node);
        m_C = new Value(DGConst.ScratchConst.C, m_Node);
        m_D = new Value(DGConst.ScratchConst.D, m_Node);
    }

    /**
     * Creates deep copy of this instance.
     */
    @Override
    public Object clone() {
        try {
            Object copy = super.clone();
            CloneHelper.createDeepCopy(copy);
            return copy;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    // Nested class
    static class ScratchNode extends Node {
        // Private fields
        private Scratch m_obj;

        // Constructors
        ScratchNode(Scratch obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        ScratchNode(Scratch obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }

        @Override
        protected String getInternalPath() {
            return super.getInternalPath() + String.format(ShareConst.INDEX, m_obj.getIX());
        }
    }
}
