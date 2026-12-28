package org.aspose.diagram;

/**
 * Contains cells that control the page layout settings for shapes and connectors,
 * such as spacing between all shapes on the page, spacing between all connectors on the page,
 * and routing style for all connectors on the page.
 */
public class PageLayout {

    private int m_Del = ShareConst.BOOL_DEFAULT;
    private Node m_Node;
    private BoolValue m_ResizePage = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_EnableGrid = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_DynamicsOff = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_CtrlAsInput = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_AvoidPageBreaks = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private PlaceStyle m_PlaceStyle = new PlaceStyle(PlaceStyleValue.UNDEFINED);
    private RouteStyle m_RouteStyle = new RouteStyle(RouteStyleValue.UNDEFINED);
    private PlaceDepth m_PlaceDepth = new PlaceDepth(PlaceDepthValue.UNDEFINED);
    private BoolValue m_PlowCode = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private LineJumpCode m_LineJumpCode = new LineJumpCode(LineJumpCodeValue.UNDEFINED);
    private LineJumpStyle m_LineJumpStyle = new LineJumpStyle(LineJumpStyleValue.UNDEFINED);
    private PageLineJumpDirX m_PageLineJumpDirX = new PageLineJumpDirX(PageLineJumpDirXValue.UNDEFINED);
    private PageLineJumpDirY m_PageLineJumpDirY = new PageLineJumpDirY(PageLineJumpDirYValue.UNDEFINED);
    private DoubleValue m_LineToNodeX = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_LineToNodeY = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_BlockSizeX = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_BlockSizeY = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_AvenueSizeX = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_AvenueSizeY = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_LineToLineX = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_LineToLineY = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_LineJumpFactorX = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_LineJumpFactorY = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private LineAdjustFrom m_LineAdjustFrom = new LineAdjustFrom(LineAdjustFromValue.UNDEFINED);
    private LineAdjustTo m_LineAdjustTo = new LineAdjustTo(LineAdjustToValue.UNDEFINED);
    private PlaceFlip m_PlaceFlip = new PlaceFlip(PlaceFlipValue.UNDEFINED);
    private LineRouteExt m_LineRouteExt = new LineRouteExt(LineRouteExtValue.UNDEFINED);
    private BoolValue m_PageShapeSplit = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);

    /**
     */
    PageLayout(Node parent) {
        this.m_Node = new PageLayoutNode(this, parent);
    }

    // -------------------------------------------------------------------------
    // -------------------------------------------------------------------------

