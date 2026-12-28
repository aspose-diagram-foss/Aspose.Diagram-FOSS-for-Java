package org.aspose.diagram;

/**
 * Contains the current fill formatting values for the shape and the shape's drop shadow,
 * including pattern, foreground color, and background color.
 */
public class Fill implements Cloneable {

    // Private fields
    private int m_Del = ShareConst.BOOL_DEFAULT;
    private Node m_Node;
    private Fill m_vxFill;
    private int m_ns = Ns.NS2003;
    private ColorValue m_FillForegnd = new ColorValue(ShareConst.EMPTY, MeasureConst.UNDEFINED);
    private ColorValue m_FillBkgnd = new ColorValue(ShareConst.EMPTY, MeasureConst.UNDEFINED);
    private IntValue m_FillPattern = new IntValue(ShareConst.INT_DEFAULT, MeasureConst.UNDEFINED);
    private ColorValue m_ShdwForegnd = new ColorValue(ShareConst.EMPTY, MeasureConst.UNDEFINED);
    private ColorValue m_ShdwBkgnd = new ColorValue(ShareConst.EMPTY, MeasureConst.UNDEFINED);
    private IntValue m_ShdwPattern = new IntValue(ShareConst.INT_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_FillForegndTrans = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_FillBkgndTrans = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_ShdwForegndTrans = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_ShdwBkgndTrans = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private ShapeShdwType m_ShapeShdwType = new ShapeShdwType(ShapeShdwTypeValue.UNDEFINED);
    private ShapeShdwShow m_ShapeShdwShow = new ShapeShdwShow(ShapeShdwShowValue.UNDEFINED);
    private DoubleValue m_ShapeShdwOffsetX = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_ShapeShdwOffsetY = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_ShapeShdwObliqueAngle = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_ShapeShdwScaleFactor = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_ShapeShdwBlur = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private GradientFill m_GradientFill;
    private int m_FillType;

    // ------------------------------------------------------------------------
    // Constructors
    // ------------------------------------------------------------------------

    /**
     */
    Fill(Node parent) {
        this(parent, Ns.NS2003);
    }

    private Fill(Node parent, int ns) {
        this.m_Node = new FillNode(this, parent);
        this.m_ns = ns;
        if (ns == Ns.NS2003) {
            this.m_vxFill = new Fill(parent, Ns.NS2006);
        }
        this.m_GradientFill = new GradientFill(this.m_Node);
    }

    // ------------------------------------------------------------------------
    // Property accessors
    // ------------------------------------------------------------------------

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return DGConst.FillConst.FILL;
    }

    boolean isDefault() {
        return m_Del == ShareConst.BOOL_DEFAULT &&
               m_FillForegnd.isDefault() &&
               m_FillBkgnd.isDefault() &&
               m_FillPattern.isDefault() &&
               m_ShdwForegnd.isDefault() &&
               m_ShdwBkgnd.isDefault() &&
               m_ShdwPattern.isDefault() &&
               m_FillForegndTrans.isDefault() &&
               m_FillBkgndTrans.isDefault() &&
               m_ShdwForegndTrans.isDefault() &&
               m_ShdwBkgndTrans.isDefault() &&
               m_ShapeShdwType.isDefault() &&
               m_ShapeShdwOffsetX.isDefault() &&
               m_ShapeShdwOffsetY.isDefault() &&
               m_ShapeShdwObliqueAngle.isDefault() &&
               m_ShapeShdwScaleFactor.isDefault();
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
        this.m_Del = value;
    }

    int getNs() {
        return m_ns;
    }

    int getFillType() {
        return m_FillType;
    }

    void setFillType(int value) {
        this.m_FillType = value;
    }

    /**
     * Specifies the color used for the foreground (stroke) of the shape's fill pattern.
     *
     * @return the color used for the foreground (stroke) of the shape's fill pattern.
     */
    public ColorValue getFillForegnd() {
        return m_FillForegnd;
    }

    /**
     * Sets the color used for the foreground (stroke) of the shape's fill pattern.
     *
     * @param value the new color used for the foreground (stroke) of the shape's fill pattern.
     */
    public void setFillForegnd(ColorValue value) {
        this.m_FillForegnd = value;
    }

    /**
     * Contains the current gradient fill formatting values for the shape.
     *
     * @return the current gradient fill formatting values for the shape.
     */
    public GradientFill getGradientFill() {
        return this.m_GradientFill;
    }

    void setGradientFill(GradientFill fill) {
        this.m_GradientFill = fill;
    }

    /**
     * Specifies the color used for the background of the shape's fill pattern.
     *
     * @return the color used for the background of the shape's fill pattern.
     */
    public ColorValue getFillBkgnd() {
        return m_FillBkgnd;
    }

    /**
     * Sets the color used for the background of the shape's fill pattern.
     *
     * @param value the new color used for the background of the shape's fill pattern.
     */
    public void setFillBkgnd(ColorValue value) {
        this.m_FillBkgnd = value;
    }

