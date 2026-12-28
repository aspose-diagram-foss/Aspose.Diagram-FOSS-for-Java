package org.aspose.diagram;

/**
 * Contains elements that control how you add shapes to a group, move members of a group, and select groups.
 */
public class Group {

    // Private fields
    private int m_Del = ShareConst.BOOL_DEFAULT;
    private Node m_Node;
    private SelectMode m_SelectMode = new SelectMode(SelectModeValue.UNDEFINED);
    private DisplayMode m_DisplayMode = new DisplayMode(DisplayModeValue.UNDEFINED);
    private BoolValue m_IsDropTarget = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_IsSnapTarget = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_IsTextEditTarget = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_DontMoveChildren = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);

    Group(Node parent) {
        this.m_Node = new GroupNode(this, parent);
    }

    Node getNode() {
        return this.m_Node;
    }

    String getNodeName() {
        return DGConst.GroupConst.GROUP;
    }

    /** Is default state of object */
    boolean isDefault() {
        return this.m_Del == ShareConst.BOOL_DEFAULT &&
               this.m_SelectMode.isDefault() &&
               this.m_DisplayMode.isDefault() &&
               this.m_IsDropTarget.isDefault() &&
               this.m_IsSnapTarget.isDefault() &&
               this.m_IsTextEditTarget.isDefault() &&
               this.m_DontMoveChildren.isDefault();
    }

    /**
     * A flag indicating whether the element has been deleted locally. A value of 1 indicates that
     * the element was deleted locally.
     *
     * @return a flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     */
    public int getDel() {
        return this.m_Del;
    }

    /**
     * Sets the flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     *
     * @param value the new flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     */
    public void setDel(int value) {
        this.m_Del = value;
    }

    /**
     * Specifies how the user selects a group shape and its members.
     *
     * @return how the user selects a group shape and its members.
     */
    public SelectMode getSelectMode() {
        return this.m_SelectMode;
    }

    /**
     * Sets the how the user selects a group shape and its members.
     *
     * @param value the new select mode.
     */
    public void setSelectMode(SelectMode value) {
        this.m_SelectMode = value;
    }

    /**
     * When it is contained in a Group element, the DisplayMode element specifies how a group shape
     * and its members are displayed.
     *
     * @return when it is contained in a Group element, the DisplayMode element specifies how a group shape and its members are displayed.
     */
    public DisplayMode getDisplayMode() {
        return this.m_DisplayMode;
    }

    /**
     * Sets the display mode.
     *
     * @param value the new display mode.
     */
    public void setDisplayMode(DisplayMode value) {
        this.m_DisplayMode = value;
    }

    /**
     * Specifies whether the group allows a shape to be added to it when the shape is dropped on the
     * group.
     *
     * @return the group allows a shape to be added to it when the shape is dropped on the group.
     */
    public BoolValue getIsDropTarget() {
        return this.m_IsDropTarget;
    }

    /**
     * Sets whether the group allows a shape to be added to it when the shape is dropped on the group.
     *
     * @param value the new group allows a shape to be added to it when the shape is dropped on the group.
     */
    public void setIsDropTarget(BoolValue value) {
        this.m_IsDropTarget = value;
    }

    /**
     * Specifies whether snapping to a group or to shapes within the group is enabled.
     *
     * @return snapping to a group or to shapes within the group is enabled.
     */
    public BoolValue getIsSnapTarget() {
        return this.m_IsSnapTarget;
    }

    /**
     * Sets whether snapping to a group or to shapes within the group is enabled.
     *
     * @param value the new is snap target.
     */
    public void setIsSnapTarget(BoolValue value) {
        this.m_IsSnapTarget = value;
    }

    /**
     * Specifies how to assign text to a group.
     *
     * @return how to assign text to a group.
     */
    public BoolValue getIsTextEditTarget() {
        return this.m_IsTextEditTarget;
    }

    /**
     * Sets the how to assign text to a group.
     *
     * @param value the new is text edit target.
     */
    public void setIsTextEditTarget(BoolValue value) {
        this.m_IsTextEditTarget = value;
    }

    /**
     * Specifies whether you can drag shapes in a group by using the mouse.
     *
     * @return you can drag shapes in a group by using the mouse.
     */
    public BoolValue getDontMoveChildren() {
        return this.m_DontMoveChildren;
    }

    /**
     * Sets whether you can drag shapes in a group by using the mouse.
     *
     * @param value the new dont move children.
     */
    public void setDontMoveChildren(BoolValue value) {
        this.m_DontMoveChildren = value;
    }

    static class GroupNode extends Node {
        // Private fields
        private Group m_obj;

        GroupNode(Group obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        GroupNode(Group obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return this.m_obj.isDefault();
        }
    }
}
