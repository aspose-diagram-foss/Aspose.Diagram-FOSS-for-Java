package org.aspose.diagram;

import java.util.ArrayList;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Contains elements that define a shape in a Master, Page, or group shape element.
 */
public class Shape {

    private long m_Id = ShareConst.LONG_DEFAULT;
    private int m_Del = ShareConst.BOOL_DEFAULT;
    private Diagram m_Diagram;
    private Page m_Page;
    private Page m_CurrentPage;
    private Shape m_ParentShape;
    private Shape m_MasterShape;
    private Master m_Master;
    private Guid m_UniqueID = Guid.EMPTY;
    private String m_Name = ShareConst.EMPTY;
    private String m_NameU = ShareConst.EMPTY;
    private int m_Type = TypeValue.UNDEFINED;
    private StyleSheet m_LineStyle;
    private StyleSheet m_FillStyle;
    private StyleSheet m_TextStyle;
    private Node m_Node;

    private ShapeCollection m_Shapes;
    private ShapeCollection m_KeepGroupShapes;
    private Text m_Text;
    private XForm m_XForm;
    private Line m_Line;
    private Fill m_Fill;

    private XForm1D m_XForm1D;
    private Event m_Event;
    private LayerMem m_LayerMem;
    private Foreign m_Foreign;
    private TextBlock m_TextBlock;
    private TextXForm m_TextXForm;
    private Align m_Align;
    private Protection m_Protection;
    private Help m_Help;
    private Misc m_Misc;
    private Image m_Image;
    private Group m_Group;
    private Layout m_Layout;
    private CharCollection m_Chars;
    private ParaCollection m_Paras;
    private TabsCollection m_TabsCollection;
    private ScratchCollection m_Scratchs;
    private ConnectionCollection m_Connections;
    private ConnectionABCDCollection m_ConnectionABCDs;
    private FieldCollection m_Fields;
    private ControlCollection m_Controls;
    private GeomCollection m_Geoms;
    private ActCollection m_Acts;
    private UserCollection m_Users;
    private PropCollection m_Props;
    private HyperlinkCollection m_Hyperlinks;
    private SmartTagDefCollection m_SmartTagDefs;
    private String m_Data1 = ShareConst.EMPTY;
    private String m_Data2 = ShareConst.EMPTY;
    private String m_Data3 = ShareConst.EMPTY;
    private String m_ClippingPath = ShareConst.EMPTY;
    private ForeignData m_ForeignData;

    private ThemeProps m_ThemeProps;

    private boolean m_hasText = false;


    /**
     * Constructor.
     */
    public Shape() {
        this(null);
    }

    Shape(boolean init) {
        this(null, init);
    }

    Shape(Node parent, boolean init) {
        m_Node = new ShapeNode(this, parent);
    }