    /**
     * Specifies the fill pattern for the shape.
     *
     * @return the fill pattern for the shape.
     */
    public IntValue getFillPattern() {
        return m_FillPattern;
    }

    /**
     * Sets the fill pattern for the shape.
     *
     * @param value the new fill pattern for the shape.
     */
    public void setFillPattern(IntValue value) {
        this.m_FillPattern = value;
    }

    /**
     * Specifies the color used for the foreground (stroke) of the shape's drop shadow fill pattern.
     *
     * @return the color used for the foreground (stroke) of the shape's drop shadow fill pattern.
     */
    public ColorValue getShdwForegnd() {
        return m_ShdwForegnd;
    }

    /**
     * Sets the color used for the foreground (stroke) of the shape's drop shadow fill pattern.
     *
     * @param value the new color used for the foreground (stroke) of the shape's drop shadow fill pattern.
     */
    public void setShdwForegnd(ColorValue value) {
        this.m_ShdwForegnd = value;
    }

    /**
     * Specifies the color used for the background (fill) of the shape's drop shadow fill pattern.
     *
     * @return the color used for the background (fill) of the shape's drop shadow fill pattern.
     */
    public ColorValue getShdwBkgnd() {
        return m_ShdwBkgnd;
    }

    /**
     * Sets the color used for the background (fill) of the shape's drop shadow fill pattern.
     *
     * @param value the new color used for the background (fill) of the shape's drop shadow fill pattern.
     */
    public void setShdwBkgnd(ColorValue value) {
        this.m_ShdwBkgnd = value;
    }

    /**
     * Specifies the fill pattern for a shape's shadow.
     *
     * @return the fill pattern for a shape's shadow.
     */
    public IntValue getShdwPattern() {
        return m_ShdwPattern;
    }

    /**
     * Sets the fill pattern for a shape's shadow.
     *
     * @param value the new fill pattern for a shape's shadow.
     */
    public void setShdwPattern(IntValue value) {
        this.m_ShdwPattern = value;
    }

    /**
     * Specifies the transparency level for the foreground (fill) color of the shape's fill pattern, from 0 (completely opaque) to 1 (completely transparent).
     *
     * @return the transparency level for the foreground (fill) color of the shape's fill pattern, from 0 (completely opaque) to 1 (completely transparent).
     */
    public DoubleValue getFillForegndTrans() {
        return m_FillForegndTrans;
    }

    /**
     * Sets the transparency level for the foreground (fill) color of the shape's fill pattern, from 0 (completely opaque) to 1 (completely transparent).
     *
     * @param value the new transparency level for the foreground (fill) color of the shape's fill pattern, from 0 (completely opaque) to 1 (completely transparent).
     */
    public void setFillForegndTrans(DoubleValue value) {
        this.m_FillForegndTrans = value;
    }

    /**
     * Specifies the transparency level for the background (fill) color of the shape's fill pattern, from 0 (completely opaque) to 1 (completely transparent).
     *
     * @return the transparency level for the background (fill) color of the shape's fill pattern, from 0 (completely opaque) to 1 (completely transparent).
     */
    public DoubleValue getFillBkgndTrans() {
        return m_FillBkgndTrans;
    }

    /**
     * Sets the transparency level for the background (fill) color of the shape's fill pattern, from 0 (completely opaque) to 1 (completely transparent).
     *
     * @param value the new transparency level for the background (fill) color of the shape's fill pattern, from 0 (completely opaque) to 1 (completely transparent).
     */
    public void setFillBkgndTrans(DoubleValue value) {
        this.m_FillBkgndTrans = value;
    }

    /**
     * Specifies transparency level for the foreground (stroke) of the shape's drop shadow fill pattern, from 0.0 (completely opaque) to 1.0 (completely transparent).
     *
     * @return transparency level for the foreground (stroke) of the shape's drop shadow fill pattern, from 0.0 (completely opaque) to 1.0 (completely transparent).
     */
    public DoubleValue getShdwForegndTrans() {
        return m_ShdwForegndTrans;
    }

    /**
     * Sets the transparency level for the foreground (stroke) of the shape's drop shadow fill pattern, from 0.0 (completely opaque) to 1.0 (completely transparent).
     *
     * @param value the new shdw foregnd trans.
     */
    public void setShdwForegndTrans(DoubleValue value) {
        this.m_ShdwForegndTrans = value;
    }

    /**
     * Specifies transparency level for the background (fill) of the shape's drop shadow fill pattern, from 0.0 (completely opaque) to 1.0 (completely transparent).
     *
     * @return transparency level for the background (fill) of the shape's drop shadow fill pattern, from 0.0 (completely opaque) to 1.0 (completely transparent).
     */
    public DoubleValue getShdwBkgndTrans() {
        return m_ShdwBkgndTrans;
    }

