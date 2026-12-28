package org.aspose.diagram;

/**
 * Contains the paragraph formatting elements for the shape's text, such as indents,
 * line spacing, bullets, and horizontal alignment of paragraphs.
 */
public class Para implements Cloneable {

    private int m_Del = ShareConst.BOOL_DEFAULT;
    private int m_IX = ShareConst.INT_DEFAULT;
    private Node m_Node;
    private DoubleValue m_IndFirst = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_IndLeft = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_IndRight = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_SpLine = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_SpBefore = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_SpAfter = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private HorzAlign m_HorzAlign = new HorzAlign(HorzAlignValue.UNDEFINED);
    private Bullet m_Bullet = new Bullet(BulletValue.UNDEFINED);
    private Str2Value m_BulletStr = new Str2Value(ShareConst.EMPTY);
    private IntValue m_BulletFont = new IntValue(ShareConst.INT_DEFAULT, MeasureConst.UNDEFINED);
    private LocalizeFont m_LocalizeBulletFont = new LocalizeFont(LocalizeFontValue.UNDEFINED);
    private DoubleValue m_BulletFontSize = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_TextPosAfterBullet = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_Flags = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private int m_CharCount = 0;

    // Constructors
    public Para() {
        this(null);
    }

    Para(Node parent) {
        m_Node = new ParaNode(this, parent);
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return DGConst.ParaConst.PARA;
    }

    /**
     * Is default state of object
     */
    boolean isDefault() {
        return m_Del == ShareConst.BOOL_DEFAULT &&
               m_IX == ShareConst.INT_DEFAULT &&
               m_IndFirst.isDefault() &&
               m_IndLeft.isDefault() &&
               m_IndRight.isDefault() &&
               m_SpLine.isDefault() &&
               m_SpBefore.isDefault() &&
               m_SpAfter.isDefault() &&
               m_HorzAlign.isDefault() &&
               m_Bullet.isDefault() &&
               m_BulletStr.isDefault() &&
               m_BulletFont.isDefault() &&
               m_LocalizeBulletFont.isDefault() &&
               m_BulletFontSize.isDefault() &&
               m_TextPosAfterBullet.isDefault() &&
               m_Flags.isDefault();
    }

    // Public properties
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
     * Specifies the distance the first line of each paragraph in the shape's text block is indented from the left indent of the paragraph. This value is independent of the scale of the drawing. If the drawing is scaled, the first line indent remains the same.
     *
     * @return the distance the first line of each paragraph in the shape's text block is indented from the left indent of the paragraph. This value is independent of the scale of the drawing. If the drawing is scaled, the first line indent remains the same.
     */
    public DoubleValue getIndFirst() {
        return m_IndFirst;
    }

    /**
     * Sets the distance the first line of each paragraph in the shape's text block is indented from the left indent of the paragraph. This value is independent of the scale of the drawing. If the drawing is scaled, the first line indent remains the same.
     *
     * @param value the new distance the first line of each paragraph in the shape's text block is indented from the left indent of the paragraph. This value is independent of the scale of the drawing. If the drawing is scaled, the first line indent remains the same.
     */
    public void setIndFirst(DoubleValue value) {
        m_IndFirst = value;
    }

    /**
     * Specifies the distance all lines of text in a paragraph are indented from the left margin of the text block. This value is independent of the scale of the drawing. If the drawing is scaled, the left indent remains the same.
     *
     * @return the distance all lines of text in a paragraph are indented from the left margin of the text block. This value is independent of the scale of the drawing. If the drawing is scaled, the left indent remains the same.
     */
    public DoubleValue getIndLeft() {
        return m_IndLeft;
    }

    /**
     * Sets the distance all lines of text in a paragraph are indented from the left margin of the text block. This value is independent of the scale of the drawing. If the drawing is scaled, the left indent remains the same.
     *
     * @param value the new distance all lines of text in a paragraph are indented from the left margin of the text block. This value is independent of the scale of the drawing. If the drawing is scaled, the left indent remains the same.
     */
    public void setIndLeft(DoubleValue value) {
        m_IndLeft = value;
    }

    /**
     * Specifies the distance all lines of text in a paragraph are indented from the right margin of the text block. This value is independent of the scale of the drawing. If the drawing is scaled, the right indent remains the same.
     *
     * @return the distance all lines of text in a paragraph are indented from the right margin of the text block. This value is independent of the scale of the drawing. If the drawing is scaled, the right indent remains the same.
     */
    public DoubleValue getIndRight() {
        return m_IndRight;
    }

    /**
     * Sets the distance all lines of text in a paragraph are indented from the right margin of the text block. This value is independent of the scale of the drawing. If the drawing is scaled, the right indent remains the same.
     *
     * @param value the new distance all lines of text in a paragraph are indented from the right margin of the text block. This value is independent of the scale of the drawing. If the drawing is scaled, the right indent remains the same.
     */
    public void setIndRight(DoubleValue value) {
        m_IndRight = value;
    }

    /**
     * Specifies the distance between one line of text and the next, where 100% is the height of a text line.
     *
     * @return the distance between one line of text and the next, where 100% is the height of a text line.
     */
    public DoubleValue getSpLine() {
        return m_SpLine;
    }