    Shape(Node parent) {
        m_Node = new ShapeNode(this, parent);
        init();
    }


    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return ShapeConst.SHAPE;
    }

    boolean isDefault() {
        return m_Id == ShareConst.LONG_DEFAULT &&
                m_Del == ShareConst.BOOL_DEFAULT &&
                m_MasterShape == null &&
                m_UniqueID == Guid.EMPTY &&
                m_Name.equals(ShareConst.EMPTY) &&
                m_NameU.equals(ShareConst.EMPTY) &&
                m_Master == null &&
                m_Type == TypeValue.UNDEFINED &&
                m_LineStyle == null &&
                m_FillStyle == null &&
                m_TextStyle == null &&
                (m_Shapes == null || m_Shapes.isDefault()) &&
                (m_Text == null || m_Text.isDefault()) &&
                (m_XForm == null || m_XForm.isDefault()) &&
                (m_Line == null || m_Line.isDefault()) &&
                (m_Fill == null || m_Fill.isDefault()) &&
                (m_XForm1D == null || m_XForm1D.isDefault()) &&
                (m_Event == null || m_Event.isDefault()) &&
                (m_LayerMem == null || m_LayerMem.isDefault()) &&
                (m_Foreign == null || m_Foreign.isDefault()) &&
                (m_TextBlock == null || m_TextBlock.isDefault()) &&
                (m_TextXForm == null || m_TextXForm.isDefault()) &&
                (m_Align == null || m_Align.isDefault()) &&
                (m_Protection == null || m_Protection.isDefault()) &&
                (m_Help == null || m_Help.isDefault()) &&
                (m_Misc == null || m_Misc.isDefault()) &&
                (m_Image == null || m_Image.isDefault()) &&
                (m_Group == null || m_Group.isDefault()) &&
                (m_Layout == null || m_Layout.isDefault()) &&
                (m_Chars == null || m_Chars.isDefault()) &&
                (m_Paras == null || m_Paras.isDefault()) &&
                (m_TabsCollection == null || m_TabsCollection.isDefault()) &&
                (m_Scratchs == null || m_Scratchs.isDefault()) &&
                (m_Connections == null || m_Connections.isDefault()) &&
                (m_ConnectionABCDs == null || m_ConnectionABCDs.isDefault()) &&
                (m_Fields == null || m_Fields.isDefault()) &&
                (m_Controls == null || m_Controls.isDefault()) &&
                (m_Geoms == null || m_Geoms.isDefault()) &&
                (m_Acts == null || m_Acts.isDefault()) &&
                (m_Users == null || m_Users.isDefault()) &&
                (m_Props == null || m_Props.isDefault()) &&
                (m_Hyperlinks == null || m_Hyperlinks.isDefault()) &&
                (m_SmartTagDefs == null || m_SmartTagDefs.isDefault()) &&
                m_Data1.equals(ShareConst.EMPTY) &&
                m_Data2.equals(ShareConst.EMPTY) &&
                m_Data3.equals(ShareConst.EMPTY) &&
                (m_ForeignData == null || m_ForeignData.isDefault());
    }

    /**
     * The unique ID of the element within its parent element.
     *
     * @return the unique ID of the element within its parent element.
     */
    public long getID() {
        return m_Id;
    }

    /**
     * Sets the unique ID of the element within its parent element.
     *
     * @param value the new unique ID of the element within its parent element.
     */
    public void setID(long value) {
        m_Id = value;
    }

    /**
     * A flag indicating whether the element is deleted locally. A value of 1 indicates that the element is deleted locally.
     *
     * @return a flag indicating whether the element is deleted locally. A value of 1 indicates that the element is deleted locally.
     */
    public int getDel() {
        return m_Del;
    }

    /**
     * Sets the flag indicating whether the element is deleted locally. A value of 1 indicates that the element is deleted locally.
     *
     * @param value the new flag indicating whether the element is deleted locally. A value of 1 indicates that the element is deleted locally.
     */
    public void setDel(int value) {
        m_Del = value;
    }

    /**
     * A GUID (globally unique identifier) assigned to the shape.
     *
     * @return a GUID (globally unique identifier) assigned to the shape.
     */
    public Guid getUniqueID() {
        return m_UniqueID;
    }

    /**
     * Sets the GUID (globally unique identifier) assigned to the shape.
     *
     * @param value the new GUID (globally unique identifier) assigned to the shape.
     */
    public void setUniqueID(Guid value) {
        m_UniqueID = value;
    }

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
     * The type of a shape. It may be one of the following values: Group, Shape, Guide, or Foreign.
     *
     * @return the type of a shape. It may be one of the following values: Group, Shape, Guide, or Foreign.
     */
    public int getType() {
        return m_Type;
    }

    /**
     * Sets the type of a shape. It may be one of the following values: Group, Shape, Guide, or Foreign.
     *
     * @param value the new type of a shape. It may be one of the following values: Group, Shape, Guide, or Foreign.
     */
    public void setType(int value) {
        m_Type = value;
    }

    /**
     * StyleSheet from which this shape inherits line formatting
     *
     * @return styleSheet from which this shape inherits line formatting.
     */
    public StyleSheet getLineStyle() {
        return m_LineStyle;
    }

    /**
     * Sets the line style.
     *
     * @param value the new line style.
     */
    public void setLineStyle(StyleSheet value) {
        m_LineStyle = value;
    }

    /**
     * StyleSheet from which this shape inherits fill formatting.
     *
     * @return styleSheet from which this shape inherits fill formatting.
     */
    public StyleSheet getFillStyle() {
        return m_FillStyle;
    }

    /**
     * Sets the fill style.
     *
     * @param value the new fill style.
     */
    public void setFillStyle(StyleSheet value) {
        m_FillStyle = value;
    }

    /**
     * StyleSheet from which this shape inherits text formatting.
     *
     * @return styleSheet from which this shape inherits text formatting.
     */
    public StyleSheet getTextStyle() {
        return m_TextStyle;
    }

    /**
     * Sets the text style.
     *
     * @param value the new text style.
     */
    public void setTextStyle(StyleSheet value) {
        m_TextStyle = value;
    }

    /**
     * Contains a collection of Shape elements.
     *
     * @return a collection of Shape elements.
     */
    public ShapeCollection getShapes() {
        if (this.m_Shapes == null) {
            m_Shapes = new ShapeCollection(getNode());
        }
        return m_Shapes;
    }

    void setInternalShapes(ShapeCollection shapes) {
        m_Shapes = shapes;
    }

    /**
     * Contains the text of a shape.
     *
     * @return the text of a shape.
     */
    public Text getText() {
        return m_Text;
    }

    /**
     * Sets the text of a shape.
     *
     * @param value the new text of a shape.
     */
    public void setText(Text value) {
        m_Text = value;
    }

    /**
     * Contains elements specifying general positioning information about a shape.
     *
     * @return elements specifying general positioning information about a shape.
     */
    public XForm getXForm() {
        return m_XForm;
    }

    /**
     * Sets the elements specifying general positioning information about a shape.
     *
     * @param value the new x form.
     */
    public void setXForm(XForm value) {
        m_XForm = value;
    }

    /**
     * Contains elements that control line attributes for a shape, such as pattern, weight, and color. These elements determine whether the line ends are formatted (for example, with an arrowhead), the size of line end formats, radius of the rounding circle applied to the line, and line cap style (round or square).
     *
     * @return elements that control line attributes for a shape, such as pattern, weight, and color. These elements determine whether the line ends are formatted (for example, with an arrowhead), the size of line end formats, radius of the rounding circle applied to the line, and line cap style (round or square).
     */
    public Line getLine() {
        return m_Line;
    }

    void setInternalLine(Line line) {
        m_Line = line;
    }

    /**
     * Contains the current fill formatting values for the shape and the shape's drop shadow, including pattern, foreground color, and background color.
     *
     * @return the current fill formatting values for the shape and the shape's drop shadow, including pattern, foreground color, and background color.
     */
    public Fill getFill() {
        return m_Fill;
    }

    /**
     * Contains x- and y-coordinates of the begin point and end point of a 1-D shape. This element appears for 1-D shapes only.
     *
     * @return x- and y-coordinates of the begin point and end point of a 1-D shape. This element appears for 1-D shapes only.
     */
    public XForm1D getXForm1D() {
        return m_XForm1D;
    }

    /**
     * Sets the x- and y-coordinates of the begin point and end point of a 1-D shape. This element appears for 1-D shapes only.
     *
     * @param value the new x form1 d.
     */
    public void setXForm1D(XForm1D value) {
        m_XForm1D = value;
    }

    /**
     * Contains elements that specify formulas that control shape events.
     *
     * @return elements that specify formulas that control shape events.
     */
    public Event getEvent() {
        return m_Event;
    }

    /**
     * Sets the elements that specify formulas that control shape events.
     *
     * @param value the new event.
     */
    public void setEvent(Event value) {
        m_Event = value;
    }

    /**
     * Contains the LayerMember element, which specifies each layer to which the shape is assigned.
     *
     * @return the LayerMember element, which specifies each layer to which the shape is assigned.
     */
    public LayerMem getLayerMem() {
        return m_LayerMem;
    }

    void setInternalLayerMem(LayerMem value) {
        m_LayerMem = value;
    }

    /**
     * Contains elements specifying the width and height of an object from another program used in a Microsoft Visio document. Also includes elements specifying the distance the object's image is offset within its borders.
     *
     * @return elements specifying the width and height of an object from another program used in a Microsoft Visio document. Also includes elements specifying the distance the object's image is offset within its borders.
     */
    public Foreign getForeign() {
        return m_Foreign;
    }

    /**
     * Contains elements that specify the alignment, margins, and default tab stop positions of text in a shape's text block.
     *
     * @return elements that specify the alignment, margins, and default tab stop positions of text in a shape's text block.
     */
    public TextBlock getTextBlock() {
        return m_TextBlock;
    }

    void setInternalTextBlock(TextBlock tb) {
        m_TextBlock = tb;
    }

    /**
     * Contains elements that specify positioning information about a shape's text block.
     *
     * @return elements that specify positioning information about a shape's text block.
     */
    public TextXForm getTextXForm() {
        return m_TextXForm;
    }

    /**
     * Indicates the alignment of a shape with respect to the guide or guide point to which the shape is glued. The Align element appears only for shapes that are glued to guides or guide points.
     *
     * @return the alignment of a shape with respect to the guide or guide point to which the shape is glued. The Align element appears only for shapes that are glued to guides or guide points.
     */
    public Align getAlign() {
        return m_Align;
    }

    /**
     * Locking helps prevent inadvertent changes to the shape but does not prevent Microsoft Visio from resetting values in other circumstances. It also does not protect against changes made in the ShapeSheet window.
     *
     * @return locking helps prevent inadvertent changes to the shape but does not prevent Microsoft Visio from resetting values in other circumstances. It also does not protect against changes made in the ShapeSheet window.
     */
    public Protection getProtection() {
        return m_Protection;
    }

    /**
     * Contains elements specifying the Shape element's Help file topic and copyright information.
     *
     * @return elements specifying the Shape element's Help file topic and copyright information.
     */
    public Help getHelp() {
        return m_Help;
    }

    /**
     * Contains elements specifying the Shape element's Help file topic and copyright information.
     *
     * @return elements specifying the Shape element's Help file topic and copyright information.
     */
    public Misc getMisc() {
        return m_Misc;
    }

    /**
     * Contains the gamma, brightness, contrast, blur, sharpen, denoise, and transparency values for a bitmap.
     *
     * @return the gamma, brightness, contrast, blur, sharpen, denoise, and transparency values for a bitmap.
     */
    public Image getImage() {
        return m_Image;
    }

    /**
     * Contains elements that control how you add shapes to a group, move members of a group, and select groups.
     *
     * @return elements that control how you add shapes to a group, move members of a group, and select groups.
     */
    public Group getGroup() {
        return m_Group;
    }

    /**
     * Contains elements that control shape placement and connector routing settings.
     *
     * @return elements that control shape placement and connector routing settings.
     */
    public Layout getLayout() {
        return m_Layout;
    }

    /**
     * Contains a collection of Char elements.
     *
     * @return a collection of Char elements.
     */
    public CharCollection getChars() {
        if (this.m_Chars == null) {
            m_Chars = new CharCollection(getNode());
        }
        return m_Chars;
    }

    /**
     * Contains a collection of Para elements.
     *
     * @return a collection of Para elements.
     */
    public ParaCollection getParas() {
        if (this.m_Paras == null) {
            m_Paras = new ParaCollection(getNode());
        }
        return m_Paras;
    }

    /**
     * Contains a collection of Scratch elements.
     *
     * @return a collection of Scratch elements.
     */
    public ScratchCollection getScratchs() {
        return m_Scratchs;
    }

    /**
     * Contains a collection of Connection elements.
     *
     * @return a collection of Connection elements.
     */
    public ConnectionCollection getConnections() {
        return m_Connections;
    }

    /**
     * Contains a collection of ConnectionABCD elements.
     *
     * @return a collection of ConnectionABCD elements.
     */
    public ConnectionABCDCollection getConnectionABCDs() {
        return m_ConnectionABCDs;
    }

    /**
     * Contains a collection of Field elements.
     *
     * @return a collection of Field elements.
     */
    public FieldCollection getFields() {
        return m_Fields;
    }

    /**
     * Contains a collection of Control elements.
     *
     * @return a collection of Control elements.
     */
    public ControlCollection getControls() {
        return m_Controls;
    }

    /**
     * Contains a collection of Geom elements.
     *
     * @return a collection of Geom elements.
     */
    public GeomCollection getGeoms() {
        if (this.m_Geoms == null) {
            m_Geoms = new GeomCollection(getNode());
        }
        return m_Geoms;
    }

    /**
     * Contains a collection of Act elements.
     *
     * @return a collection of Act elements.
     */
    public ActCollection getActs() {
        return m_Acts;
    }

    /**
     * Contains a collection of User elements.
     *
     * @return a collection of User elements.
     */
    public UserCollection getUsers() {
        return m_Users;
    }

    /**
     * Contains a collection of Prop elements.
     *
     * @return a collection of Prop elements.
     */
    public PropCollection getProps() {
        if (this.m_Props == null) {
            m_Props = new PropCollection(getNode());
        }
        return m_Props;
    }

    /**
     * Sets a collection of Prop elements.
     *
     * @param value the new collection of Prop elements.
     */
    public void setProps(PropCollection value) {
        m_Props = value;
    }

    /**
     * Contains a collection of Hyperlink elements.
     *
     * @return a collection of Hyperlink elements.
     */
    public HyperlinkCollection getHyperlinks() {
        if (this.m_Hyperlinks == null) {
            m_Hyperlinks = new HyperlinkCollection(getNode());
        }
        return m_Hyperlinks;
    }

    /**
     * Contains a collection of SmartTagDef elements.
     *
     * @return a collection of SmartTagDef elements.
     */
    public SmartTagDefCollection getSmartTagDefs() {
        return m_SmartTagDefs;
    }

    /**
     * Contains a collection of Tab elements.
     *
     * @return a collection of Tab elements.
     */
    public TabsCollection getTabsCollection() {
        if (this.m_TabsCollection == null) {
            m_TabsCollection = new TabsCollection(getNode());
        }
        return m_TabsCollection;
    }

    /**
     * Contains an arbitrary string value that is used to supply additional information about a shape.
     *
     * @return an arbitrary string value that is used to supply additional information about a shape.
     */
    public String getData1() {
        return m_Data1;
    }

    /**
     * Sets an arbitrary string value that is used to supply additional information about a shape.
     *
     * @param value the new arbitrary string value that is used to supply additional information about a shape.
     */
    public void setData1(String value) {
        m_Data1 = value;
    }

    /**
     * Contains an arbitrary string value that is used to supply additional information about a shape.
     *
     * @return an arbitrary string value that is used to supply additional information about a shape.
     */
    public String getData2() {
        return m_Data2;
    }

    /**
     * Sets an arbitrary string value that is used to supply additional information about a shape.
     *
     * @param value the new arbitrary string value that is used to supply additional information about a shape.
     */
    public void setData2(String value) {
        m_Data2 = value;
    }

    /**
     * Contains an arbitrary string value that is used to supply additional information about a shape.
     *
     * @return an arbitrary string value that is used to supply additional information about a shape.
     */
    public String getData3() {
        return m_Data3;
    }

    /**
     * Sets an arbitrary string value that is used to supply additional information about a shape.
     *
     * @param value the new arbitrary string value that is used to supply additional information about a shape.
     */
    public void setData3(String value) {
        m_Data3 = value;
    }

    /**
     * Contains Clipping Path string value.
     *
     * @return clipping Path string value.
     */
    public String getClippingPath() {
        return m_ClippingPath;
    }

    /**
     * Sets the Clipping Path string value.
     *
     * @param value the new clipping path.
     */
    public void setClippingPath(String value) {
        m_ClippingPath = value;
    }

    /**
     * Contains a MIME (Multipurpose Internet Mail Extensions) encoded BLOB of picture data, such as Windows metafile, bitmap, or OLE data.
     *
     * @return a MIME (Multipurpose Internet Mail Extensions) encoded BLOB of picture data, such as Windows metafile, bitmap, or OLE data.
     */
    public ForeignData getForeignData() {
        return m_ForeignData;
    }

    /**
     * This attribute may only be present in shapes that are members of a group shape, and the group is an instance of a master. The attribute contains an ID that references the corresponding sub-shape in the master.
     *
     * @return this attribute may only be present in shapes that are members of a group shape, and the group is an instance of a master. The attribute contains an ID that references the corresponding sub-shape in the master.
     */
    public Shape getMasterShape() {
        return m_MasterShape;
    }

    /**
     * Sets the master shape.
     *
     * @param value the new master shape.
     */
    public void setMasterShape(Shape value) {
        m_MasterShape = value;
    }

    /**
     * The Master from which the shape inherits its data.
     *
     * @return the Master from which the shape inherits its data.
     */
    public Master getMaster() {
        return m_Master;
    }

    /**
     * Sets the Master from which the shape inherits its data.
     *
     * @param value the new Master from which the shape inherits its data.
     */
    public void setMaster(Master value) {
        m_Master = value;
    }

    /**
     * Shape's parent.
     *
     * @return shape's parent.
     */
    public Shape getParentShape() {
        return m_ParentShape;
    }

    /**
     * Sets the parent shape.
     *
     * @param value the new parent shape.
     */
    public void setParentShape(Shape value) {
        m_ParentShape = value;
    }

    Shape getTopParentShape() {
        if (this.getParentShape() == null) {
            return this;
        } else {
            return getParentShape().getTopParentShape();
        }
    }

    /**
     * Returns the top-level shape of an instance if this shape is part of a master instance. Read-only.
     *
     * @return the top-level shape of an instance if this shape is part of a master instance. Read-only.
     */
    public Shape getRootShape() {
        return getRShape();
    }

    private Shape getRShape() {
        if (getParentShape() != null) {
            return getParentShape().getRShape();
        } else {
            return this;
        }
    }

    /**
     * Root element of Visio objects hierarchy.
     *
     * @return root element of Visio objects hierarchy.
     */
    public Diagram getDiagram() {
        if (m_Diagram != null) {
            return m_Diagram;
        } else {
            if (m_Page != null) {
                return m_Page.getDiagram();
            } else {
                return m_Diagram;
            }
        }
    }

    /**
     * Sets the diagram.
     *
     * @param value the new diagram.
     */
    public void setDiagram(Diagram value) {
        m_Diagram = value;
    }

    /**
     * Root element of Visio objects hierarchy.
     *
     * @return root element of Visio objects hierarchy.
     */
    public Page getPage() {
        return m_Page;
    }

    /**
     * Sets the page.
     *
     * @param value the new page.
     */
    public void setPage(Page value) {
        m_Page = value;
    }

    ArrayList getTextInfos() {
        return m_textInfos;
    }

    void setTextInfos(ArrayList value) {
        m_textInfos = value;
    }

    private ArrayList m_textInfos;

    /**
     * Get Connectors type
     *
     * @return get Connectors type.
     */
    public int getConnectorsType() {
        if (this.m_Layout.getShapeRouteStyle().getValue() != ShapeRouteStyleValue.RIGHT_ANGLE &&
                this.m_Layout.getConLineRouteExt().getValue() == ConLineRouteExtValue.STRAIGHT) {
            return ConnectorsTypeValue.STRAIGHT_LINES;
        } else if (this.m_Layout.getShapeRouteStyle().getValue() == ShapeRouteStyleValue.RIGHT_ANGLE &&
                this.m_Layout.getConLineRouteExt().getValue() == ConLineRouteExtValue.STRAIGHT) {
            return ConnectorsTypeValue.RIGHT_ANGLE;
        } else if (this.m_Layout.getShapeRouteStyle().getValue() == ShapeRouteStyleValue.RIGHT_ANGLE &&
                this.m_Layout.getConLineRouteExt().getValue() == ConLineRouteExtValue.CURVED) {
            return ConnectorsTypeValue.CURVED_LINES;
        } else {
            return ConnectorsTypeValue.UNDEFINED;
        }
    }

    /**
     * Set Connectors type
     *
     * @param type Connectors type value
     */
    public void setConnectorsType(int type) {
        if (getPage() != null) {
            getPage().markChanged(Page.CHANGE_FLAG_SHAPE);
        }
        switch (type) {
            case ConnectorsTypeValue.STRAIGHT_LINES:
                ConnectorsHelper.createStraightConnector(this);
                this.getTextXForm().getTxtPinX().setValue(this.getXForm().getWidth().getValue() / 2);
                this.getTextXForm().getTxtPinY().setValue(this.getXForm().getHeight().getValue() / 2);
                this.m_Layout.getShapeRouteStyle().setValue(ShapeRouteStyleValue.CENTER_TO_CENTER);
                this.m_Layout.getConLineRouteExt().setValue(ConLineRouteExtValue.STRAIGHT);
                break;
            case ConnectorsTypeValue.RIGHT_ANGLE:
                ConnectorsHelper.createRightAngleConnector(this);
                this.m_Layout.getShapeRouteStyle().setValue(ShapeRouteStyleValue.RIGHT_ANGLE);
                this.m_Layout.getConLineRouteExt().setValue(ConLineRouteExtValue.STRAIGHT);
                break;
            case ConnectorsTypeValue.CURVED_LINES:
                ConnectorsHelper.createCurvedLinesConnector(this);
                this.m_Layout.getShapeRouteStyle().setValue(ShapeRouteStyleValue.RIGHT_ANGLE);
                this.m_Layout.getConLineRouteExt().setValue(ConLineRouteExtValue.CURVED);
                break;
            default:
                break;
        }
    }

    /**
     * Returns RelationFlag that represents the relationship of one shape to another shape.
     *
     * @param shape Shape
     * @return the RelationFlag that represents the relationship of this shape to the given shape.
     */
    public int getRelationFlag(Shape shape) {
        return new ShapeManipulationHelper(this).getRelationFlag(this, shape);
    }

    /**
     * Returns RelationShapeCollection that represents the relationshapes of one shape.
     *
     * @return relationShapeCollection that represents the relationshapes of one shape.
     */
    public RelationShapeCollection getRelationShapeCollection() {
        return new ShapeManipulationHelper(this).getRelationMap(this);
    }

    /**
     * Determines whether the shape behaves as a one-dimensional (1-D) object. Read-only.
     *
     * @return true if the shape behaves as a one-dimensional (1-D) object. Read-only.
     */
    public boolean isOneD() {
        return this.getXForm1D() != null && !(this.getXForm1D().getBeginX().getValue() == ShareConst.DOUBLE_DEFAULT &&
                this.getXForm1D().getBeginY().getValue() == ShareConst.DOUBLE_DEFAULT &&
                this.getXForm1D().getEndX().getValue() == ShareConst.DOUBLE_DEFAULT &&
                this.getXForm1D().getEndY().getValue() == ShareConst.DOUBLE_DEFAULT);
    }

    /**
     * Determines whether the shape behaves as a two-dimensional (2-D) object.
     *
     * @return true if the shape behaves as a two-dimensional (2-D) object.
     */
    public boolean isTwoD() {
        return (this.getXForm1D() == null || (this.getXForm1D().getBeginX().getValue() == ShareConst.DOUBLE_DEFAULT &&
                this.getXForm1D().getBeginY().getValue() == ShareConst.DOUBLE_DEFAULT &&
                this.getXForm1D().getEndX().getValue() == ShareConst.DOUBLE_DEFAULT &&
                this.getXForm1D().getEndY().getValue() == ShareConst.DOUBLE_DEFAULT));
    }

    /**
     * Sets whether the shape behaves as a two-dimensional (2-D) object.
     *
     * @param value true if the shape behaves as a two-dimensional (2-D) object.
     */
    public void setTwoD(boolean value) {
        if (getPage() != null) {
            getPage().markChanged(Page.CHANGE_FLAG_SHAPE);
        }
        if (value) {
            setXForm1D(new XForm1D(this.getNode()));
        } else {
            this.setXForm1D(new XForm1D(this.getNode()));
            this.getXForm1D().getBeginX().setValue(0);
        }
    }

    /**
     * Returns the index of a shape in the z-order except the guide shape.
     *
     * @return the index of a shape in the z-order except the guide shape.
     */
    public int getZOrderIndex() {
        return getIndex();
    }

    int getIndex() {
        int index = -1;
        if (this.getPage() == null || this.getPage().getShapes() == null) {
            return 0;
        }
        for (int i = 0; i < this.getPage().getShapes().size(); i++) {
            Shape s = this.getPage().getShapes().get(i);
            if (s.getType() == TypeValue.GUIDE) {
                continue;
            } else {
                index++;
                if (s == this) {
                    return index;
                }
            }
        }
        return -1;
    }

    void calculateFiedsValue() {
        for (Field fld : getFields()) {
            fld.getValue().setVal(this.getFormulaString(fld.getValue().getVal(), fld));
        }
    }

    Page getCurrentPage() {
        return m_CurrentPage;
    }

    void setCurrentPage(Page value) {
        m_CurrentPage = value;
    }

    boolean isConnector() {
        final String Connector = "Connector";
        return (this.getFillStyle() != null && this.getFillStyle().getNameU().equals(Connector))
                || (this.getLineStyle() != null && this.getLineStyle().getNameU().equals(Connector))
                || (this.getTextStyle() != null && this.getTextStyle().getNameU().equals(Connector))
                || (this.getMasterShape() != null && this.getMasterShape().getFillStyle() != null && this.getMasterShape().getFillStyle().getNameU().equals(Connector))
                || (this.getMasterShape() != null && this.getMasterShape().getLineStyle() != null && this.getMasterShape().getLineStyle().getNameU().equals(Connector))
                || (this.getMasterShape() != null && this.getMasterShape().getTextStyle() != null && this.getMasterShape().getTextStyle().getNameU().equals(Connector));
    }

    String getFormulaString(String text, Field fld) {
        String result = text;
        int number = 0;
        boolean needParse = true;
        Page p = this.getCurrentPage();
        int count = 0;
        for (Page page : this.getDiagram().getPages()) {
            if (page.getBackground() != BOOL.TRUE) {
                count++;
            }
        }
        int cIndex = fld.getValue().getUfev().getF().indexOf("PAGECOUNT(");
        if (cIndex != -1) {
            needParse = false;
        }

        String formula = fld.getValue().getUfev().getF()
                .replace("PAGECOUNT()", Integer.toString(count))
                .replace("\"", "")
                .replace("&", "");

        int textIndex = formula.indexOf("SHAPETEXT(");
        if (textIndex != -1) {
            int indCloseBracet = FormulasParser.getIndexOfClosingBracet(formula, textIndex + 9);
            String t = formula.substring(textIndex + 10, textIndex + indCloseBracet);
            int indPage = t.indexOf("Pages");
            int indSheet = t.indexOf("Sheet.");
            int indMark = t.indexOf("!");

            Matcher pageMatch = Pattern.compile("Pages\\[([^\\]]+)\\]").matcher(t);
            if (pageMatch.find()) {
                String pageName = pageMatch.group(1);
                p = this.getDiagram().getPages().getPage(pageName);
            }

            Matcher sheetMatch = Pattern.compile("Sheet\\.(\\d+)").matcher(t);
            if (sheetMatch.find()) {
                String id = sheetMatch.group(1);
                Shape shape = p.getShapes().getShapeIncludingChild(PalFormatter.parseInt(id));
                if (shape == null) {
                    shape = this.getPage().getShapes().getShapeIncludingChild(PalFormatter.parseInt(id));
                }
                if (shape != null) {
                    String shapetext = MiscUtils.trim(shape.getPureText(), '\n');
                    formula = formula.substring(0, textIndex) + shapetext + formula.substring(indCloseBracet + 1);
                }
            }
        }
        if (formula.contains("PAGENUMBER()")) {
            if (p != null && p.getBackground() != BOOL.TRUE) {
                number = p.getIndex() + 1;
            } else {
                number = 0;
            }
            String newFormula = formula.replace("PAGENUMBER()", Integer.toString(number));
            if (needParse) {
                VariablesKeeper variables = new VariablesKeeper(this);
                FormulasParser parser = new FormulasParser(variables);
                double r = parser.parse(newFormula);
                if (!Double.isNaN(r)) {
                    int output = (int) r;
                    result = Integer.toString(output);
                }
            } else {
                result = newFormula;
            }
        } else if (formula.contains("PAGENAME()")) {
            String pageName = "";
            if (p == null) {
                Page page = this.getPage();
                if (page != null) {
                    pageName = (page.getName() != null && page.getName().length() > 0) ? page.getName() : page.getNameU();
                }
            } else {
                pageName = (p.getName() != null && p.getName().length() > 0) ? p.getName() : p.getNameU();
            }
            String newFormula = formula.replace("PAGENAME()", pageName);
            result = newFormula;
        } else if (formula.equals("TITLE()")) {
            result = this.getDiagram().getDocumentProps().getTitle();
        } else if (formula.equals("DATA1()")) {
            result = this.getData1();
        } else if (formula.equals("DATA2()")) {
            result = this.getData2();
        } else if (formula.equals("DATA3()")) {
            result = this.getData3();
        } else if (formula.equals("CREATOR()")) {
            result = this.getDiagram().getDocumentProps().getCreator();
        } else if (formula.equals("Inh")) {

        } else if (formula.equals("DOCLASTEDIT()")) {

        } else if (formula.contains("!") && !formula.contains("(")) {
            result = parse(text, formula);
        }

        if (fld.getValue().getUfev().getF().equals("Inh") && this.getMasterShape() != null && this.getMasterShape().getFields() != null) {
            VariablesKeeper variables = new VariablesKeeper(this);
            FormulasParser parser = new FormulasParser(variables);
            Field mField = this.getMasterShape().getFields().getFieldByIx(fld.getIX());
            if (mField != null) {
                if (mField.getValue().getUfev().getF().contains("User.ValueText")) {
                    String str = parser.parseString(this, mField.getValue().getUfev());
                    if (str.isEmpty()) {
                        return result;
                    } else {
                        result = str;
                    }
                } else {
                    result = this.getFormulaString(result, mField);
                }
            }
        }

        return result;
    }

    private String parse(String text, String formula) {
        String result = text;
        int index = formula.indexOf("!") + 1;
        String sheet = formula.substring(0, index - 1);
        String behind = formula.substring(index);
        if (behind.contains(".")) {
            String user = behind.substring(0, behind.indexOf("."));
            String name = behind.substring(behind.indexOf(".") + 1);
            if (name.contains(".")) {
                name = name.substring(0, name.indexOf("."));
            }
            if (getUsers() != null) {
                for (User u : this.getUsers()) {
                    if (u.getName().equals(name)) {
                        result = u.getValue().getVal();
                    }
                }
            }
            int sIndex = sheet.indexOf(".") + 1;
            if (sIndex != -1) {
                String id = sheet.substring(sIndex);
                if (MiscUtils.isNumber(id)) {
                    int shapeId = PalFormatter.parseInt(id);
                    if (getPage() != null) {
                        Shape shape = getPage().getShapes().getShape(shapeId);
                        if (shape != null) {
                            if (user.equals("Prop") && shape.getProps() != null) {
                                Prop prop = shape.getProps().getPropByName(name);
                                if (prop != null) {
                                    return prop.getValue().getVal();
                                }
                            }
                        }
                    }
                }
            }
        }
        if (sheet.contains(".")) {
            int sheetIndex = sheet.indexOf(".") + 1;
            if (sheetIndex != -1) {
                String id = sheet.substring(sheetIndex);
                if (MiscUtils.isNumber(id)) {
                    int shapeId = PalFormatter.parseInt(id);
                    if (getPage() != null) {
                        Shape shape = getPage().getShapes().getShape(shapeId);
                        if (shape != null) {
                            if (behind.equals("DATA1()")) {
                                return shape.getData1();
                            } else if (behind.equals("DATA2()")) {
                                return shape.getData2();
                            } else if (behind.equals("DATA3()")) {
                                return shape.getData3();
                            } else if (behind.contains("TheText") && sheet.contains("SHAPETEXT")) {
                                if (shape.getText() != null && shape.getText().getValue().getText().indexOf(text) == -1) {
                                    return shape.getText().getValue().getText();
                                }
                            }
                        }
                    }
                }
            }
        }
        return result;
    }

    ThemeProps getThemeProps() {
        return m_ThemeProps;
    }

    /**
     * Apply a preset theme to this shape
     *
     * @param value the new preset theme.
     * @throws Exception if the theme cannot be applied.
     */
    public void setPresetTheme(int value) throws Exception {
        this.getDiagram().getThemes().confirmThemeImported(value);
        Theme.setPresetTheme(this.getThemeProps(), value);
    }

    /**
     * Apply a preset theme variant to this shape
     *
     * @param value the new preset theme variant.
     */
    public void setPresetThemeVariant(int value) {
        Theme.setPresetThemeVariant(this.getThemeProps(), value);
    }

    /**
     * Apply a preset theme variant quickstyle to this shape
     *
     * @param value the new preset theme quick style.
     */
    public void setPresetThemeQuickStyle(int value) {
        Theme.setPresetThemeQuickStyle(this.getThemeProps(), value);
    }

    /**
     * Apply a preset theme variant quickstyle to this shape, like theme styles options in shape styles dropdown list
     *
     * @param styleIndex the row of style matrics
     * @param colorIndex the column of style matrics
     */
    public void setPresetThemeStyleMatrics(int styleIndex, int colorIndex) {
        Theme.setPresetThemeStyleMatrics(this, styleIndex, colorIndex);
    }

    boolean isHasText() {
        if (!m_hasText && this.getText() != null) {
            return this.getText().getValue().getText().length() > 0;
        }
        return m_hasText;
    }

    void setHasText(boolean value) {
        m_hasText = value;
    }

    boolean isHasSpecialGeom() {
        GeomCollection geoms = this.getGeoms();
        if (geoms != null && geoms.size() == 1) {
            Geom geom = geoms.get(0);
            if (geom.getCoordinateCol().size() == 3 && this.getParentShape() != null && geom.getNoFill().getValue() == BOOL.TRUE && geom.getNoSnap().getValue() == BOOL.TRUE) {
                return true;
            }
        }
        return false;
    }


    /**
     * @param source Source shape
     */
    public void copy(Shape source) {
        if (getPage() != null) {
            getPage().markChanged(Page.CHANGE_FLAG_SHAPE);
        }
        this.m_Id = source.getPage() == null ? source.getID() : source.getPage().getShapes().getMaxId() + source.getID();
        this.m_Type = source.m_Type;
        this.setName(source.getName());
        this.setNameU(source.getNameU());
        this.setXForm(new XForm(getNode()));
        this.setXForm((XForm) source.getXForm().clone());
        if (source.getXForm1D() != null && !source.getXForm1D().isDefault()) {
            this.setXForm1D(new XForm1D(getNode()));
            this.setXForm1D((XForm1D) source.getXForm1D().clone());
        }
        if (source.m_TextXForm != null && !source.m_TextXForm.isDefault()) {
            this.m_TextXForm = new TextXForm(getNode());
            this.m_TextXForm = (TextXForm) source.m_TextXForm.clone();
        }
        if (source.getTextBlock() != null && !source.getTextBlock().isDefault()) {
            this.m_TextBlock = new TextBlock(getNode());
            setInternalTextBlock((TextBlock) source.getTextBlock().clone());
        }
        if (source.m_Align != null && !source.m_Align.isDefault()) {
            this.m_Align = new Align(getNode());
            this.m_Align = (Align) source.m_Align.clone();
        }

        if (source.getChars() != null && source.getChars().size() > 0) {
            this.m_Chars = new CharCollection(getNode());
            for (Char ch : source.getChars()) {
                Char newChar = (Char) ch.clone();
                m_Chars.add(newChar);
            }
        }

        if (source.getConnections() != null && source.getConnections().size() > 0) {
            this.m_Connections = new ConnectionCollection(getNode());
            for (Connection co : source.getConnections()) {
                Connection newCo = (Connection) co.clone();
                m_Connections.add(newCo);
            }
        }
        if (source.getConnectionABCDs() != null && source.getConnectionABCDs().size() > 0) {
            this.m_ConnectionABCDs = new ConnectionABCDCollection(getNode());
            for (ConnectionABCD co : source.getConnectionABCDs()) {
                ConnectionABCD newCo = (ConnectionABCD) co.clone();
                m_ConnectionABCDs.add(newCo);
            }
        }
        if (source.getControls() != null && source.getControls().size() > 0) {
            this.m_Controls = new ControlCollection(getNode());
            for (Control co : source.getControls()) {
                Control newCo = (Control) co.clone();
                m_Controls.add(newCo);
            }
        }
        this.m_Data1 = source.m_Data1;
        this.m_Data2 = source.m_Data2;
        this.m_Data3 = source.m_Data3;
        this.m_Del = source.m_Del;

        if (source.m_Event != null && !source.m_Event.isDefault()) {
            this.m_Event = new Event(getNode());
            this.m_Event = (Event) source.m_Event.clone();
        }

        if (source.getFields() != null && source.getFields().size() > 0) {
            this.m_Fields = new FieldCollection(getNode());
            for (Field fld : source.getFields()) {
                Field newFld = (Field) fld.clone();
                m_Fields.add(newFld);
            }
        }

        if (source.getGeoms() != null && source.getGeoms().size() > 0) {
            this.m_Geoms = new GeomCollection(getNode());
            for (Geom geom : source.getGeoms()) {
                Geom newGeom = (Geom) geom.clone();
                m_Geoms.add(newGeom);
            }
        }

        if (source.getHyperlinks() != null && source.getHyperlinks().size() > 0) {
            this.m_Hyperlinks = new HyperlinkCollection(getNode());
            for (Hyperlink link : source.getHyperlinks()) {
                Hyperlink newLink = (Hyperlink) link.clone();
                m_Hyperlinks.add(newLink);
            }
        }

        if (source.getShapes() != null && source.getShapes().size() > 0) {
            this.m_Shapes = new ShapeCollection(getNode());
            for (Shape shape : source.getShapes()) {
                Shape newShape = new Shape(getNode());
                newShape.copy(shape);
                m_Shapes.add(newShape);
            }
        }

        if (source.getText() != null && !source.getText().isDefault()) {
            this.m_Text = new Text();
            this.m_Text = (Text) source.getText().clone();
        }

        if (source.getTabsCollection() != null && source.getTabsCollection().size() > 0) {
            this.m_TabsCollection = new TabsCollection(getNode());
            for (TabCollection tabs : source.getTabsCollection()) {
                TabCollection newTabs = new TabCollection(getNode());
                for (Tab tab : tabs) {
                    Tab newTab = (Tab) tab.clone();
                    newTabs.add(newTab);
                }
                m_TabsCollection.add(newTabs);
            }
        }

        if (source.getLineStyle() != null) {
            this.m_LineStyle = new StyleSheet();
            this.m_LineStyle = (StyleSheet) source.getLineStyle().clone();
        }
        if (source.getFillStyle() != null) {
            this.m_FillStyle = new StyleSheet();
            this.m_FillStyle = (StyleSheet) source.getFillStyle().clone();
        }
        if (source.getTextStyle() != null) {
            this.m_TextStyle = new StyleSheet();
            this.m_TextStyle = (StyleSheet) source.getTextStyle().clone();
        }

        if (source.m_Line != null && !source.m_Line.isDefault()) {
            this.m_Line = new Line(getNode());
            this.m_Line = (Line) source.m_Line.clone();
        }

        if (source.m_Fill != null && !source.m_Fill.isDefault()) {
            this.m_Fill = new Fill(getNode());
            this.m_Fill = (Fill) source.m_Fill.clone();
        }
        if (source.m_Master != null) {
            this.setMaster(new Master());
            this.getMaster().setID(source.m_Master.getID());
            setMaster((Master) source.m_Master.clone());
        }

        if (source.m_MasterShape != null) {
            m_MasterShape = new Shape(getNode());
            m_MasterShape.copy(source.m_MasterShape);
        }
        if (source.m_Paras != null && source.m_Paras.size() > 0) {
            this.m_Paras = new ParaCollection(getNode());
            for (Para para : source.m_Paras) {
                Para newPara = (Para) para.clone();
                m_Paras.add(newPara);
            }
        }
        if (source.m_Props != null && source.m_Props.size() > 0) {
            this.m_Props = new PropCollection(getNode());
            for (Prop prop : source.m_Props) {
                Prop newProp = (Prop) prop.clone();
                m_Props.add(newProp);
            }
        }

        if (source.m_Layout != null) {
            this.m_Layout = new Layout(getNode());
            m_Layout = (Layout) source.getLayout().clone();
        }

        if (source.m_Users != null && source.m_Users.size() > 0) {
            this.m_Users = new UserCollection(getNode());
            for (User user : source.m_Users) {
                User newUser = (User) user.clone();
                m_Users.add(newUser);
            }
        }
        if (source.m_Foreign != null && !source.m_Foreign.isDefault()) {
            this.m_Foreign = new Foreign(getNode());
            m_Foreign = (Foreign) source.m_Foreign.clone();
        }
        if (source.m_ForeignData != null && source.m_ForeignData.getValue() != null) {
            this.m_ForeignData = new ForeignData(getNode());
            m_ForeignData = (ForeignData) source.m_ForeignData.clone();
        }
        if (source.m_ForeignData != null && source.m_ForeignData.getImageData() != null) {
            byte[] imageData = source.m_ForeignData.getImageData();
            this.m_ForeignData.setImageData(new byte[imageData.length]);
            System.arraycopy(imageData, 0, this.m_ForeignData.getImageData(), 0, imageData.length);
        }

        if (source.m_ForeignData != null && source.m_ForeignData.getObjectData() != null) {
            byte[] objectData = source.m_ForeignData.getObjectData();
            this.m_ForeignData.setObjectData(new byte[objectData.length]);
            this.m_ForeignData.setObjectType(source.m_ForeignData.getObjectType());
            System.arraycopy(objectData, 0, this.m_ForeignData.getObjectData(), 0, objectData.length);
            m_ForeignData.setInternalVsdxValue(objectData);
        }

        if (source.m_ThemeProps != null && !source.m_ThemeProps.isDefault()) {
            this.m_ThemeProps = new ThemeProps(getNode());
            m_ThemeProps = (ThemeProps) source.m_ThemeProps.clone();
        }
    }

    /** Brings the shape to the front of the z-order. */
    public void bringToFront() {
        if (getPage() != null) {
            getPage().markChanged(Page.CHANGE_FLAG_SHAPE);
        }
        ShapeCollection shapes = new ShapeManipulationHelper(this).getParentCollection();
        int index = shapes.indexOf(this);
        if (index < 0 || index == shapes.size() - 1)
            return;
        shapes.removeAt(index);
        shapes.insert(shapes.size(), this);
    }

    /** Moves the shape to the back of the z-order. */
    public void sendToBack() {
        if (getPage() != null) {
            getPage().markChanged(Page.CHANGE_FLAG_SHAPE);
        }
        ShapeCollection shapes = new ShapeManipulationHelper(this).getParentCollection();
        int index = shapes.indexOf(this);
        if (index <= 0)
            return;
        shapes.removeAt(index);
        shapes.insert(0, this);
    }

    /**
     * Returns an array that contains the identifiers (IDs) of the shapes that are connected to the shape.
     *
     * @param flag Filters the array of returned shape IDs by the directionality of the connectors. See Remarks for possible values ConnectedShapesFlags.
     * @param categoryFilter Filters the array of returned shape IDs by limiting it to the IDs of shapes that match the specified category String.
     * @return IDs array Int64.
     */
    public long[] connectedShapes(int flag, String categoryFilter) {
        return new ShapeManipulationHelper(this).connectedShapes(flag, categoryFilter);
    }

    /**
     * Indicates whether this shape is in a group shape.
     *
     * @return true if this shape is in a group shape.
     */
    public boolean isInGroup() {
        return getParentShape() != null;
    }

    /**
     * Indicates whether this two shapes are connected.
     *
     * @param shape shape
     * @return true if the two shapes are connected.
     */
    public boolean isConnected(Shape shape) {
        long[] shapes = new ShapeManipulationHelper(this).connectedShapes(ConnectedShapesFlags.CONNECTED_SHAPES_ALL_NODES, null);
        for (long id : shapes) {
            if (id == shape.getID()) {
                return true;
            }
        }
        return false;
    }

    /** Center the shape with respect to the extent of the page */
    public void centerDrawing() {
        this.getXForm().getPinX().setValue(this.getPage().getPageSheet().getPageProps().getPageWidth().getValue() / 2);
        this.getXForm().getPinY().setValue(this.getPage().getPageSheet().getPageProps().getPageHeight().getValue() / 2);
    }

    /**
     * Indicates whether this two shapes are glued.
     *
     * @param shape shape
     * @return true if the two shapes are glued.
     */
    public boolean isGlued(Shape shape) {
        long[] shapes = new ShapeManipulationHelper(this).gluedShapes(GluedShapesFlags.GLUED_SHAPES_ALL_1_D, null, null);
        for (long id : shapes) {
            if (id == shape.getID()) {
                return true;
            }
        }
        return false;
    }

    /**
     * Returns an array that contains the identifiers of the shapes that are glued to a shape.
     *
     * @param flag The dimensionality and directionality of the connection points of the shapes to return.See Remarks for possible values GluedShapesFlags.
     * @param categoryFilter Filters the array of returned shape IDs by limiting it to the IDs of shapes that match the specified category String.
     * @param otherShape Optional: additional shape to which returned shapes must also be glued, can be Shape or null.
     * @return IDs array Int64.
     */
    public long[] gluedShapes(int flag, String categoryFilter, Shape otherShape) {
        if (getPage() != null) {
            getPage().markChanged(Page.CHANGE_FLAG_SHAPE);
        }
        return new ShapeManipulationHelper(this).gluedShapes(flag, categoryFilter, otherShape);
    }

    /**
     * Returns an array that contains the identifiers of the shapes that are depends on a shape.
     *
     * @return IDs array Int64.
     */
    public long[] dependsOnShapes() {
        return new ShapeManipulationHelper(this).dependsOnShapes(this);
    }

    /**
     * Sets new angle of shape.
     * The angle's unit is radian.
     *
     * @param angle New angle which unit is radian not degree Double.
     */
    public void setAngle(double angle) {
        if (getPage() != null) {
            getPage().markChanged(Page.CHANGE_FLAG_SHAPE);
        }
        this.getXForm().getAngle().setValue(angle);
        this.getXForm().getAngle().setUfe(new UnitFormulaErr(MeasureConst.UNDEFINED, ShareConst.EMPTY, ShareConst.EMPTY));
        recalculateGeomCoordinates();
    }

    private void recalculateGeomCoordinates() {
        VariablesKeeper variables = new VariablesKeeper(this);
        GeomsHelper.setShapePositionF(this, variables);
        if (this.getMaster() == null) {
            FormulasHelper.setEmptyFormulas(this.getXForm());
        }
        new ShapeManipulationHelper(this).recalculateGeomCoordinates(this, variables);
    }

    /** Get the text string of a shape. */
    String getInternalText() {
        StringBuilder result = new StringBuilder();
        if (getText() != null && this.getText().getValue().size() > 0) {
            for (int i = 0; i < this.getText().getValue().size(); i++) {
                FormatTxt formatTxt = getText().getValue().get(i);
                if (formatTxt instanceof Txt) {
                    result.append(formatTxt.getValue());
                } else if (formatTxt instanceof Fld) {
                    String str = formatTxt.getValue();
                    int index = str.indexOf(">");
                    if (index != -1) {
                        String c = str.substring(index + 1);
                        int closeIndex = c.indexOf("<");
                        if (closeIndex != -1) {
                            String text = c.substring(0, closeIndex);
                            result.append(text);
                        }
                    }
                }
            }
        } else {
            if (this.getMasterShape() != null && this.getMasterShape().getText() != null && this.getMasterShape().getText().getValue().size() > 0) {
                for (int i = 0; i < this.getMasterShape().getText().getValue().size(); i++) {
                    FormatTxt formatTxt = this.getMasterShape().getText().getValue().get(i);
                    if (formatTxt instanceof Txt) {
                        result.append(formatTxt.getValue());
                    } else if (formatTxt instanceof Fld) {
                        Fld fld = (Fld) formatTxt;
                        if (getFields() != null) {
                            Field field = this.getFields().getField(fld.getIX());
                            if (field != null) {
                                String str = field.getValue().getVal();
                                int index = str.indexOf(">");
                                if (index != -1) {
                                    String c = str.substring(index + 1);
                                    int closeIndex = c.indexOf("<");
                                    if (closeIndex != -1) {
                                        String text = c.substring(0, closeIndex);
                                        result.append(text);
                                    }
                                } else {
                                    result.append(str);
                                }
                            }
                        }
                    }
                }
            }
        }
        return UriUtil.replaceEscapeChars(result.toString());
    }

    /**
     * Get the text displayed on the interface
     *
     * @return get the text displayed on the interface.
     */
    public String getDisplayText() {
        if (this.getType() == TypeValue.GROUP) {
            if (this.getGroup().getIsTextEditTarget().getValue() == BOOL.FALSE ||
                    (this.getMasterShape() != null && this.getMasterShape().getGroup().getIsTextEditTarget().getValue() == BOOL.FALSE)) {
                Shape last = ShapeManipulationHelper.getLastShape(this);
                if (last != null) {
                    return last.getInternalText();
                }
            }
        }
        return getInternalText();
    }

    /**
     * Get the text string
     *
     * @return get the text string.
     */
    public String getPureText() {
        return getInternalText();
    }

    /**
     * Replace the text string of a shape.
     *
     * @param replaceText the replacement text
     * @param text the text
     */
    public void replaceText(String text, String replaceText) {
        if (getPage() != null) {
            getPage().markChanged(Page.CHANGE_FLAG_SHAPE);
        }
        for (int i = 0; i < this.getText().getValue().size(); i++) {
            FormatTxt formatTxt = getText().getValue().get(i);
            if (formatTxt instanceof Txt) {
                if (MiscUtils.trim(MiscUtils.trim(formatTxt.getValue(), '\n'), '\r').equals(text)) {
                    ((Txt) formatTxt).setText(replaceText);
                }
            }
        }
    }

    /** Converts a selection or an object from another application (a linked or embedded object) to a group. */
    public void convertToGroup() {
        if (getPage() != null) {
            getPage().markChanged(Page.CHANGE_FLAG_SHAPE);
        }
        setType(TypeValue.GROUP);
    }

    private void init() {
        m_Shapes = new ShapeCollection(getNode());
        m_KeepGroupShapes = new ShapeCollection(getNode());
        m_Text = new Text(getNode());
        m_XForm = new XForm(getNode());

        m_Line = new Line(getNode());
        m_Fill = new Fill(getNode());

        m_XForm1D = new XForm1D(getNode());
        m_Event = new Event(getNode());
        m_LayerMem = new LayerMem(getNode());
        m_Foreign = new Foreign(getNode());
        m_TextBlock = new TextBlock(getNode());
        m_TextXForm = new TextXForm(getNode());
        m_Align = new Align(getNode());
        m_Protection = new Protection(getNode());
        m_Help = new Help(getNode());
        m_Misc = new Misc(getNode());
        m_Image = new Image(getNode());
        m_Group = new Group(getNode());
        m_Layout = new Layout(getNode());
        m_Chars = new CharCollection(getNode());
        m_Paras = new ParaCollection(getNode());
        m_TabsCollection = new TabsCollection(getNode());
        m_Scratchs = new ScratchCollection(getNode());
        m_Connections = new ConnectionCollection(getNode());
        m_ConnectionABCDs = new ConnectionABCDCollection(getNode());
        m_Fields = new FieldCollection(getNode());
        m_Controls = new ControlCollection(getNode());
        m_Geoms = new GeomCollection(getNode());
        m_Acts = new ActCollection(getNode());
        m_Users = new UserCollection(getNode());
        m_Props = new PropCollection(getNode());
        m_Hyperlinks = new HyperlinkCollection(getNode());
        m_SmartTagDefs = new SmartTagDefCollection(getNode());
        m_ForeignData = new ForeignData(getNode());
        m_ThemeProps = new ThemeProps(getNode());
    }

    static class ShapeNode extends Node {
        private Shape m_obj;

        ShapeNode(Shape obj, Node parent) {
            super(obj.getNodeName(), parent);
            m_obj = obj;
        }

        ShapeNode(Shape obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return getObj().isDefault();
        }

        Shape getObj() {
            return m_obj;
        }

        @Override
        protected String getInternalPath() {
            return super.getInternalPath() + String.format(ShareConst.INDEX, getObj().getID());
        }
    }
}
