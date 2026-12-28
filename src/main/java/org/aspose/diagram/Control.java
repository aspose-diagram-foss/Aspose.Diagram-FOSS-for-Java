package org.aspose.diagram;

/**
 * Contains elements for the x- and y-coordinates of each control handle defined for a shape, and elements that specify the way the control handle should behave.
 */
public class Control implements Cloneable {

    // Private fields
    private String m_Name = ShareConst.EMPTY;
    private String m_NameU = ShareConst.EMPTY;
    private int m_ID = ShareConst.INT_DEFAULT;
    private int m_Del = ShareConst.BOOL_DEFAULT;
    private int m_IX = ShareConst.INT_DEFAULT;
    private Node m_Node;
    private DoubleValue m_X = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_Y = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_XDyn = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_YDyn = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private ConType m_XCon = new ConType(ConValue.UNDEFINED);
    private ConType m_YCon = new ConType(ConValue.UNDEFINED);
    private BoolValue m_CanGlue = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private Str2Value m_Prompt = new Str2Value(ShareConst.EMPTY);


    // Constructors
    /**
     * Constructor.
     */
    public Control() {
        this(null);
    }

    /**
     * Contains elements for the x- and y-coordinates of each control handle defined for a shape, and elements that specify the way the control handle should behave.
     */
    Control(Node parent) {
        m_Node = new ControlNode(this, parent);
    }


    /**
     * Gets the associated Node.
     */
    Node getNode() {
        return m_Node;
    }

    /**
     * Gets the node name constant for a Control.
     */
    String getNodeName() {
        return DGConst.ControlConst.CONTROL;
    }

    /**
     * Determines whether this Control is in its default state.
     */
    boolean isDefault() {
        return m_Name.equals(ShareConst.EMPTY) &&
               m_NameU.equals(ShareConst.EMPTY) &&
               m_ID == ShareConst.INT_DEFAULT &&
               m_Del == ShareConst.BOOL_DEFAULT &&
               m_IX == ShareConst.INT_DEFAULT &&
               m_X.isDefault() &&
               m_Y.isDefault() &&
               m_XDyn.isDefault() &&
               m_YDyn.isDefault() &&
               m_XCon.isDefault() &&
               m_YCon.isDefault() &&
               m_CanGlue.isDefault() &&
               m_Prompt.isDefault();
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
        this.m_Name = value;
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
        this.m_NameU = value;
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
        this.m_ID = value;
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
        this.m_IX = value;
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

    /**
     * The x-coordinate that indicates the location of a shape's control handle.
     *
     * @return the x-coordinate that indicates the location of a shape's control handle.
     */
    public DoubleValue getX() {
        return m_X;
    }

    /**
     * Sets the x-coordinate that indicates the location of a shape's control handle.
     *
     * @param value the new x-coordinate that indicates the location of a shape's control handle.
     */
    public void setX(DoubleValue value) {
        this.m_X = value;
    }

    /**
     * The y-coordinate that indicates the location of a shape's control handle.
     *
     * @return the y-coordinate that indicates the location of a shape's control handle.
     */
    public DoubleValue getY() {
        return m_Y;
    }

    /**
     * Sets the y-coordinate that indicates the location of a shape's control handle.
     *
     * @param value the new y-coordinate that indicates the location of a shape's control handle.
     */
    public void setY(DoubleValue value) {
        this.m_Y = value;
    }

    /**
     * Specifies the x-coordinate for a control handle's anchor point in local coordinates. The anchor point is used for rubber-banding during dynamics.
     *
     * @return the x-coordinate for a control handle's anchor point in local coordinates. The anchor point is used for rubber-banding during dynamics.
     */
    public DoubleValue getXDyn() {
        return m_XDyn;
    }

    /**
     * Sets the x-coordinate for a control handle's anchor point in local coordinates. The anchor point is used for rubber-banding during dynamics.
     *
     * @param value the new x-coordinate for a control handle's anchor point in local coordinates. The anchor point is used for rubber-banding during dynamics.
     */
    public void setXDyn(DoubleValue value) {
        this.m_XDyn = value;
    }

    /**
     * Specifies the y-coordinate for a control handle's anchor point in local coordinates. The anchor point is used for rubber-banding during dynamics.
     *
     * @return the y-coordinate for a control handle's anchor point in local coordinates. The anchor point is used for rubber-banding during dynamics.
     */
    public DoubleValue getYDyn() {
        return m_YDyn;
    }

    /**
     * Sets the y-coordinate for a control handle's anchor point in local coordinates. The anchor point is used for rubber-banding during dynamics.
     *
     * @param value the new y-coordinate for a control handle's anchor point in local coordinates. The anchor point is used for rubber-banding during dynamics.
     */
    public void setYDyn(DoubleValue value) {
        this.m_YDyn = value;
    }

    /**
     * Specifies the type of behavior the x-coordinate of the control handle exhibits after the handle is moved.
     *
     * @return the type of behavior the x-coordinate of the control handle exhibits after the handle is moved.
     */
    public ConType getXCon() {
        return m_XCon;
    }

    /**
     * Sets the type of behavior the x-coordinate of the control handle exhibits after the handle is moved.
     *
     * @param value the new type of behavior the x-coordinate of the control handle exhibits after the handle is moved.
     */
    public void setXCon(ConType value) {
        this.m_XCon = value;
    }

    /**
     * Specifies the type of behavior the x-coordinate of the control handle exhibits after the handle is moved.
     *
     * @return the type of behavior the x-coordinate of the control handle exhibits after the handle is moved.
     */
    public ConType getYCon() {
        return m_YCon;
    }

    /**
     * Sets the type of behavior the x-coordinate of the control handle exhibits after the handle is moved.
     *
     * @param value the new type of behavior the x-coordinate of the control handle exhibits after the handle is moved.
     */
    public void setYCon(ConType value) {
        this.m_YCon = value;
    }

    /**
     * Determines whether a control handle can be glued to other shapes.
     *
     * @return a control handle can be glued to other shapes.
     */
    public BoolValue getCanGlue() {
        return m_CanGlue;
    }

    /**
     * Sets whether a control handle can be glued to other shapes.
     *
     * @param value the new control handle can be glued to other shapes.
     */
    public void setCanGlue(BoolValue value) {
        this.m_CanGlue = value;
    }

    /**
     * Prompt element specifies descriptive text that appears as a tool tip when the mouse pointer is paused over a shape's control handle.
     *
     * @return prompt element specifies descriptive text that appears as a tool tip when the mouse pointer is paused over a shape's control handle.
     */
    public Str2Value getPrompt() {
        return m_Prompt;
    }

    /**
     * Sets the prompt.
     *
     * @param value the new prompt.
     */
    public void setPrompt(Str2Value value) {
        this.m_Prompt = value;
    }

    /**
     * Creates deep copy of this instance.
     */
    @Override
    public Object clone() {
        try {
            Control copy = (Control) super.clone(); // shallow copy
            CloneHelper.createDeepCopy(copy);
            return copy;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    // Nested class ControlNode
    static class ControlNode extends Node {
        private Control m_obj;

        ControlNode(Control obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        ControlNode(Control obj) {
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
