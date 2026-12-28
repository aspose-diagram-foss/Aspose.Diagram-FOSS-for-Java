package org.aspose.diagram;

/**
 * Defines custom command names that appear on an object's shortcut menu and specifies the actions that the commands take.
 */
public class Act {

    // Private fields
    private String m_Name = ShareConst.EMPTY;
    private String m_NameU = ShareConst.EMPTY;
    private int m_ID = ShareConst.INT_DEFAULT;
    private int m_Del = ShareConst.BOOL_DEFAULT;
    private int m_IX = ShareConst.INT_DEFAULT;
    private Node m_Node;
    private Str2Value m_Menu = new Str2Value(ShareConst.EMPTY);
    private DoubleValue m_Action = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_Checked = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_Disabled = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_ReadOnly = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_Invisible = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_BeginGroup = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_FlyoutChild = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private Str2Value m_TagName = new Str2Value(ShareConst.EMPTY);
    private Str2Value m_ButtonFace = new Str2Value(ShareConst.EMPTY);
    private Str2Value m_SortKey = new Str2Value(ShareConst.EMPTY);

    // Constructors
    public Act() {
        this(null);
    }

    /**
     * Defines custom command names that appear on an object's shortcut menu and specifies the actions that the commands take.
     */
    Act(Node parent) {
        m_Node = new ActNode(this, parent);
        this.setID(1);
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return DGConst.ActConst.ACT;
    }

    /**
     * Is default state of object.
     */
    boolean isDefault() {
        return m_Name.equals(ShareConst.EMPTY) &&
               m_NameU.equals(ShareConst.EMPTY) &&
               m_ID == ShareConst.INT_DEFAULT &&
               m_Del == ShareConst.BOOL_DEFAULT &&
               m_IX == ShareConst.INT_DEFAULT &&
               m_Menu.isDefault() &&
               m_Action.isDefault() &&
               m_Checked.isDefault() &&
               m_Disabled.isDefault() &&
               m_ReadOnly.isDefault() &&
               m_Invisible.isDefault() &&
               m_BeginGroup.isDefault() &&
               m_FlyoutChild.isDefault() &&
               m_TagName.isDefault() &&
               m_ButtonFace.isDefault() &&
               m_SortKey.isDefault();
    }

    // Public properties with getters/setters
    /**
     * The name of the element.
     *
     * @return the name of the element.
     */
    public String getName() {
        return m_Name;
    }

    /**
     * Sets the name of the element.
     *
     * @param value the new name of the element.
     */
    public void setName(String value) {
        m_Name = value;
    }

    /**
     * The universal name of the element.
     *
     * @return the universal name of the element.
     */
    public String getNameU() {
        return m_NameU;
    }

    /**
     * Sets the universal name of the element.
     *
     * @param value the new universal name of the element.
     */
    public void setNameU(String value) {
        m_NameU = value;
    }

    /**
     * The unique ID of the element within its parent element.
     *
     * @return the unique ID of the element within its parent element.
     */
    public int getID() {
        return m_ID;
    }

    /**
     * Sets the unique ID of the element within its parent element.
     *
     * @param value the new unique ID of the element within its parent element.
     */
    public void setID(int value) {
        m_ID = value;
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
     * Specifies the name of the command that appears on the shortcut menu for a shape or page.
     *
     * @return the name of the command that appears on the shortcut menu for a shape or page.
     */
    public Str2Value getMenu() {
        return m_Menu;
    }

    /**
     * Contains the formula to execute when a user clicks the command name defined in the corresponding Menu element.
     *
     * @return the formula to execute when a user clicks the command name defined in the corresponding Menu element.
     */
    public DoubleValue getAction() {
        return m_Action;
    }

    /**
     * Determines whether a check mark is displayed beside the command name on a shape's shortcut menu.
     *
     * @return a check mark is displayed beside the command name on a shape's shortcut menu.
     */
    public BoolValue getChecked() {
        return m_Checked;
    }

    /**
     * Disabled element determines whether the command name is displayed on the shortcut menu.
     *
     * @return disabled element determines whether the command name is displayed on the shortcut menu.
     */
    public BoolValue getDisabled() {
        return m_Disabled;
    }

    /**
     * Determines whether the action on a smart tag or shortcut menu is read-only.
     *
     * @return the action on a smart tag or shortcut menu is read-only.
     */
    public BoolValue getReadOnly() {
        return m_ReadOnly;
    }

    /**
     * Invisible element indicates whether the action is visible on the smart tag or shortcut menu.
     *
     * @return invisible element indicates whether the action is visible on the smart tag or shortcut menu.
     */
    public BoolValue getInvisible() {
        return m_Invisible;
    }

    /**
     * Indicates whether a separator is inserted into the menu above this action.
     *
     * @return a separator is inserted into the menu above this action.
     */
    public BoolValue getBeginGroup() {
        return m_BeginGroup;
    }

    /**
     * Determines whether the action row is a child flyout menu of the last row above it that is not a flyout child.
     *
     * @return the action row is a child flyout menu of the last row above it that is not a flyout child.
     */
    public BoolValue getFlyoutChild() {
        return m_FlyoutChild;
    }

    /**
     * It contains the name of the smart tag that the action is associated with.
     *
     * @return it contains the name of the smart tag that the action is associated with.
     */
    public Str2Value getTagName() {
        return m_TagName;
    }

    /**
     * It identifies the icon that appears next to an item on a shortcut menu.
     *
     * @return it identifies the icon that appears next to an item on a shortcut menu.
     */
    public Str2Value getButtonFace() {
        return m_ButtonFace;
    }

    /**
     * It specifies a number that determines the order of actions that appear on a shortcut or smart tag menu.
     *
     * @return it specifies a number that determines the order of actions that appear on a shortcut or smart tag menu.
     */
    public Str2Value getSortKey() {
        return m_SortKey;
    }

    /**
     * Creates deep copy of this instance.
     */
    @Override
    public Object clone() {
        Act copy = new Act(getNode());
        copy.setIX(getIX());
        copy.setDel(getDel());
        copy.setName(getName());
        copy.setNameU(getNameU());
        copy.setID(getID());
        copy.m_Menu = (Str2Value) this.m_Menu.clone();
        copy.m_Action = (DoubleValue) this.m_Action.clone();
        copy.m_Checked = (BoolValue) this.m_Checked.clone();
        copy.m_Disabled = (BoolValue) this.m_Disabled.clone();
        copy.m_ReadOnly = (BoolValue) this.m_ReadOnly.clone();
        copy.m_Invisible = (BoolValue) this.m_Invisible.clone();
        copy.m_BeginGroup = (BoolValue) this.m_BeginGroup.clone();
        copy.m_FlyoutChild = (BoolValue) this.m_FlyoutChild.clone();
        copy.m_TagName = (Str2Value) this.m_TagName.clone();
        copy.m_ButtonFace = (Str2Value) this.m_ButtonFace.clone();
        copy.m_SortKey = (Str2Value) this.m_SortKey.clone();
        return copy;
    }

    static class ActNode extends Node {
        private Act m_obj;

        // Constructor matching base class signature
        ActNode(Act obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        ActNode(Act obj) {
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