/**
 * It is base class for all nodes in object model
 */
    Node getNode() {
        return this.m_Node;
    }

    /**
     */
    String getNodeName() {
        return DGConst.PageLayoutConst.PAGE_LAYOUT;
    }

    /**
     */
    boolean isDefault() {
        return this.m_Del == ShareConst.BOOL_DEFAULT &&
               this.m_ResizePage.isDefault() &&
               this.m_EnableGrid.isDefault() &&
               this.m_DynamicsOff.isDefault() &&
               this.m_CtrlAsInput.isDefault() &&
               this.m_AvoidPageBreaks.isDefault() &&
               this.m_PlaceStyle.isDefault() &&
               this.m_RouteStyle.isDefault() &&
               this.m_PlaceDepth.isDefault() &&
               this.m_PlowCode.isDefault() &&
               this.m_LineJumpCode.isDefault() &&
               this.m_LineJumpStyle.isDefault() &&
               this.m_PageLineJumpDirX.isDefault() &&
               this.m_PageLineJumpDirY.isDefault() &&
               this.m_LineToNodeX.isDefault() &&
               this.m_LineToNodeY.isDefault() &&
               this.m_BlockSizeX.isDefault() &&
               this.m_BlockSizeY.isDefault() &&
               this.m_AvenueSizeX.isDefault() &&
               this.m_AvenueSizeY.isDefault() &&
               this.m_LineToLineX.isDefault() &&
               this.m_LineToLineY.isDefault() &&
               this.m_LineJumpFactorX.isDefault() &&
               this.m_LineJumpFactorY.isDefault() &&
               this.m_LineAdjustFrom.isDefault() &&
               this.m_LineAdjustTo.isDefault() &&
               this.m_PlaceFlip.isDefault() &&
               this.m_LineRouteExt.isDefault() &&
               this.m_PageShapeSplit.isDefault();
    }

    /**
     * Public BOOL Del property.
     *
     * @return public BOOL Del property.
     */
    public int getDel() {
        return this.m_Del;
    }

    /**
     * Sets the del.
     *
     * @param value the new del.
     */
    public void setDel(int value) {
        this.m_Del = value;
    }

    /**
     * Specifies whether to enlarge the page to enclose the drawing after a user selects Lay Out Shapes (Shapes menu).
     *
     * @return to enlarge the page to enclose the drawing after a user selects Lay Out Shapes (Shapes menu).
     */
    public BoolValue getResizePage() {
        return this.m_ResizePage;
    }

    /**
     * Specifies whether Microsoft Visio lays out shapes based on an internal page grid when the user selects Lay Out Shapes (Shape menu).
     *
     * @return microsoft Visio lays out shapes based on an internal page grid when the user selects Lay Out Shapes (Shape menu).
     */
    public BoolValue getEnableGrid() {
        return this.m_EnableGrid;
    }

    /**
     * Specifies whether placeable shapes move and connectors reroute around other shapes and connectors on the drawing page.
     *
     * @return placeable shapes move and connectors reroute around other shapes and connectors on the drawing page.
     */
    public BoolValue getDynamicsOff() {
        return this.m_DynamicsOff;
    }

    /**
     * Determines which shape is the parent when using shapes by control handles. This element sets the behavior for all the shapes on the drawing page.
     *
     * @return which shape is the parent when using shapes by control handles. This element sets the behavior for all the shapes on the drawing page.
     */
    public BoolValue getCtrlAsInput() {
        return this.m_CtrlAsInput;
    }

    /**
     * Specifies how shapes are placed on the page when shapes are laid out when a user selects Lay Out Shapes (Shape menu).
     *
     * @return how shapes are placed on the page when shapes are laid out when a user selects Lay Out Shapes (Shape menu).
     */
    public BoolValue getAvoidPageBreaks() {
        return this.m_AvoidPageBreaks;
    }

    /**
     * Specifies the routing style and direction for all dynamic connectors on the drawing page that don't have a local routing style.
     *
     * @return the routing style and direction for all dynamic connectors on the drawing page that don't have a local routing style.
     */
    public PlaceStyle getPlaceStyle() {
        return this.m_PlaceStyle;
    }

    /**
     * For a drawing that is laid out automatically, specifies the method by which the drawing is analyzed before creating the layout and determines the type of layout.
     *
     * @return for a drawing that is laid out automatically, specifies the method by which the drawing is analyzed before creating the layout and determines the type of layout.
     */
    public RouteStyle getRouteStyle() {
        return this.m_RouteStyle;
    }

    /**
     * Specifies whether placeable shapes move away when the user drags a placeable shape near another placeable shape on the drawing page.
     *
     * @return placeable shapes move away when the user drags a placeable shape near another placeable shape on the drawing page.
     */
    public PlaceDepth getPlaceDepth() {
        return this.m_PlaceDepth;
    }

    /**
     * Determines the dynamic connectors to which you want to add jumps.
     *
     * @return the dynamic connectors to which you want to add jumps.
     */
    public BoolValue getPlowCode() {
        return this.m_PlowCode;
    }

    /**
     * Specifies the line jump style for all connectors on the drawing page that don't have a local line jump style.
     *
     * @return the line jump style for all connectors on the drawing page that don't have a local line jump style.
     */
    public LineJumpCode getLineJumpCode() {
        return this.m_LineJumpCode;
    }

    /**
     * Specifies the direction of line jumps on horizontal segments of dynamic connectors on the drawing page for which you haven't applied a local jump direction.
     *
     * @return the direction of line jumps on horizontal segments of dynamic connectors on the drawing page for which you haven't applied a local jump direction.
     */
    public LineJumpStyle getLineJumpStyle() {
        return this.m_LineJumpStyle;
    }

    /**
     * Specifies the direction of line jumps on vertical dynamic connectors on the drawing page for which you haven't applied a local jump direction.
     *
     * @return the direction of line jumps on vertical dynamic connectors on the drawing page for which you haven't applied a local jump direction.
     */
    public PageLineJumpDirX getPageLineJumpDirX() {
        return this.m_PageLineJumpDirX;
    }

    /**
     * Specifies the minimum horizontal clearance between dynamic connectors and shapes on the drawing page.
     *
     * @return the minimum horizontal clearance between dynamic connectors and shapes on the drawing page.
     */
    public PageLineJumpDirY getPageLineJumpDirY() {
        return this.m_PageLineJumpDirY;
    }

    /**
     * Specifies the minimum vertical clearance between dynamic connectors and shapes on the drawing page.
     *
     * @return the minimum vertical clearance between dynamic connectors and shapes on the drawing page.
     */
    public DoubleValue getLineToNodeX() {
        return this.m_LineToNodeX;
    }

    /**
     * Determines the horizontal block size, the area in which each of your shapes must fit on the drawing page when you use Microsoft Visio to lay out shapes on the drawing page.
     *
     * @return the horizontal block size, the area in which each of your shapes must fit on the drawing page when you use Microsoft Visio to lay out shapes on the drawing page.
     */
    public DoubleValue getLineToNodeY() {
        return this.m_LineToNodeY;
    }

    /**
     * Determines the vertical block size, the area in which each of your shapes must fit on the drawing page when you use Microsoft Visio to lay out shapes on the drawing page.
     *
     * @return the vertical block size, the area in which each of your shapes must fit on the drawing page when you use Microsoft Visio to lay out shapes on the drawing page.
     */
    public DoubleValue getBlockSizeX() {
        return this.m_BlockSizeX;
    }

    /**
     * Determines the amount of horizontal space between shapes on the drawing page when you use Microsoft Visio to lay out shapes on the drawing page.
     *
     * @return the amount of horizontal space between shapes on the drawing page when you use Microsoft Visio to lay out shapes on the drawing page.
     */
    public DoubleValue getBlockSizeY() {
        return this.m_BlockSizeY;
    }

    /**
     * Determines the amount of vertical space between shapes on the drawing page when you use Microsoft Visio to lay out shapes on the drawing page.
     *
     * @return the amount of vertical space between shapes on the drawing page when you use Microsoft Visio to lay out shapes on the drawing page.
     */
    public DoubleValue getAvenueSizeX() {
        return this.m_AvenueSizeX;
    }

    /**
     * Determines the amount of vertical space between shapes on the drawing page when you use Microsoft Visio to lay out shapes on the drawing page.
     *
     * @return the amount of vertical space between shapes on the drawing page when you use Microsoft Visio to lay out shapes on the drawing page.
     */
    public DoubleValue getAvenueSizeY() {
        return this.m_AvenueSizeY;
    }

    /**
     * Specifies the minimum horizontal clearance between dynamic connectors on the drawing page.
     *
     * @return the minimum horizontal clearance between dynamic connectors on the drawing page.
     */
    public DoubleValue getLineToLineX() {
        return this.m_LineToLineX;
    }

    /**
     * Specifies the minimum vertical clearance between dynamic connectors on the drawing page.
     *
     * @return the minimum vertical clearance between dynamic connectors on the drawing page.
     */
    public DoubleValue getLineToLineY() {
        return this.m_LineToLineY;
    }

    /**
     * Specifies the size of line jumps on horizontal segments of dynamic connectors on the page, as a percentage of the value of the LineToLineX element (which specifies the horizontal clearance between all connectors on the drawing page). The value of this element ranges from 0 to 10.
     *
     * @return the size of line jumps on horizontal segments of dynamic connectors on the page, as a percentage of the value of the LineToLineX element (which specifies the horizontal clearance between all connectors on the drawing page). The value of this element ranges from 0 to 10.
     */
    public DoubleValue getLineJumpFactorX() {
        return this.m_LineJumpFactorX;
    }

    /**
     * Specifies the size of line jumps on vertical segments of dynamic connectors on the page, as a percentage of the value of the LineToLineY element (which specifies the vertical clearance between all connectors on the drawing page). This element can contain a value from 0 to 10.
     *
     * @return the size of line jumps on vertical segments of dynamic connectors on the page, as a percentage of the value of the LineToLineY element (which specifies the vertical clearance between all connectors on the drawing page). This element can contain a value from 0 to 10.
     */
    public DoubleValue getLineJumpFactorY() {
        return this.m_LineJumpFactorY;
    }

    /**
     * Specifies which dynamic connectors to space apart if they route on top of each other.
     *
     * @return which dynamic connectors to space apart if they route on top of each other.
     */
    public LineAdjustFrom getLineAdjustFrom() {
        return this.m_LineAdjustFrom;
    }

    /**
     * Specifies which dynamic connectors to line up on top of one another if they route on top of each other.
     *
     * @return which dynamic connectors to line up on top of one another if they route on top of each other.
     */
    public LineAdjustTo getLineAdjustTo() {
        return this.m_LineAdjustTo;
    }

    /**
     * Specifies how placeable shapes flip and/or rotate on a page when shapes are laid out using the Lay Out Shapes command in Microsoft Visio. The following hexadecimal values are allowed.
     *
     * @return how placeable shapes flip and/or rotate on a page when shapes are laid out using the Lay Out Shapes command in Microsoft Visio. The following hexadecimal values are allowed.
     */
    public PlaceFlip getPlaceFlip() {
        return this.m_PlaceFlip;
    }

    /**
     * Specifies the default appearance for all connectors on a page.
     *
     * @return the default appearance for all connectors on a page.
     */
    public LineRouteExt getLineRouteExt() {
        return this.m_LineRouteExt;
    }

    /**
     * Indicates whether shapes on the page can be split automatically.
     *
     * @return shapes on the page can be split automatically.
     */
    public BoolValue getPageShapeSplit() {
        return this.m_PageShapeSplit;
    }

    // -------------------------------------------------------------------------
    // Nested class PageLayoutNode
    // -------------------------------------------------------------------------

    /**
     */
    static class PageLayoutNode extends Node {
        private PageLayout m_obj;

        /**
         */
        PageLayoutNode(PageLayout obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        PageLayoutNode(PageLayout obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return this.m_obj.isDefault();
        }
    }
}
