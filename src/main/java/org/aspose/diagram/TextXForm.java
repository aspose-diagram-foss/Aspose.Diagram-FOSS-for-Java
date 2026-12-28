package org.aspose.diagram;

/**
 * Contains elements that specify positioning information about a shape's text block.
 */
public class TextXForm implements Cloneable {

    // Private fields
    private int m_Del = ShareConst.BOOL_DEFAULT;
    private Node m_Node;
    private DoubleValue m_TxtPinX = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_TxtPinY = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_TxtWidth = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_TxtHeight = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_TxtLocPinX = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_TxtLocPinY = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_TxtAngle = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);

    /**
     */
    TextXForm(Node parent) {
        m_Node = new TextXFormNode(this, parent);
    }


    /** Gets the underlying Node. */
    Node getNode() {
        return m_Node;
    }

    /** Gets the node name constant. */
    String getNodeName() {
        return DGConst.TextXFormConst.TEXT_X_FORM;
    }

    /** Indicates whether the object is in its default state. */
    boolean isDefault() {
        return m_Del == ShareConst.BOOL_DEFAULT &&
               m_TxtPinX.isDefault() &&
               m_TxtPinY.isDefault() &&
               m_TxtWidth.isDefault() &&
               m_TxtHeight.isDefault() &&
               m_TxtLocPinX.isDefault() &&
               m_TxtLocPinY.isDefault() &&
               m_TxtAngle.isDefault();
    }

    /**
     * Gets or sets the deletion flag.
     *
     * @return the deletion flag.
     */
    public int getDel() {
        return m_Del;
    }

    /**
     * Sets the deletion flag.
     *
     * @param value the new deletion flag.
     */
    public void setDel(int value) {
        m_Del = value;
    }

    /**
     * Specifies the x-coordinate of the text block's center of rotation in relation to the origin of the shape. The default formula, which evaluates to the horizontal center of the shape, is F="Width*0.5".
     *
     * @return the x-coordinate of the text block's center of rotation in relation to the origin of the shape. The default formula, which evaluates to the horizontal center of the shape, is F="Width*0.5".
     */
    public DoubleValue getTxtPinX() {
        return m_TxtPinX;
    }

    /**
     * Sets the x-coordinate of the text block's center of rotation in relation to the origin of the shape. The default formula, which evaluates to the horizontal center of the shape, is F="Width*0.5".
     *
     * @param value the new x-coordinate of the text block's center of rotation in relation to the origin of the shape. The default formula, which evaluates to the horizontal center of the shape, is F="Width*0.5".
     */
    public void setTxtPinX(DoubleValue value) {
        m_TxtPinX = value;
    }

    /**
     * Specifies the y-coordinate of the text block's center of rotation in relation to the origin of the shape. The default formula, which evaluates to the vertical center of the shape, is F="Height*0.5".
     *
     * @return the y-coordinate of the text block's center of rotation in relation to the origin of the shape. The default formula, which evaluates to the vertical center of the shape, is F="Height*0.5".
     */
    public DoubleValue getTxtPinY() {
        return m_TxtPinY;
    }

    /**
     * Sets the y-coordinate of the text block's center of rotation in relation to the origin of the shape. The default formula, which evaluates to the vertical center of the shape, is F="Height*0.5".
     *
     * @param value the new y-coordinate of the text block's center of rotation in relation to the origin of the shape. The default formula, which evaluates to the vertical center of the shape, is F="Height*0.5".
     */
    public void setTxtPinY(DoubleValue value) {
        m_TxtPinY = value;
    }

    /**
     * Specifies the width of the text block. The default formula, which evaluates to the width of the shape, is F="Width*1".
     *
     * @return the width of the text block. The default formula, which evaluates to the width of the shape, is F="Width*1".
     */
    public DoubleValue getTxtWidth() {
        return m_TxtWidth;
    }

    /**
     * Sets the width of the text block. The default formula, which evaluates to the width of the shape, is F="Width*1".
     *
     * @param value the new width of the text block. The default formula, which evaluates to the width of the shape, is F="Width*1".
     */
    public void setTxtWidth(DoubleValue value) {
        m_TxtWidth = value;
    }

    /**
     * Specifies the height of the text block. The default formula, which evaluates to the height of the shape, is F="Height*1".
     *
     * @return the height of the text block. The default formula, which evaluates to the height of the shape, is F="Height*1".
     */
    public DoubleValue getTxtHeight() {
        return m_TxtHeight;
    }

    /**
     * Sets the height of the text block. The default formula, which evaluates to the height of the shape, is F="Height*1".
     *
     * @param value the new height of the text block. The default formula, which evaluates to the height of the shape, is F="Height*1".
     */
    public void setTxtHeight(DoubleValue value) {
        m_TxtHeight = value;
    }

    /**
     * Specifies the x-coordinate of the text block's center of rotation in relation to the origin of the text block. The default formula, which evaluates to the horizontal center of the text block, is F="TxtWidth*0.5".
     *
     * @return the x-coordinate of the text block's center of rotation in relation to the origin of the text block. The default formula, which evaluates to the horizontal center of the text block, is F="TxtWidth*0.5".
     */
    public DoubleValue getTxtLocPinX() {
        return m_TxtLocPinX;
    }

    /**
     * Sets the x-coordinate of the text block's center of rotation in relation to the origin of the text block. The default formula, which evaluates to the horizontal center of the text block, is F="TxtWidth*0.5".
     *
     * @param value the new x-coordinate of the text block's center of rotation in relation to the origin of the text block. The default formula, which evaluates to the horizontal center of the text block, is F="TxtWidth*0.5".
     */
    public void setTxtLocPinX(DoubleValue value) {
        m_TxtLocPinX = value;
    }

    /**
     * Specifies the y-coordinate of the text block's center of rotation relative to the origin of the text block. The default formula, which evaluates to the vertical center of the text block, is F="TxtHeight*0.5".
     *
     * @return the y-coordinate of the text block's center of rotation relative to the origin of the text block. The default formula, which evaluates to the vertical center of the text block, is F="TxtHeight*0.5".
     */
    public DoubleValue getTxtLocPinY() {
        return m_TxtLocPinY;
    }

    /**
     * Sets the y-coordinate of the text block's center of rotation relative to the origin of the text block. The default formula, which evaluates to the vertical center of the text block, is F="TxtHeight*0.5".
     *
     * @param value the new y-coordinate of the text block's center of rotation relative to the origin of the text block. The default formula, which evaluates to the vertical center of the text block, is F="TxtHeight*0.5".
     */
    public void setTxtLocPinY(DoubleValue value) {
        m_TxtLocPinY = value;
    }

    /**
     * Specifies the text block's current angle of rotation in relation to the x-axis of the shape. The default is 0 degrees.
     *
     * @return the text block's current angle of rotation in relation to the x-axis of the shape. The default is 0 degrees.
     */
    public DoubleValue getTxtAngle() {
        return m_TxtAngle;
    }

    /**
     * Sets the text block's current angle of rotation in relation to the x-axis of the shape. The default is 0 degrees.
     *
     * @param value the new text block's current angle of rotation in relation to the x-axis of the shape. The default is 0 degrees.
     */
    public void setTxtAngle(DoubleValue value) {
        m_TxtAngle = value;
    }


    /**
     * Creates a deep copy of this instance.
     */
    @Override
    public Object clone() {
        try {
            Object copy = super.clone(); // shallow copy
            CloneHelper.createDeepCopy(copy);
            return copy;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }


    /**
     * Internal node class representing the text transform node.
     */
    static class TextXFormNode extends Node {
        private TextXForm m_obj;

        /**
         */
        TextXFormNode(TextXForm obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        TextXFormNode(TextXForm obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }
    }
}