    /**
     * Sets the transparency level for the background (fill) of the shape's drop shadow fill pattern, from 0.0 (completely opaque) to 1.0 (completely transparent).
     *
     * @param value the new shdw bkgnd trans.
     */
    public void setShdwBkgndTrans(DoubleValue value) {
        this.m_ShdwBkgndTrans = value;
    }

    /**
     * Specifies the type of shadow for a shape.
     *
     * @return the type of shadow for a shape.
     */
    public ShapeShdwType getShapeShdwType() {
        return m_ShapeShdwType;
    }

    /**
     * Sets the type of shadow for a shape.
     *
     * @param value the new type of shadow for a shape.
     */
    public void setShapeShdwType(ShapeShdwType value) {
        this.m_ShapeShdwType = value;
    }

    /**
     * Specifies the type of shadow for a shape.
     *
     * @return the type of shadow for a shape.
     */
    public ShapeShdwShow getShapeShdwShow() {
        return m_ShapeShdwShow;
    }

    /**
     * Sets the type of shadow for a shape.
     *
     * @param value the new type of shadow for a shape.
     */
    public void setShapeShdwShow(ShapeShdwShow value) {
        this.m_ShapeShdwShow = value;
    }

    /**
     * Determines the distance in page units that a shape's shadow is offset horizontally from the shape.
     *
     * @return the distance in page units that a shape's shadow is offset horizontally from the shape.
     */
    public DoubleValue getShapeShdwOffsetX() {
        return m_ShapeShdwOffsetX;
    }

    /**
     * Sets the distance in page units that a shape's shadow is offset horizontally from the shape.
     *
     * @param value the new distance in page units that a shape's shadow is offset horizontally from the shape.
     */
    public void setShapeShdwOffsetX(DoubleValue value) {
        this.m_ShapeShdwOffsetX = value;
    }

    /**
     * Determines the distance in page units that a shape's shadow is offset vertically from the shape.
     *
     * @return the distance in page units that a shape's shadow is offset vertically from the shape.
     */
    public DoubleValue getShapeShdwOffsetY() {
        return m_ShapeShdwOffsetY;
    }

    /**
     * Sets the distance in page units that a shape's shadow is offset vertically from the shape.
     *
     * @param value the new distance in page units that a shape's shadow is offset vertically from the shape.
     */
    public void setShapeShdwOffsetY(DoubleValue value) {
        this.m_ShapeShdwOffsetY = value;
    }

    /**
     * Specifies the angle of oblique direction of a shape's shadow.
     *
     * @return the angle of oblique direction of a shape's shadow.
     */
    public DoubleValue getShapeShdwObliqueAngle() {
        return m_ShapeShdwObliqueAngle;
    }

    /**
     * Sets the angle of oblique direction of a shape's shadow.
     *
     * @param value the new angle of oblique direction of a shape's shadow.
     */
    public void setShapeShdwObliqueAngle(DoubleValue value) {
        this.m_ShapeShdwObliqueAngle = value;
    }

    /**
     * Specifies the percentage by which the shadow of a shape can be enlarged or reduced.
     *
     * @return the percentage by which the shadow of a shape can be enlarged or reduced.
     */
    public DoubleValue getShapeShdwScaleFactor() {
        return m_ShapeShdwScaleFactor;
    }

    /**
     * Sets the percentage by which the shadow of a shape can be enlarged or reduced.
     *
     * @param value the new percentage by which the shadow of a shape can be enlarged or reduced.
     */
    public void setShapeShdwScaleFactor(DoubleValue value) {
        this.m_ShapeShdwScaleFactor = value;
    }

    /**
     * Specifies the shadow blur size of a shape. cannot draw blur now, but can parse from vsdx now.
     *
     * @return the shadow blur size of a shape. cannot draw blur now, but can parse from vsdx now.
     */
    public DoubleValue getShapeShdwBlur() {
        return m_ShapeShdwBlur;
    }

    /**
     * Sets the shadow blur size of a shape. cannot draw blur now, but can parse from vsdx now.
     *
     * @param value the new shadow blur size of a shape. cannot draw blur now, but can parse from vsdx now.
     */
    public void setShapeShdwBlur(DoubleValue value) {
        this.m_ShapeShdwBlur = value;
    }

    // ------------------------------------------------------------------------
    // Cloneable implementation
    // ------------------------------------------------------------------------

    @Override
    public Object clone() {
        try {
            Fill copy = (Fill) super.clone();
            CloneHelper.createDeepCopy(copy);
            return copy;
        } catch (CloneNotSupportedException e) {
            // This should never happen because we implement Cloneable
            throw new AssertionError(e);
        }
    }

    // ------------------------------------------------------------------------
    // Nested class FillNode
    // ------------------------------------------------------------------------

    /**
     * Internal node class used by Fill.
     */
    static class FillNode extends Node {
        private Fill m_obj;

        FillNode(Fill obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        FillNode(Fill obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }
    }
}
