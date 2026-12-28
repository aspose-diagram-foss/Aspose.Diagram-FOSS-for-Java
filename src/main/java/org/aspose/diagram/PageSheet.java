package org.aspose.diagram;

/**
 * Contains elements that define the page sheet for a Page or Master element.
 */
public class PageSheet {

    // Private fields
    private Guid m_UniqueID = Guid.EMPTY; 
    private StyleSheet m_LineStyle;
    private StyleSheet m_FillStyle;
    private StyleSheet m_TextStyle;
    private Node m_Node;

    private XForm m_XForm;
    private PageProps m_PageProps;
    private RulerGrid m_RulerGrid;
    private PageLayout m_PageLayout;
    private PrintProps m_PrintProps;
    private ScratchCollection m_Scratchs;
    private ConnectionCollection m_Connections;
    private ConnectionABCDCollection m_ConnectionABCDs;
    private ActCollection m_Acts;
    private LayerCollection m_Layers;
    private UserCollection m_Users;
    private PropCollection m_Props;
    private HyperlinkCollection m_Hyperlinks;
    private SmartTagDefCollection m_SmartTagDefs;
    private AnnotationCollection m_Annotations;
    private Foreign m_Foreign;
    private ForeignData m_ForeignData;
    private ShapeCollection m_Shapes;

    private ThemeProps m_ThemeProps;

    // ------------------------------------------------------------------------
    // Constructors
    // ------------------------------------------------------------------------
    /**
     */
    PageSheet(Node parent) {
        this.m_Node = new PageSheetNode(this, parent);
        init();
    }

    // ------------------------------------------------------------------------
    // Property accessors (C# properties -> Java getters/setters)
    // ------------------------------------------------------------------------
    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return PageSheetConst.PAGE_SHEET;
    }

    /**
     * Is default state of object
     */
    boolean isDefault() {
        return m_UniqueID.equals(Guid.EMPTY) &&
               m_LineStyle == null &&
               m_FillStyle == null &&
               m_TextStyle == null &&
               m_XForm.isDefault() &&
               m_PageProps.isDefault() &&
               m_RulerGrid.isDefault() &&
               m_PageLayout.isDefault() &&
               m_PrintProps.isDefault() &&
               m_Scratchs.isDefault() &&
               m_Connections.isDefault() &&
               m_ConnectionABCDs.isDefault() &&
               m_Acts.isDefault() &&
               m_Layers.isDefault() &&
               m_Users.isDefault() &&
               m_Props.isDefault() &&
               m_Hyperlinks.isDefault() &&
               m_SmartTagDefs.isDefault() &&
               m_Foreign.isDefault() &&
               m_ForeignData.isDefault();
    }

    /**
     * StyleSheet element from which the PageSheet inherits line formatting.
     *
     * @return styleSheet element from which the PageSheet inherits line formatting.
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
        this.m_LineStyle = value;
    }

    /**
     * StyleSheet element from which the PageSheet inherits fill formatting.
     *
     * @return styleSheet element from which the PageSheet inherits fill formatting.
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
        this.m_FillStyle = value;
    }

    public void copy(PageSheet source) {
        this.m_ThemeProps = (ThemeProps) source.getThemeProps().clone();
        this.m_PageProps = (PageProps) source.getPageProps().clone();
    }

    /**
     * StyleSheet element from which the PageSheet inherits text formatting.
     *
     * @return styleSheet element from which the PageSheet inherits text formatting.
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
        this.m_TextStyle = value;
    }

    /**
     * A GUID (globally unique identifier) for the element.
     *
     * @return a GUID (globally unique identifier) for the element.
     */
    public Guid getUniqueID() {
        return m_UniqueID;
    }

    /**
     * Sets the GUID (globally unique identifier) for the element.
     *
     * @param value the new GUID (globally unique identifier) for the element.
     */
    public void setUniqueID(Guid value) {
        this.m_UniqueID = value;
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
     * Contains Diagram that control page attributes, such as the page width, height, and scale.
     *
     * @return diagram that control page attributes, such as the page width, height, and scale.
     */
    public PageProps getPageProps() {
        return m_PageProps;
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
     * Contains Diagram that control the page layout settings for shapes and connectors, such as spacing between all shapes on the page, spacing between all connectors on the page, and routing style for all connectors on the page.
     *
     * @return diagram that control the page layout settings for shapes and connectors, such as spacing between all shapes on the page, spacing between all connectors on the page, and routing style for all connectors on the page.
     */
    public PageLayout getPageLayout() {
        return m_PageLayout;
    }

    /**
     * Contains elements that control how the drawing page is formatted (appears) on the printer page.
     *
     * @return elements that control how the drawing page is formatted (appears) on the printer page.
     */
    public PrintProps getPrintProps() {
        return m_PrintProps;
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
     * Contains a collection of Act elements.
     *
     * @return a collection of Act elements.
     */
    public ActCollection getActs() {
        return m_Acts;
    }

    /**
     * Contains a collection of Layer elements.
     *
     * @return a collection of Layer elements.
     */
    public LayerCollection getLayers() {
        return m_Layers;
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
        return m_Props;
    }

    /**
     * Contains a collection of Hyperlink elements.
     *
     * @return a collection of Hyperlink elements.
     */
    public HyperlinkCollection getHyperlinks() {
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
     * Contains elements that contain information about comments inserted into a document page.
     *
     * @return elements that contain information about comments inserted into a document page.
     */
    public AnnotationCollection getAnnotations() {
        return m_Annotations;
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

    ShapeCollection getShapes() {
        return m_Shapes;
    }

    ThemeProps getThemeProps() {
        return m_ThemeProps;
    }

    void setInternalPrintProps(PrintProps props) {
        this.m_PrintProps = props;
    }

    // ------------------------------------------------------------------------
    // Private methods
    // ------------------------------------------------------------------------
    private void init() {
        m_XForm = new XForm(getNode());
        m_PageProps = new PageProps(getNode());
        m_RulerGrid = new RulerGrid(getNode());
        m_PageLayout = new PageLayout(getNode());
        m_PrintProps = new PrintProps(getNode());
        m_Scratchs = new ScratchCollection(getNode());
        m_Connections = new ConnectionCollection(getNode());
        m_ConnectionABCDs = new ConnectionABCDCollection(getNode());
        m_Acts = new ActCollection(getNode());
        m_Layers = new LayerCollection(getNode());
        m_Users = new UserCollection(getNode());
        m_Props = new PropCollection(getNode());
        m_Hyperlinks = new HyperlinkCollection(getNode());
        m_SmartTagDefs = new SmartTagDefCollection(getNode());
        m_Annotations = new AnnotationCollection(getNode());
        m_Foreign = new Foreign(getNode());
        m_ForeignData = new ForeignData(getNode());
        m_Shapes = new ShapeCollection(getNode());
        m_ThemeProps = new ThemeProps(getNode());
    }

    // ------------------------------------------------------------------------
    // Nested class PageSheetNode
    // ------------------------------------------------------------------------
    /**
     */
    static class PageSheetNode extends Node {
        private PageSheet m_obj;

        PageSheetNode(PageSheet obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        PageSheetNode(PageSheet obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return getObj().isDefault();
        }

        PageSheet getObj() {
            return m_obj;
        }

        @Override
        protected String getInternalPath() {
            return super.getInternalPath() + String.format(ShareConst.INDEX, getObj().getUniqueID());
        }
    }
}
