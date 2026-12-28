package org.aspose.diagram;

/**
 * Contains elements that specify the alignment, margins, and default tab stop positions of text in a shape's text block.
 */
public class TextBlock implements Cloneable {

    // Private fields
    private int m_Del = ShareConst.BOOL_DEFAULT;
    private Node m_Node;
    private DoubleValue m_LeftMargin = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_RightMargin = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_TopMargin = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_BottomMargin = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private VerticalAlign m_VerticalAlign = new VerticalAlign(VerticalAlignValue.UNDEFINED);
    private ColorValue m_TextBkgnd = new ColorValue(ShareConst.EMPTY, MeasureConst.UNDEFINED);
    private DoubleValue m_DefaultTabStop = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private TextDirection m_TextDirection = new TextDirection(TextDirectionValue.UNDEFINED);
    private DoubleValue m_TextBkgndTrans = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);

    TextBlock(Node parent) {
        m_Node = new TextBlockNode(this, parent);
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return DGConst.TextBlockConst.TEXT_BLOCK;
    }

    boolean isDefault() {
        return m_Del == ShareConst.BOOL_DEFAULT &&
               m_LeftMargin.isDefault() &&
               m_RightMargin.isDefault() &&
               m_TopMargin.isDefault() &&
               m_BottomMargin.isDefault() &&
               m_VerticalAlign.isDefault() &&
               m_TextBkgnd.isDefault() &&
               m_DefaultTabStop.isDefault() &&
               m_TextDirection.isDefault() &&
               m_TextBkgndTrans.isDefault();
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
     * Specifies the distance between the left border of the text block and the text it contains. This value is independent of the scale of the drawing. If the drawing is scaled, the left margin remains the same.
     *
     * @return the distance between the left border of the text block and the text it contains. This value is independent of the scale of the drawing. If the drawing is scaled, the left margin remains the same.
     */
    public DoubleValue getLeftMargin() {
        return m_LeftMargin;
    }

    /**
     * Sets the distance between the left border of the text block and the text it contains. This value is independent of the scale of the drawing. If the drawing is scaled, the left margin remains the same.
     *
     * @param value the new distance between the left border of the text block and the text it contains. This value is independent of the scale of the drawing. If the drawing is scaled, the left margin remains the same.
     */
    public void setLeftMargin(DoubleValue value) {
        m_LeftMargin = value;
    }

    /**
     * Specifies the distance between the right border of the text block and the text it contains. This value is independent of the scale of the drawing. If the drawing is scaled, the right margin remains the same.
     *
     * @return the distance between the right border of the text block and the text it contains. This value is independent of the scale of the drawing. If the drawing is scaled, the right margin remains the same.
     */
    public DoubleValue getRightMargin() {
        return m_RightMargin;
    }

    /**
     * Sets the distance between the right border of the text block and the text it contains. This value is independent of the scale of the drawing. If the drawing is scaled, the right margin remains the same.
     *
     * @param value the new distance between the right border of the text block and the text it contains. This value is independent of the scale of the drawing. If the drawing is scaled, the right margin remains the same.
     */
    public void setRightMargin(DoubleValue value) {
        m_RightMargin = value;
    }

    /**
     * Specifies the distance between the top border of the text block and the first line of text it contains.
     *
     * @return the distance between the top border of the text block and the first line of text it contains.
     */
    public DoubleValue getTopMargin() {
        return m_TopMargin;
    }

    /**
     * Sets the distance between the top border of the text block and the first line of text it contains.
     *
     * @param value the new distance between the top border of the text block and the first line of text it contains.
     */
    public void setTopMargin(DoubleValue value) {
        m_TopMargin = value;
    }

    /**
     * Determines the distance between the bottom border of the text block and the last line of text it contains. The default is 4 pt. This value is independent of the scale of the drawing. If the drawing is scaled, the bottom margin remains the same.
     *
     * @return the distance between the bottom border of the text block and the last line of text it contains. The default is 4 pt. This value is independent of the scale of the drawing. If the drawing is scaled, the bottom margin remains the same.
     */
    public DoubleValue getBottomMargin() {
        return m_BottomMargin;
    }

    /**
     * Sets the distance between the bottom border of the text block and the last line of text it contains. The default is 4 pt. This value is independent of the scale of the drawing. If the drawing is scaled, the bottom margin remains the same.
     *
     * @param value the new distance between the bottom border of the text block and the last line of text it contains. The default is 4 pt. This value is independent of the scale of the drawing. If the drawing is scaled, the bottom margin remains the same.
     */
    public void setBottomMargin(DoubleValue value) {
        m_BottomMargin = value;
    }

    /**
     * Specifies the vertical alignment of text within the text block.
     *
     * @return the vertical alignment of text within the text block.
     */
    public VerticalAlign getVerticalAlign() {
        return m_VerticalAlign;
    }

    /**
     * Sets the vertical alignment of text within the text block.
     *
     * @param value the new vertical alignment of text within the text block.
     */
    public void setVerticalAlign(VerticalAlign value) {
        m_VerticalAlign = value;
    }

    /**
     * Specifies the text background color for a shape.
     *
     * @return the text background color for a shape.
     */
    public ColorValue getTextBkgnd() {
        return m_TextBkgnd;
    }

    /**
     * Sets the text background color for a shape.
     *
     * @param value the new text background color for a shape.
     */
    public void setTextBkgnd(ColorValue value) {
        m_TextBkgnd = value;
    }

    /**
     * Specifies the interval of the default tab stops in a text block.
     *
     * @return the interval of the default tab stops in a text block.
     */
    public DoubleValue getDefaultTabStop() {
        return m_DefaultTabStop;
    }

    /**
     * Sets the interval of the default tab stops in a text block.
     *
     * @param value the new interval of the default tab stops in a text block.
     */
    public void setDefaultTabStop(DoubleValue value) {
        m_DefaultTabStop = value;
    }

    /**
     * Specifies the direction of the characters in a text block.
     *
     * @return the direction of the characters in a text block.
     */
    public TextDirection getTextDirection() {
        return m_TextDirection;
    }

    /**
     * Sets the direction of the characters in a text block.
     *
     * @param value the new direction of the characters in a text block.
     */
    public void setTextDirection(TextDirection value) {
        m_TextDirection = value;
    }

    /**
     * Specifies the transparency level for the background color of a shape's text block, from 0 (completely opaque) to 1 (completely transparent).
     *
     * @return the transparency level for the background color of a shape's text block, from 0 (completely opaque) to 1 (completely transparent).
     */
    public DoubleValue getTextBkgndTrans() {
        return m_TextBkgndTrans;
    }

    /**
     * Sets the transparency level for the background color of a shape's text block, from 0 (completely opaque) to 1 (completely transparent).
     *
     * @param value the new transparency level for the background color of a shape's text block, from 0 (completely opaque) to 1 (completely transparent).
     */
    public void setTextBkgndTrans(DoubleValue value) {
        m_TextBkgndTrans = value;
    }

    @Override
    public Object clone() {
        try {
            Object copy = super.clone(); // shallow copy
            CloneHelper.createDeepCopy(copy); // deep copy helper
            return copy;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    static class TextBlockNode extends Node {
        private TextBlock m_obj;

        TextBlockNode(TextBlock obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        TextBlockNode(TextBlock obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }
    }
}
