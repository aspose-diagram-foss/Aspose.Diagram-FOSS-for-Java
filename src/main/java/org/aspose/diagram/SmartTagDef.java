package org.aspose.diagram;

/**
 * Contains elements that contain information for each smart tag defined for a shape or page.
 */
public class SmartTagDef {
    // Private fields
    private int m_Del = ShareConst.BOOL_DEFAULT;
    private String m_Name = ShareConst.EMPTY;
    private String m_NameU = ShareConst.EMPTY;
    private int m_ID = ShareConst.INT_DEFAULT;
    private Node m_Node;
    private DoubleValue m_X = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_Y = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private Str2Value m_TagName = new Str2Value(ShareConst.EMPTY);
    private XJustify m_XJustify = new XJustify(XJustifyValue.UNDEFINED);
    private YJustify m_YJustify = new YJustify(YJustifyValue.UNDEFINED);
    private DisplayModeSmartTagDef m_DisplayMode = new DisplayModeSmartTagDef(DisplayModeSmartTagDefValue.UNDEFINED);
    private Str2Value m_ButtonFace = new Str2Value(ShareConst.EMPTY);
    private BoolValue m_Disabled = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private Str2Value m_Description = new Str2Value(ShareConst.EMPTY);

    // Constructors
    /**
     * Constructor.
     */
    public SmartTagDef() {
        this(null);
    }

    SmartTagDef(Node parent) {
        m_Node = new SmartTagDefNode(this, parent);
    }

    /**
     * Gets the underlying node.
     */
    Node getNode() {
        return m_Node;
    }

    /**
     * Gets the node name constant.
     */
    String getNodeName() {
        return DGConst.SmartTagDefConst.SMART_TAG_DEF;
    }

    /**
     * Is default state of object.
     */
    boolean isDefault() {
        return m_Del == ShareConst.BOOL_DEFAULT &&
               m_Name.equals(ShareConst.EMPTY) &&
               m_NameU.equals(ShareConst.EMPTY) &&
               m_ID == ShareConst.INT_DEFAULT &&
               m_X.isDefault() &&
               m_Y.isDefault() &&
               m_TagName.isDefault() &&
               m_XJustify.isDefault() &&
               m_YJustify.isDefault() &&
               m_DisplayMode.isDefault() &&
               m_ButtonFace.isDefault() &&
               m_Disabled.isDefault() &&
               m_Description.isDefault();
    }

    // Public properties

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
     * The x-coordinate position in the shape's local coordinates around which the smart tag button is placed.
     *
     * @return the x-coordinate position in the shape's local coordinates around which the smart tag button is placed.
     */
    public DoubleValue getX() {
        return m_X;
    }

    /**
     * The y-coordinate position in the shape's local coordinates around which the smart tag button is placed.
     *
     * @return the y-coordinate position in the shape's local coordinates around which the smart tag button is placed.
     */
    public DoubleValue getY() {
        return m_Y;
    }

    /**
     * It contains the name of the smart tag that is used as a key to associate the smart tag with its actions.
     *
     * @return it contains the name of the smart tag that is used as a key to associate the smart tag with its actions.
     */
    public Str2Value getTagName() {
        return m_TagName;
    }

    /**
     * The x-offset of the smart tag button relative to the point defined by the X and Y elements.
     *
     * @return the x-offset of the smart tag button relative to the point defined by the X and Y elements.
     */
    public XJustify getXJustify() {
        return m_XJustify;
    }

    /**
     * Specifies the y-offset of the smart tag button relative to the point defined by the X and Y elements.
     *
     * @return the y-offset of the smart tag button relative to the point defined by the X and Y elements.
     */
    public YJustify getYJustify() {
        return m_YJustify;
    }

    /**
     * DisplayMode element determines whether the smart tag appears when the user pauses the mouse over the tag,
     * when the shape is selected, or all the time.
     *
     * @return displayMode element determines whether the smart tag appears when the user pauses the mouse over the tag, when the shape is selected, or all the time.
     */
    public DisplayModeSmartTagDef getDisplayMode() {
        return m_DisplayMode;
    }

    /**
     * It contains the ID of the button face image that appears on the smart tag button.
     *
     * @return it contains the ID of the button face image that appears on the smart tag button.
     */
    public Str2Value getButtonFace() {
        return m_ButtonFace;
    }

    /**
     * Disabled element determines whether the smart tag appears in the drawing window.
     *
     * @return disabled element determines whether the smart tag appears in the drawing window.
     */
    public BoolValue getDisabled() {
        return m_Disabled;
    }

    /**
     * Description element contains a string that describes the smart tag, which appears as a tool tip when the user pauses the mouse over the tag.
     *
     * @return description element contains a string that describes the smart tag, which appears as a tool tip when the user pauses the mouse over the tag.
     */
    public Str2Value getDescription() {
        return m_Description;
    }

    // Nested class
    static class SmartTagDefNode extends Node {
        // Private fields
        private SmartTagDef m_obj;

        // Constructors
        SmartTagDefNode(SmartTagDef obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        SmartTagDefNode(SmartTagDef obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }

        @Override
        protected String getInternalPath() {
            return super.getInternalPath() + String.format(ShareConst.INDEX, m_obj.getID());
        }
    }
}