    /**
     * Sets the distance between one line of text and the next, where 100% is the height of a text line.
     *
     * @param value the new distance between one line of text and the next, where 100% is the height of a text line.
     */
    public void setSpLine(DoubleValue value) {
        m_SpLine = value;
    }

    /**
     * Specifies the amount of space inserted before each paragraph in the shape's text block.
     *
     * @return the amount of space inserted before each paragraph in the shape's text block.
     */
    public DoubleValue getSpBefore() {
        return m_SpBefore;
    }

    /**
     * Sets the amount of space inserted before each paragraph in the shape's text block.
     *
     * @param value the new amount of space inserted before each paragraph in the shape's text block.
     */
    public void setSpBefore(DoubleValue value) {
        m_SpBefore = value;
    }

    /**
     * Specifies the amount of space inserted after each paragraph in the shape's text block.
     *
     * @return the amount of space inserted after each paragraph in the shape's text block.
     */
    public DoubleValue getSpAfter() {
        return m_SpAfter;
    }

    /**
     * Sets the amount of space inserted after each paragraph in the shape's text block.
     *
     * @param value the new amount of space inserted after each paragraph in the shape's text block.
     */
    public void setSpAfter(DoubleValue value) {
        m_SpAfter = value;
    }

    /**
     * Specifies the horizontal alignment of text in the shape's text block.
     *
     * @return the horizontal alignment of text in the shape's text block.
     */
    public HorzAlign getHorzAlign() {
        return m_HorzAlign;
    }

    /**
     * Sets the horizontal alignment of text in the shape's text block.
     *
     * @param value the new horizontal alignment of text in the shape's text block.
     */
    public void setHorzAlign(HorzAlign value) {
        m_HorzAlign = value;
    }

    /**
     * Determines the bullet style.
     *
     * @return the bullet style.
     */
    public Bullet getBullet() {
        return m_Bullet;
    }

    /**
     * Sets the bullet style.
     *
     * @param value the new bullet style.
     */
    public void setBullet(Bullet value) {
        m_Bullet = value;
    }

    /**
     * "Used to create a custom bullet style. Enter the style as a string (within quotation marks). For example, you could enter the string, ""ooo.""".
     *
     * @return "Used to create a custom bullet style. Enter the style as a string (within quotation marks). For example, you could enter the string, ""ooo.""".
     */
    public Str2Value getBulletStr() {
        return m_BulletStr;
    }

    /**
     * Sets the bullet str.
     *
     * @param value the new bullet str.
     */
    public void setBulletStr(Str2Value value) {
        m_BulletStr = value;
    }

    /**
     * Represents the number of the font used to format the text when a custom bullet string is specified and the value in the Bullet element is non-zero.
     *
     * @return the number of the font used to format the text when a custom bullet string is specified and the value in the Bullet element is non-zero.
     */
    public IntValue getBulletFont() {
        return m_BulletFont;
    }

    /**
     * Sets the number of the font used to format the text when a custom bullet string is specified and the value in the Bullet element is non-zero.
     *
     * @param value the new number of the font used to format the text when a custom bullet string is specified and the value in the Bullet element is non-zero.
     */
    public void setBulletFont(IntValue value) {
        m_BulletFont = value;
    }

    /**
     * Specifies whether the bullet font should be localized (translated into another language).
     *
     * @return the bullet font should be localized (translated into another language).
     */
    public LocalizeFont getLocalizeBulletFont() {
        return m_LocalizeBulletFont;
    }

    /**
     * Sets whether the bullet font should be localized (translated into another language).
     *
     * @param value the new bullet font should be localized (translated into another language).
     */
    public void setLocalizeBulletFont(LocalizeFont value) {
        m_LocalizeBulletFont = value;
    }

    /**
     * Specifies the size of a bullet.
     *
     * @return the size of a bullet.
     */
    public DoubleValue getBulletFontSize() {
        return m_BulletFontSize;
    }

    /**
     * Sets the size of a bullet.
     *
     * @param value the new size of a bullet.
     */
    public void setBulletFontSize(DoubleValue value) {
        m_BulletFontSize = value;
    }

    /**
     * Represents the distance between the first line of the paragraph and the bullet.
     *
     * @return the distance between the first line of the paragraph and the bullet.
     */
    public DoubleValue getTextPosAfterBullet() {
        return m_TextPosAfterBullet;
    }

    /**
     * Sets the distance between the first line of the paragraph and the bullet.
     *
     * @param value the new distance between the first line of the paragraph and the bullet.
     */
    public void setTextPosAfterBullet(DoubleValue value) {
        m_TextPosAfterBullet = value;
    }

    /**
     * Indicates whether the text direction is left to right or right to left.
     *
     * @return the text direction is left to right or right to left.
     */
    public BoolValue getFlags() {
        return m_Flags;
    }

    /**
     * Sets whether the text direction is left to right or right to left.
     *
     * @param value the new text direction is left to right or right to left.
     */
    public void setFlags(BoolValue value) {
        m_Flags = value;
    }

    int getCharCount() {
        return m_CharCount;
    }

    void setCharCount(int value) {
        m_CharCount = value;
    }

    // ICloneable member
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

    /**
     */
    static class ParaNode extends Node {
        private Para m_obj;

        ParaNode(Para obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        ParaNode(Para obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }

        @Override
        protected String getInternalPath() {
            return super.getInternalPath() + String.format(ShareConst.Index, m_obj.getIX());
        }
    }
}
