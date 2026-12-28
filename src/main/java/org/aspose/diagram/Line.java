package org.aspose.diagram;

/**
 * Contains elements specifying general positioning information about a shape.
 */
public class Line implements Cloneable {

    // Private fields
    private int m_Del = ShareConst.BOOL_DEFAULT;
    private Node m_Node;
    private DoubleValue m_LineWeight = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private ColorValue m_LineColor = new ColorValue(ShareConst.EMPTY, MeasureConst.UNDEFINED);
    private LinePattern m_LinePattern = new LinePattern(LinePatternValue.UNDEFINED);
    private DoubleValue m_Rounding = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private ArrowSize m_EndArrowSize = new ArrowSize(ArrowSizeValue.UNDEFINED);
    private IntValue m_BeginArrow = new IntValue(ShareConst.INT_DEFAULT, MeasureConst.UNDEFINED);
    private IntValue m_EndArrow = new IntValue(ShareConst.INT_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_LineCap = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private ArrowSize m_BeginArrowSize = new ArrowSize(ArrowSizeValue.UNDEFINED);
    private DoubleValue m_LineColorTrans = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private GradientFill m_GradientLine;
    private int m_FillType;
    private CompoundType m_CompoundType = new CompoundType(CompoundTypeValue.UNDEFINED);

    /**
     */
    Line(Node parent) {
        this.m_Node = new LineNode(this, parent);
        this.m_GradientLine = new GradientFill(getNode());
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return DGConst.LineConst.LINE;
    }

    boolean isDefault() {
        return m_Del == ShareConst.BOOL_DEFAULT &&
               m_LineWeight.isDefault() &&
               m_LineColor.isDefault() &&
               m_LinePattern.isDefault() &&
               m_Rounding.isDefault() &&
               m_EndArrowSize.isDefault() &&
               m_BeginArrow.isDefault() &&
               m_EndArrow.isDefault() &&
               m_LineCap.isDefault() &&
               m_BeginArrowSize.isDefault() &&
               m_LineColorTrans.isDefault();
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
     * Specifies the line weight of a shape. Line weight is independent of the scale of the drawing. If the drawing is scaled, the line weight remains the same.
     *
     * @return the line weight of a shape. Line weight is independent of the scale of the drawing. If the drawing is scaled, the line weight remains the same.
     */
    public DoubleValue getLineWeight() {
        return m_LineWeight;
    }

    /**
     * Sets the line weight of a shape. Line weight is independent of the scale of the drawing. If the drawing is scaled, the line weight remains the same.
     *
     * @param value the new line weight of a shape. Line weight is independent of the scale of the drawing. If the drawing is scaled, the line weight remains the same.
     */
    public void setLineWeight(DoubleValue value) {
        m_LineWeight = value;
    }

    /**
     * Contains the current gradient line formatting values for the shape.
     *
     * @return the current gradient line formatting values for the shape.
     */
    public GradientFill getGradientLine() {
        return this.m_GradientLine;
    }

    /**
     * Specifies the line color of the shape.
     *
     * @return the line color of the shape.
     */
    public ColorValue getLineColor() {
        return m_LineColor;
    }

    /**
     * Sets the line color of the shape.
     *
     * @param value the new line color of the shape.
     */
    public void setLineColor(ColorValue value) {
        m_LineColor = value;
    }

    /**
     * Specifies the line CompoundType of the shape.
     *
     * @return the line CompoundType of the shape.
     */
    public CompoundType getCompoundType() {
        return m_CompoundType;
    }

    /**
     * Sets the line CompoundType of the shape.
     *
     * @param value the new line CompoundType of the shape.
     */
    public void setCompoundType(CompoundType value) {
        m_CompoundType = value;
    }

    /**
     * Specifies the line pattern of the shape.
     *
     * @return the line pattern of the shape.
     */
    public LinePattern getLinePattern() {
        return m_LinePattern;
    }

    /**
     * Sets the line pattern of the shape.
     *
     * @param value the new line pattern of the shape.
     */
    public void setLinePattern(LinePattern value) {
        m_LinePattern = value;
    }

    /**
     * Specifies the radius of the rounding arc applied where two contiguous segments of a path meet. For example, rounding can be used to give a rectangle rounded corners.
     *
     * @return the radius of the rounding arc applied where two contiguous segments of a path meet. For example, rounding can be used to give a rectangle rounded corners.
     */
    public DoubleValue getRounding() {
        return m_Rounding;
    }

    /**
     * Sets the radius of the rounding arc applied where two contiguous segments of a path meet. For example, rounding can be used to give a rectangle rounded corners.
     *
     * @param value the new radius of the rounding arc applied where two contiguous segments of a path meet. For example, rounding can be used to give a rectangle rounded corners.
     */
    public void setRounding(DoubleValue value) {
        m_Rounding = value;
    }

    /**
     * Specifies the size of the arrowhead at the end of the line.
     *
     * @return the size of the arrowhead at the end of the line.
     */
    public ArrowSize getEndArrowSize() {
        return m_EndArrowSize;
    }

    /**
     * Sets the size of the arrowhead at the end of the line.
     *
     * @param value the new size of the arrowhead at the end of the line.
     */
    public void setEndArrowSize(ArrowSize value) {
        m_EndArrowSize = value;
    }

    /**
     * Indicates whether a line has an arrowhead or other line end format at its first vertex. Enter a number from 0 to 45 or the USE function with the name of a custom line end.
     *
     * @return a line has an arrowhead or other line end format at its first vertex. Enter a number from 0 to 45 or the USE function with the name of a custom line end.
     */
    public IntValue getBeginArrow() {
        return m_BeginArrow;
    }

    /**
     * Sets whether a line has an arrowhead or other line end format at its first vertex. Enter a number from 0 to 45 or the USE function with the name of a custom line end.
     *
     * @param value the new line has an arrowhead or other line end format at its first vertex. Enter a number from 0 to 45 or the USE function with the name of a custom line end.
     */
    public void setBeginArrow(IntValue value) {
        m_BeginArrow = value;
    }

    /**
     * Indicates whether a line has an arrowhead or other line-end format at its last vertex.
     *
     * @return a line has an arrowhead or other line-end format at its last vertex.
     */
    public IntValue getEndArrow() {
        return m_EndArrow;
    }

    /**
     * Sets whether a line has an arrowhead or other line-end format at its last vertex.
     *
     * @param value the new line has an arrowhead or other line-end format at its last vertex.
     */
    public void setEndArrow(IntValue value) {
        m_EndArrow = value;
    }

    /**
     * Specifies whether a line has rounded or square line ends.
     *
     * @return a line has rounded or square line ends.
     */
    public BoolValue getLineCap() {
        return m_LineCap;
    }

    /**
     * Sets whether a line has rounded or square line ends.
     *
     * @param value the new line has rounded or square line ends.
     */
    public void setLineCap(BoolValue value) {
        m_LineCap = value;
    }

    /**
     * Determines the size of the arrowhead at the beginning of the line. Enter a number from 0 to 6.
     *
     * @return the size of the arrowhead at the beginning of the line. Enter a number from 0 to 6.
     */
    public ArrowSize getBeginArrowSize() {
        return m_BeginArrowSize;
    }

    /**
     * Sets the size of the arrowhead at the beginning of the line. Enter a number from 0 to 6.
     *
     * @param value the new size of the arrowhead at the beginning of the line. Enter a number from 0 to 6.
     */
    public void setBeginArrowSize(ArrowSize value) {
        m_BeginArrowSize = value;
    }

    /**
     * Specifies the transparency level of a shape's line color, from 0 (opaque) to 1 (completely transparent). The default is 0.
     *
     * @return the transparency level of a shape's line color, from 0 (opaque) to 1 (completely transparent). The default is 0.
     */
    public DoubleValue getLineColorTrans() {
        return m_LineColorTrans;
    }

    /**
     * Sets the transparency level of a shape's line color, from 0 (opaque) to 1 (completely transparent). The default is 0.
     *
     * @param value the new transparency level of a shape's line color, from 0 (opaque) to 1 (completely transparent). The default is 0.
     */
    public void setLineColorTrans(DoubleValue value) {
        m_LineColorTrans = value;
    }

    int getFillType() {
        return m_FillType;
    }

    void setFillType(int value) {
        m_FillType = value;
    }

    

    /**
     * Creates deep copy of this instance.
     */
    @Override
    public Object clone() {
        try {
            Object copy = super.clone(); // shallow copy
            CloneHelper.createDeepCopy(copy);
            return copy;
        } catch (CloneNotSupportedException e) {
            // This should never happen because we implement Cloneable
            throw new RuntimeException(e);
        }
    }

    // -------------------------------------------------------------------------
    // -------------------------------------------------------------------------

    static class LineNode extends Node {
        private Line m_obj;

        LineNode(Line obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        LineNode(Line obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }
    }
}
