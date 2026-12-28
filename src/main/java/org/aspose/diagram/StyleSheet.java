package org.aspose.diagram;

/**
 * Represents a style defined in a document.
 */
public class StyleSheet {

    // Private fields
    private int m_ID = ShareConst.INT_DEFAULT;
    private String m_Name = ShareConst.EMPTY;
    private String m_NameU = ShareConst.EMPTY;
    private int m_LineStyle_ = ShareConst.INT_DEFAULT_;
    private int m_FillStyle_ = ShareConst.INT_DEFAULT_;
    private int m_TextStyle_ = ShareConst.INT_DEFAULT_;
    private StyleSheet m_LineStyle;
    private StyleSheet m_FillStyle;
    private StyleSheet m_TextStyle;
    private Node m_Node;

    private Line m_Line;
    private Fill m_Fill;
    private Event m_Event;
    private LayerMem m_LayerMem;
    private StyleProp m_StyleProp;
    private TextBlock m_TextBlock;
    private Protection m_Protection;
    private Help m_Help;
    private Misc m_Misc;
    private RulerGrid m_RulerGrid;
    private Image m_Image;
    private Group m_Group;
    private Layout m_Layout;
    private PageLayout m_PageLayout;
    private PrintProps m_PrintProps;
    private PageProps m_PageProps;
    private CharCollection m_Chars;
    private ParaCollection m_Paras;
    private TabsCollection m_TabsCollection;
    private ConnectionCollection m_Connections;
    private ConnectionABCDCollection m_ConnectionABCDs;
    private Foreign m_Foreign;
    private ForeignData m_ForeignData;

    private ThemeProps m_ThemeProps;


    // Constructors
    public StyleSheet() {
        this(null);
    }

    StyleSheet(Node parent) {
        this.m_Node = new StyleSheetNode(this, parent);
        init();
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return StyleSheetConst.STYLE_SHEET;
    }

    boolean isDefault() {
        return m_ID == ShareConst.INT_DEFAULT &&
               m_Name.equals(ShareConst.EMPTY) &&
               m_NameU.equals(ShareConst.EMPTY) &&
               m_LineStyle_ == ShareConst.INT_DEFAULT_ &&
               m_FillStyle_ == ShareConst.INT_DEFAULT_ &&
               m_TextStyle_ == ShareConst.INT_DEFAULT_ &&
               m_Line.isDefault() &&
               m_Fill.isDefault() &&
               m_Event.isDefault() &&
               m_LayerMem.isDefault() &&
               m_StyleProp.isDefault() &&
               m_TextBlock.isDefault() &&
               m_Protection.isDefault() &&
               m_Help.isDefault() &&
               m_Misc.isDefault() &&
               m_RulerGrid.isDefault() &&
               m_Image.isDefault() &&
               m_Group.isDefault() &&
               m_Layout.isDefault() &&
               m_PageLayout.isDefault() &&
               m_PrintProps.isDefault() &&
               m_Chars.isDefault() &&
               m_Paras.isDefault() &&
               m_TabsCollection.isDefault() &&
               m_Connections.isDefault() &&
               m_ConnectionABCDs.isDefault() &&
               m_Foreign.isDefault() &&
               m_ForeignData.isDefault();
    }

