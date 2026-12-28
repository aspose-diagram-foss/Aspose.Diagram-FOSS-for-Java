package org.aspose.diagram;

/**
 * Locking helps prevent inadvertent changes to the shape but does not prevent Microsoft Visio from resetting values
 * in other circumstances. It also does not protect against changes made in the ShapeSheet window.
 */
public class Protection {

    // Private fields
    private int m_Del = ShareConst.BOOL_DEFAULT;
    private Node m_Node;
    private BoolValue m_LockWidth = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_LockHeight = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_LockMoveX = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_LockMoveY = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_LockAspect = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_LockDelete = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_LockBegin = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_LockEnd = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_LockRotate = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_LockCrop = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_LockVtxEdit = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_LockTextEdit = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_LockFormat = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_LockGroup = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_LockCalcWH = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_LockSelect = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_LockCustProp = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_LockFromGroupFormat = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_LockThemeColors = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_LockThemeEffects = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);

    /**
     * Locking helps prevent inadvertent changes to the shape but does not prevent Microsoft Visio from resetting values in other circumstances. It also does not protect against changes made in the ShapeSheet window.
     */
    Protection(Node parent) {
        m_Node = new ProtectionNode(this, parent);
    }

    // Properties

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return DGConst.ProtectionConst.PROTECTION;
    }

    /** Is default state of object. */
    boolean isDefault() {
        return m_Del == ShareConst.BOOL_DEFAULT &&
               m_LockWidth.isDefault() &&
               m_LockHeight.isDefault() &&
               m_LockMoveX.isDefault() &&
               m_LockMoveY.isDefault() &&
               m_LockAspect.isDefault() &&
               m_LockDelete.isDefault() &&
               m_LockBegin.isDefault() &&
               m_LockEnd.isDefault() &&
               m_LockRotate.isDefault() &&
               m_LockCrop.isDefault() &&
               m_LockVtxEdit.isDefault() &&
               m_LockTextEdit.isDefault() &&
               m_LockFormat.isDefault() &&
               m_LockGroup.isDefault() &&
               m_LockCalcWH.isDefault() &&
               m_LockSelect.isDefault() &&
               m_LockCustProp.isDefault() &&
               m_LockFromGroupFormat.isDefault() &&
               m_LockThemeColors.isDefault() &&
               m_LockThemeEffects.isDefault();
    }

    // Public properties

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
     * Specifies whether the width of the shape is locked so that it remains unchanged when the shape is resized.
     *
     * @return the width of the shape is locked so that it remains unchanged when the shape is resized.
     */
    public BoolValue getLockWidth() {
        return m_LockWidth;
    }

    /**
     * Specifies whether the height of the shape is locked. If locked, its height remains unchanged when the shape is resized.
     *
     * @return the height of the shape is locked. If locked, its height remains unchanged when the shape is resized.
     */
    public BoolValue getLockHeight() {
        return m_LockHeight;
    }

    /**
     * Specifies whether the horizontal position of the shape is locked so that it cannot be moved horizontally.
     *
     * @return the horizontal position of the shape is locked so that it cannot be moved horizontally.
     */
    public BoolValue getLockMoveX() {
        return m_LockMoveX;
    }

    /**
     * Specifies whether the vertical position of the shape is locked so that it cannot be moved vertically.
     *
     * @return the vertical position of the shape is locked so that it cannot be moved vertically.
     */
    public BoolValue getLockMoveY() {
        return m_LockMoveY;
    }

    /**
     * Specifies whether the aspect ratio of the shape is locked. If locked, the shape can only be sized proportionally; it cannot be sized in a single dimension.
     *
     * @return the aspect ratio of the shape is locked. If locked, the shape can only be sized proportionally; it cannot be sized in a single dimension.
     */
    public BoolValue getLockAspect() {
        return m_LockAspect;
    }

    /**
     * Specifies whether a shape is locked against being deleted.
     *
     * @return a shape is locked against being deleted.
     */
    public BoolValue getLockDelete() {
        return m_LockDelete;
    }

    /**
     * Specifies whether the begin point of a 1-D shape is locked to a specific location.
     *
     * @return the begin point of a 1-D shape is locked to a specific location.
     */
    public BoolValue getLockBegin() {
        return m_LockBegin;
    }

    /**
     * Specifies whether the end point of a 1-D shape is locked to a specific location.
     *
     * @return the end point of a 1-D shape is locked to a specific location.
     */
    public BoolValue getLockEnd() {
        return m_LockEnd;
    }

    /**
     * Specifies whether the shape is locked against being rotated with the Rotation tool or the Rotate Left or Rotate Right commands in Microsoft Visio.
     *
     * @return the shape is locked against being rotated with the Rotation tool or the Rotate Left or Rotate Right commands in Microsoft Visio.
     */
    public BoolValue getLockRotate() {
        return m_LockRotate;
    }

    /**
     * Specifies whether a foreign object is locked against being cropped with the Crop tool in Microsoft Visio.
     *
     * @return a foreign object is locked against being cropped with the Crop tool in Microsoft Visio.
     */
    public BoolValue getLockCrop() {
        return m_LockCrop;
    }

    /**
     * Specifies whether the vertices of a shape are locked so that they cannot be edited with any tools on the toolbar.
     *
     * @return the vertices of a shape are locked so that they cannot be edited with any tools on the toolbar.
     */
    public BoolValue getLockVtxEdit() {
        return m_LockVtxEdit;
    }

    /**
     * Specifies whether the text of a shape is locked so that it cannot be edited. However, the text may still be formatted by applying a style, using the Style options on the Font tab of the Text dialog box.
     *
     * @return the text of a shape is locked so that it cannot be edited. However, the text may still be formatted by applying a style, using the Style options on the Font tab of the Text dialog box.
     */
    public BoolValue getLockTextEdit() {
        return m_LockTextEdit;
    }

    /**
     * Specifies whether the formatting of a shape is locked so it cannot be changed. Specifically, this element protects against changing text, line, and fill formatting, or changing which Style element the shape inherits from.
     *
     * @return the formatting of a shape is locked so it cannot be changed. Specifically, this element protects against changing text, line, and fill formatting, or changing which Style element the shape inherits from.
     */
    public BoolValue getLockFormat() {
        return m_LockFormat;
    }

    /**
     * Specifies whether a group is locked so that it cannot be ungrouped.
     *
     * @return a group is locked so that it cannot be ungrouped.
     */
    public BoolValue getLockGroup() {
        return m_LockGroup;
    }

    /**
     * Specifies whether a shape's selection rectangle is locked so it cannot be recalculated when a vertex is edited or an element type is changed in the Geom element.
     *
     * @return a shape's selection rectangle is locked so it cannot be recalculated when a vertex is edited or an element type is changed in the Geom element.
     */
    public BoolValue getLockCalcWH() {
        return m_LockCalcWH;
    }

    /**
     * Specifies whether a shape's selection rectangle is locked so it cannot be recalculated when a vertex is edited or an element type is changed in the Geom element.
     *
     * @return a shape's selection rectangle is locked so it cannot be recalculated when a vertex is edited or an element type is changed in the Geom element.
     */
    public BoolValue getLockSelect() {
        return m_LockSelect;
    }

    /**
     * Determines whether the user can add, delete, or modify custom properties in the user interface (UI) by using the Define Custom Properties dialog box.
     *
     * @return the user can add, delete, or modify custom properties in the user interface (UI) by using the Define Custom Properties dialog box.
     */
    public BoolValue getLockCustProp() {
        return m_LockCustProp;
    }

    /**
     * Allows a subshape to block formatting changes that get applied to a parent group shape in the Visio user interface and would otherwise cascade down to individual group shapes.
     *
     * @return allows a subshape to block formatting changes that get applied to a parent group shape in the Visio user interface and would otherwise cascade down to individual group shapes.
     */
    public BoolValue getLockFromGroupFormat() {
        return m_LockFromGroupFormat;
    }

    /**
     * Prevents users from applying theme colors to the shape.
     *
     * @return prevents users from applying theme colors to the shape.
     */
    public BoolValue getLockThemeColors() {
        return m_LockThemeColors;
    }

    /**
     * Prevents users from applying theme effects to the shape.
     *
     * @return prevents users from applying theme effects to the shape.
     */
    public BoolValue getLockThemeEffects() {
        return m_LockThemeEffects;
    }

    // Nested class

    static class ProtectionNode extends Node {
        private Protection m_obj;

        ProtectionNode(Protection obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        ProtectionNode(Protection obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }
    }
}
