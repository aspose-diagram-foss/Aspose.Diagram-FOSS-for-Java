package org.aspose.diagram;

/**
 * Contains elements that control line attributes for a shape, such as pattern, weight, and color.
 * These elements determine whether the line ends are formatted (for example, with an arrowhead),
 * the size of line end formats, radius of the rounding circle applied to the line, and line cap style (round or square).
 */
public class XForm implements Cloneable {

    // Private fields
    private int m_Del = ShareConst.BOOL_DEFAULT;
    private Node m_Node;
    private DoubleValue m_PinX = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_PinY = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_Width = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_Height = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_LocPinX = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_LocPinY = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_Angle = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_FlipX = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_FlipY = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private ResizeMode m_ResizeMode = new ResizeMode(ResizeModeValue.UNDEFINED);

    private boolean m_HasPinX = false;
    private boolean m_HasPinY = false;
    private boolean m_HasWidth = false;
    private boolean m_HasHeight = false;
    private boolean m_HasLocPinX = false;
    private boolean m_HasLocPinY = false;
    private boolean m_HasAngle = false;
    private boolean m_HasFlipX = false;
    private boolean m_HasFlipY = false;
    private boolean m_HasResizeMode = false;
    private boolean m_SetMasterValue = false;

    // Constructors
    XForm(Node parent) {
        m_Node = new XFormNode(this, parent);
    }


    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return DGConst.XFormConst.X_FORM;
    }

    Shape getShape() {
        Shape.ShapeNode shapeNode = (Shape.ShapeNode) this.getNode().getParent();
        return (Shape) shapeNode.getObj();
    }

    /** Is default state of object */
    boolean isNaN() {
        return Double.isNaN(m_PinX.getValue())
                || Double.isNaN(m_PinY.getValue())
                || Double.isNaN(m_LocPinX.getValue())
                || Double.isNaN(m_LocPinY.getValue())
                || Double.isNaN(m_Width.getValue())
                || Double.isNaN(m_Height.getValue());
    }

    /** Is default state of object */
    boolean isDefault() {
        return m_Del == ShareConst.BOOL_DEFAULT &&
                m_PinX.isDefault() &&
                m_PinY.isDefault() &&
                m_Width.isDefault() &&
                m_Height.isDefault() &&
                m_LocPinX.isDefault() &&
                m_LocPinY.isDefault() &&
                m_Angle.isDefault() &&
                m_FlipX.isDefault() &&
                m_FlipY.isDefault() &&
                m_ResizeMode.isDefault();
    }

    /**
     * A flag indicating whether the element has been deleted locally.
     *
     * @return a flag indicating whether the element has been deleted locally.
     */
    public int getDel() {
        return m_Del;
    }

    /**
     * Sets the flag indicating whether the element has been deleted locally.
     *
     * @param value the new flag indicating whether the element has been deleted locally.
     */
    public void setDel(int value) {
        m_Del = value;
    }

    /**
     * Specifies the pin position of the shape
     *
     * @return the pin position of the shape.
     */
    public int getPinPos() {
        int result = PinPosValue.CENTER_CENTER;
        String locPinX = this.getLocPinX().getUfe().getF();
        String locPinY = this.getLocPinY().getUfe().getF();
        double lx = -1;
        double ly = -1;
        Shape shape = this.getShape();
        if (shape != null && shape.getMasterShape() != null) {
            if (locPinX.length() == 0 || locPinX.equals("Inh")) {
                locPinX = shape.getMasterShape().getXForm().getLocPinX().getUfe().getF();
            }
            if (locPinY.length() == 0 || locPinY.equals("Inh")) {
                locPinY = shape.getMasterShape().getXForm().getLocPinY().getUfe().getF();
            }
        }

        if (locPinX.startsWith("Width*")) {
            String lPX = locPinX.substring(6);
            if (MiscUtils.isNumber(lPX)) {
                lx = MiscUtils.parseDouble(lPX);
            }
        }
        if (locPinY.startsWith("Height*")) {
            String lPY = locPinY.substring(7);
            if (MiscUtils.isNumber(lPY)) {
                ly = MiscUtils.parseDouble(lPY);
            }
        }

        if (ConnectorsHelper.doubleEqule(lx, 0.5) && ConnectorsHelper.doubleEqule(ly, 0)) {
            return PinPosValue.BOTTOM_CENTER;
        } else if (ConnectorsHelper.doubleEqule(lx, 0) && ConnectorsHelper.doubleEqule(ly, 0)) {
            return PinPosValue.BOTTOM_LEFT;
        } else if (ConnectorsHelper.doubleEqule(lx, 1) && ConnectorsHelper.doubleEqule(ly, 0)) {
            return PinPosValue.BOTTOM_RIGHT;
        } else if (ConnectorsHelper.doubleEqule(lx, 0.5) && ConnectorsHelper.doubleEqule(ly, 0.5)) {
            return PinPosValue.CENTER_CENTER;
        } else if (ConnectorsHelper.doubleEqule(lx, 0) && ConnectorsHelper.doubleEqule(ly, 0.5)) {
            return PinPosValue.CENTER_LEFT;
        } else if (ConnectorsHelper.doubleEqule(lx, 1) && ConnectorsHelper.doubleEqule(ly, 0.5)) {
            return PinPosValue.CENTER_RIGHT;
        } else if (ConnectorsHelper.doubleEqule(lx, 0.5) && ConnectorsHelper.doubleEqule(ly, 1)) {
            return PinPosValue.TOP_CENTER;
        } else if (ConnectorsHelper.doubleEqule(lx, 0) && ConnectorsHelper.doubleEqule(ly, 1)) {
            return PinPosValue.TOP_LEFT;
        } else if (ConnectorsHelper.doubleEqule(lx, 1) && ConnectorsHelper.doubleEqule(ly, 1)) {
            return PinPosValue.TOP_RIGHT;
        } else {
            return PinPosValue.UNDEFINED;
        }
    }

    /**
     * Sets the pin position of the shape.
     *
     * @param value the new pin position of the shape.
     */
    public void setPinPos(int value) {
        switch (value) {
            case PinPosValue.BOTTOM_CENTER: {
                this.getLocPinX().getUfe().setF("Width*0.5");
                this.getLocPinX().setValue(this.getWidth().getValue() * 0.5);
                this.getLocPinY().getUfe().setF("Height*0");
                this.getLocPinY().setValue(0);
                break;
            }
            case PinPosValue.BOTTOM_LEFT: {
                this.getLocPinX().getUfe().setF("Width*0");
                this.getLocPinX().setValue(0);
                this.getLocPinY().getUfe().setF("Height*0");
                this.getLocPinY().setValue(0);
                break;
            }
            case PinPosValue.BOTTOM_RIGHT: {
                this.getLocPinX().getUfe().setF("Width*1");
                this.getLocPinX().setValue(this.getWidth().getValue());
                this.getLocPinY().getUfe().setF("Height*0");
                this.getLocPinY().setValue(0);
                break;
            }
            case PinPosValue.CENTER_CENTER: {
                this.getLocPinX().getUfe().setF("Width*0.5");
                this.getLocPinX().setValue(this.getWidth().getValue() * 0.5);
                this.getLocPinY().getUfe().setF("Height*0.5");
                this.getLocPinY().setValue(this.getHeight().getValue() * 0.5);
                break;
            }
            case PinPosValue.CENTER_LEFT: {
                this.getLocPinX().getUfe().setF("Width*0");
                this.getLocPinX().setValue(0);
                this.getLocPinY().getUfe().setF("Height*0.5");
                this.getLocPinY().setValue(this.getHeight().getValue() * 0.5);
                break;
            }
            case PinPosValue.CENTER_RIGHT: {
                this.getLocPinX().getUfe().setF("Width*1");
                this.getLocPinX().setValue(this.getWidth().getValue());
                this.getLocPinY().getUfe().setF("Height*0.5");
                this.getLocPinY().setValue(this.getHeight().getValue() * 0.5);
                break;
            }
            case PinPosValue.TOP_CENTER: {
                this.getLocPinX().getUfe().setF("Width*0.5");
                this.getLocPinX().setValue(this.getWidth().getValue() * 0.5);
                this.getLocPinY().getUfe().setF("Height*1");
                this.getLocPinY().setValue(this.getHeight().getValue());
                break;
            }
            case PinPosValue.TOP_LEFT: {
                this.getLocPinX().getUfe().setF("Width*0");
                this.getLocPinX().setValue(0);
                this.getLocPinY().getUfe().setF("Height*1");
                this.getLocPinY().setValue(this.getHeight().getValue());
                break;
            }
            case PinPosValue.TOP_RIGHT: {
                this.getLocPinX().getUfe().setF("Width*1");
                this.getLocPinX().setValue(this.getWidth().getValue());
                this.getLocPinY().getUfe().setF("Height*1");
                this.getLocPinY().setValue(this.getHeight().getValue());
                break;
            }
            default:
                break;
        }
    }

    boolean isHasPinX() {
        return m_HasPinX;
    }

    void setHasPinX(boolean value) {
        m_HasPinX = value;
    }

    boolean isHasPinY() {
        return m_HasPinY;
    }

    void setHasPinY(boolean value) {
        m_HasPinY = value;
    }

    boolean isHasWidth() {
        return m_HasWidth;
    }

    void setHasWidth(boolean value) {
        m_HasWidth = value;
    }

    boolean isHasHeight() {
        return m_HasHeight;
    }

    void setHasHeight(boolean value) {
        m_HasHeight = value;
    }

    boolean isHasLocPinX() {
        return m_HasLocPinX;
    }

    void setHasLocPinX(boolean value) {
        m_HasLocPinX = value;
    }

    boolean isHasLocPinY() {
        return m_HasLocPinY;
    }

    void setHasLocPinY(boolean value) {
        m_HasLocPinY = value;
    }

    boolean isHasAngle() {
        return m_HasAngle;
    }

    void setHasAngle(boolean value) {
        m_HasAngle = value;
    }

    boolean isHasResizeMode() {
        return m_HasResizeMode;
    }

    void setHasResizeMode(boolean value) {
        m_HasResizeMode = value;
    }

    boolean isSetMasterValue() {
        return m_SetMasterValue;
    }

    void setSetMasterValue(boolean value) {
        m_SetMasterValue = value;
    }

    boolean isHasFlipX() {
        return m_HasFlipX;
    }

    void setHasFlipX(boolean value) {
        m_HasFlipX = value;
    }

    boolean isHasFlipY() {
        return m_HasFlipY;
    }

    void setHasFlipY(boolean value) {
        m_HasFlipY = value;
    }


    /**
     * Specifies the x-coordinate of the shape's pin (center of rotation) in relation to the origin of its parent.
     *
     * @return the x-coordinate of the shape's pin (center of rotation) in relation to the origin of its parent.
     */
    public DoubleValue getPinX() {
        return m_PinX;
    }

    /**
     * Sets the x-coordinate of the shape's pin (center of rotation) in relation to the origin of its parent.
     *
     * @param value the new x-coordinate of the shape's pin (center of rotation) in relation to the origin of its parent.
     */
    public void setPinX(DoubleValue value) {
        m_PinX = value;
    }

    /**
     * Specifies the y-coordinate of the shape's pin (center of rotation) in relation to the origin of its parent.
     *
     * @return the y-coordinate of the shape's pin (center of rotation) in relation to the origin of its parent.
     */
    public DoubleValue getPinY() {
        return m_PinY;
    }

    /**
     * Sets the y-coordinate of the shape's pin (center of rotation) in relation to the origin of its parent.
     *
     * @param value the new y-coordinate of the shape's pin (center of rotation) in relation to the origin of its parent.
     */
    public void setPinY(DoubleValue value) {
        m_PinY = value;
    }

    /**
     * Contains the width of the associated shape in drawing units.
     *
     * @return the width of the associated shape in drawing units.
     */
    public DoubleValue getWidth() {
        return m_Width;
    }

    /**
     * Sets the width of the associated shape in drawing units.
     *
     * @param value the new width of the associated shape in drawing units.
     */
    public void setWidth(DoubleValue value) {
        m_Width = value;
    }

    /**
     * Specifies the height of the shape in drawing units.
     *
     * @return the height of the shape in drawing units.
     */
    public DoubleValue getHeight() {
        return m_Height;
    }

    /**
     * Sets the height of the shape in drawing units.
     *
     * @param value the new height of the shape in drawing units.
     */
    public void setHeight(DoubleValue value) {
        m_Height = value;
    }

    /**
     * Specifies the x-coordinate of the shape's pin (center of rotation) in relation to the origin of the shape. The default formula for determining LocPinX is: F='Width* 0.5'.
     *
     * @return the x-coordinate of the shape's pin (center of rotation) in relation to the origin of the shape. The default formula for determining LocPinX is: F='Width* 0.5'.
     */
    public DoubleValue getLocPinX() {
        return m_LocPinX;
    }

    /**
     * Sets the x-coordinate of the shape's pin (center of rotation) in relation to the origin of the shape. The default formula for determining LocPinX is: F='Width* 0.5'.
     *
     * @param value the new x-coordinate of the shape's pin (center of rotation) in relation to the origin of the shape. The default formula for determining LocPinX is: F='Width* 0.5'.
     */
    public void setLocPinX(DoubleValue value) {
        m_LocPinX = value;
    }

    /**
     * Specifies the y-coordinate of the shape's pin (center of rotation) in relation to the origin of the shape. The default formula for determining LocPinY is: F='Height * 0.5'.
     *
     * @return the y-coordinate of the shape's pin (center of rotation) in relation to the origin of the shape. The default formula for determining LocPinY is: F='Height * 0.5'.
     */
    public DoubleValue getLocPinY() {
        return m_LocPinY;
    }

    /**
     * Sets the y-coordinate of the shape's pin (center of rotation) in relation to the origin of the shape. The default formula for determining LocPinY is: F='Height * 0.5'.
     *
     * @param value the new y-coordinate of the shape's pin (center of rotation) in relation to the origin of the shape. The default formula for determining LocPinY is: F='Height * 0.5'.
     */
    public void setLocPinY(DoubleValue value) {
        m_LocPinY = value;
    }

    /**
     * Represents the shape's current angle of rotation in relation to its parent.
     *
     * @return the shape's current angle of rotation in relation to its parent.
     */
    public DoubleValue getAngle() {
        return m_Angle;
    }

    /**
     * Sets the shape's current angle of rotation in relation to its parent.
     *
     * @param value the new shape's current angle of rotation in relation to its parent.
     */
    public void setAngle(DoubleValue value) {
        m_Angle = value;
    }

    /**
     * Indicates whether the shape has been flipped horizontally.
     *
     * @return the shape has been flipped horizontally.
     */
    public BoolValue getFlipX() {
        return m_FlipX;
    }

    /**
     * Sets whether the shape has been flipped horizontally.
     *
     * @param value the new shape has been flipped horizontally.
     */
    public void setFlipX(BoolValue value) {
        m_FlipX = value;
    }

    /**
     * Indicates whether the shape has been flipped vertically.
     *
     * @return the shape has been flipped vertically.
     */
    public BoolValue getFlipY() {
        return m_FlipY;
    }

    /**
     * Sets whether the shape has been flipped vertically.
     *
     * @param value the new shape has been flipped vertically.
     */
    public void setFlipY(BoolValue value) {
        m_FlipY = value;
    }

    /**
     * Specifies the current resize behavior setting for the shape when contained in a group.
     *
     * @return the current resize behavior setting for the shape when contained in a group.
     */
    public ResizeMode getResizeMode() {
        return m_ResizeMode;
    }

    /**
     * Sets the current resize behavior setting for the shape when contained in a group.
     *
     * @param value the new current resize behavior setting for the shape when contained in a group.
     */
    public void setResizeMode(ResizeMode value) {
        m_ResizeMode = value;
    }

    @Override
    public Object clone() {
        try {
            XForm copy = (XForm) super.clone();
            CloneHelper.createDeepCopy(copy);
            return copy;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    static class XFormNode extends Node {
        private XForm m_obj;

        XFormNode(XForm obj, Node parent) {
            super(obj.getNodeName(), parent);
            m_obj = obj;
        }

        XFormNode(XForm obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }
    }
}