    Diagram getDiagram() {
        Diagram.DiagramNode diagramNode = (Diagram.DiagramNode) this.getNode().getParent().getParent();
        return (Diagram) diagramNode.getObj();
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

    int getLineStyle_() {
        return m_LineStyle_;
    }

    void setLineStyle_(int value) {
        m_LineStyle_ = value;
    }

    int getFillStyle_() {
        return m_FillStyle_;
    }

    void setFillStyle_(int value) {
        m_FillStyle_ = value;
    }

    int getTextStyle_() {
        return m_TextStyle_;
    }

    void setTextStyle_(int value) {
        m_TextStyle_ = value;
    }

    /**
     * StyleSheet element from which this style inherits line formatting.
     *
     * @return styleSheet element from which this style inherits line formatting.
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
     * StyleSheet element from which this style inherits fill formatting.
     *
     * @return styleSheet element from which this style inherits fill formatting.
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
     * StyleSheet element from which this style inherits text formatting.
     *
     * @return styleSheet element from which this style inherits text formatting.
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
     * Contains elements that control line attributes for a shape, such as pattern, weight, and color. These elements determine whether the line ends are formatted (for example, with an arrowhead), the size of line end formats, radius of the rounding circle applied to the line, and line cap style (round or square).
     *
     * @return elements that control line attributes for a shape, such as pattern, weight, and color. These elements determine whether the line ends are formatted (for example, with an arrowhead), the size of line end formats, radius of the rounding circle applied to the line, and line cap style (round or square).
     */
    public Line getLine() {
        return m_Line;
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
     * Contains elements that specify formulas that control shape events.
     *
     * @return elements that specify formulas that control shape events.
     */
    public Event getEvent() {
        return m_Event;
    }

    LayerMem getLayerMem() {
        return m_LayerMem;
    }

    /**
     * Contains elements that control style behavior, such as whether a style includes text, line, and fill attributes.
     *
     * @return elements that control style behavior, such as whether a style includes text, line, and fill attributes.
     */
    public StyleProp getStyleProp() {
        return m_StyleProp;
    }

    /**
     * Contains elements that specify the alignment, margins, and default tab stop positions of text in a shape's text block.
     *
     * @return elements that specify the alignment, margins, and default tab stop positions of text in a shape's text block.
     */
    public TextBlock getTextBlock() {
        return m_TextBlock;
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
     * Contains elements that specify the settings of the page's rulers and grid.
     *
     * @return elements that specify the settings of the page's rulers and grid.
     */
    public RulerGrid getRulerGrid() {
        return m_RulerGrid;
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
     * Contains Diagram that control the page layout settings for shapes and connectors, such as spacing between all shapes on the page, spacing between all connectors on the page, and routing style for all connectors on the page.
     *
     * @return diagram that control the page layout settings for shapes and connectors, such as spacing between all shapes on the page, spacing between all connectors on the page, and routing style for all connectors on the page.
     */
    public PageLayout getPageLayout() {
        return m_PageLayout;
    }

    PrintProps getPrintProps() {
        return m_PrintProps;
    }

    PageProps getPageProps() {
        return m_PageProps;
    }

    /**
     * Contains a collection of Char elements.
     *
     * @return a collection of Char elements.
     */
    public CharCollection getChars() {
        return m_Chars;
    }

    /**
     * Contains a collection of Para elements.
     *
     * @return a collection of Para elements.
     */
    public ParaCollection getParas() {
        return m_Paras;
    }

    /**
     * Contains a collection of Tab elements.
     *
     * @return a collection of Tab elements.
     */
    public TabsCollection getTabsCollection() {
        return m_TabsCollection;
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
     * Contains elements specifying the width and height of an object from another program used in a Microsoft Visio document. Also includes elements specifying the distance the object's image is offset within its borders.
     *
     * @return elements specifying the width and height of an object from another program used in a Microsoft Visio document. Also includes elements specifying the distance the object's image is offset within its borders.
     */
    public Foreign getForeign() {
        return m_Foreign;
    }

    /**
     * Contains a MIME (Multipurpose Internet Mail Extensions) encoded BLOB of picture data, such as Windows metafile, bitmap, or OLE data.
     *
     * @return a MIME (Multipurpose Internet Mail Extensions) encoded BLOB of picture data, such as Windows metafile, bitmap, or OLE data.
     */
    public ForeignData getForeignData() {
        return m_ForeignData;
    }

    ThemeProps getThemeProps() {
        return m_ThemeProps;
    }

    private void init() {
        m_Line = new Line(getNode());
        m_Fill = new Fill(getNode());
        m_Event = new Event(getNode());
        m_LayerMem = new LayerMem(getNode());
        m_StyleProp = new StyleProp(getNode());
        m_TextBlock = new TextBlock(getNode());
        m_Protection = new Protection(getNode());
        m_Help = new Help(getNode());
        m_Misc = new Misc(getNode());
        m_RulerGrid = new RulerGrid(getNode());
        m_Image = new Image(getNode());
        m_Group = new Group(getNode());
        m_Layout = new Layout(getNode());
        m_PageLayout = new PageLayout(getNode());
        m_PrintProps = new PrintProps(getNode());
        m_PageProps = new PageProps(getNode());
        m_Chars = new CharCollection(getNode());
        m_Paras = new ParaCollection(getNode());
        m_TabsCollection = new TabsCollection(getNode());
        m_Connections = new ConnectionCollection(getNode());
        m_ConnectionABCDs = new ConnectionABCDCollection(getNode());
        m_Foreign = new Foreign(getNode());
        m_ForeignData = new ForeignData(getNode());
        m_ThemeProps = new ThemeProps(getNode());
    }

    public Object clone() {
        StyleSheet copy = new StyleSheet();
        copy.setFillStyle(new StyleSheet());
        if (getFillStyle() != null) {
            copy.getFillStyle().setID(getFillStyle().getID());

        }
        copy.setLineStyle(new StyleSheet());
        if (getLineStyle() != null) {
            copy.getLineStyle().setID(getLineStyle().getID());
        }
        copy.setTextStyle(new StyleSheet());
        if (getTextStyle() != null) {
            copy.getTextStyle().setID(getTextStyle().getID());
        }
        copy.setID(getID());

        if (!getLine().isDefault()) {
            copy.m_Line = new Line(getNode());
            copy.m_Line = (Line) this.getLine().clone();
        }
        if (!getFill().isDefault()) {
            copy.m_Fill = new Fill(getNode());
            copy.m_Fill = (Fill) this.getFill().clone();
        }
        if (getChars().getCount() > 0) {
            copy.m_Chars = new CharCollection(getNode());
            for (Char ch : getChars()) {
                copy.m_Chars.add((Char) ch.clone());
            }
        }
        if (!m_ThemeProps.isDefault()) {
            copy.m_ThemeProps = new ThemeProps(getNode());
            copy.m_ThemeProps = (ThemeProps) this.m_ThemeProps.clone();
        }
        if (!m_TextBlock.isDefault()) {
            copy.m_TextBlock = new TextBlock(getNode());
            copy.m_TextBlock = (TextBlock) this.m_TextBlock.clone();
        }
        if (getParas().getCount() > 0) {
            copy.m_Paras = new ParaCollection(getNode());
            for (Para pa : getParas()) {
                copy.m_Paras.add((Para) pa.clone());
            }
        }
        return copy;
    }

    static class StyleSheetNode extends Node {
        private StyleSheet m_obj;

        StyleSheetNode(StyleSheet obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        StyleSheetNode(StyleSheet obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }

        StyleSheet getObj() {
            return m_obj;
        }

        @Override
        protected String getInternalPath() {
            return super.getInternalPath() + String.format(ShareConst.INDEX, m_obj.getID());
        }
    }
}
