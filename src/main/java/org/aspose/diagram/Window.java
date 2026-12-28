package org.aspose.diagram;

/**
 * Represents an open window in a Microsoft Visio instance. This element contains information
 * necessary to exactly re-create a user interface window in the application workspace when the
 * DatadiagramML file is initially opened by Visio.
 */
public class Window {

    // Private fields
    private int m_Id = ShareConst.INT_DEFAULT;
    private int m_WindowType = WindowTypeValue.UNDEFINED;
    private int m_WindowState = WindowStateValue.UNDEFINED;
    private String m_Document = ShareConst.EMPTY;
    private int m_WindowLeft = ShareConst.INT_DEFAULT;
    private int m_WindowTop = ShareConst.INT_DEFAULT;
    private long m_WindowWidth = ShareConst.LONG_DEFAULT;
    private long m_WindowHeight = ShareConst.LONG_DEFAULT;
    private Master m_Master = null;
    private int m_ContainerType = ContainerTypeValue.UNDEFINED;
    private int m_Container = ShareConst.INT_DEFAULT;
    private int m_Sheet = ShareConst.INT_DEFAULT;
    private int m_ReadOnly = ShareConst.BOOL_DEFAULT;
    private int m_ParentWindow = ShareConst.INT_DEFAULT_;
    private Page m_Page = null;
    private double m_ViewScale = 0;
    private double m_ViewCenterX = 0;
    private double m_ViewCenterY = 0;

    private String m_StencilGroup = "0";
    private int m_StencilGroupPos = 0;
    private int m_ShowRulers = BOOL.FALSE;
    private int m_ShowGrid = BOOL.FALSE;
    private int m_ShowPageBreaks = BOOL.FALSE;
    private int m_ShowGuides = BOOL.FALSE;
    private int m_ShowConnectionPoints = BOOL.FALSE;
    private int m_GlueSettings = GlueSettingsValue.GLUE_IS_ENABLED;
    private int m_SnapSettings = SnapSettingsValue.SNAP_TO_NOTHING;
    private int m_SnapExtensions = SnapExtensionsValue.SNAP_TO_NOTHING;
    private FloatPointNumCollection m_SnapAngles = new FloatPointNumCollection();
    private int m_DynamicGridEnabled = BOOL.FALSE;
    private double m_TabSplitterPos = 0;
    private Node m_Node;

    // Public Constructors
    /**
     * Constructor.
     */
    public Window() {
        this(null);
    }

    Window(Node parent) {
        m_Node = new WindowNode(this, parent);
    }


    /**
     * Gets the underlying node.
     */
    Node getNode() {
        return m_Node;
    }

    /**
     * Gets the node name.
     */
    String getNodeName() {
        return WindowConst.WINDOW;
    }

    /**
     * Determines whether this instance is in its default state.
     */
    boolean isDefault() {
        return m_Id == ShareConst.INT_DEFAULT &&
               m_WindowType == WindowTypeValue.UNDEFINED &&
               m_WindowState == WindowStateValue.UNDEFINED &&
               m_Document.equals(ShareConst.EMPTY) &&
               m_WindowLeft == ShareConst.INT_DEFAULT &&
               m_WindowTop == ShareConst.INT_DEFAULT &&
               m_WindowWidth == ShareConst.LONG_DEFAULT &&
               m_WindowHeight == ShareConst.LONG_DEFAULT &&
               m_Master == null &&
               m_ContainerType == ContainerTypeValue.UNDEFINED &&
               m_Container == ShareConst.INT_DEFAULT &&
               m_Sheet == ShareConst.INT_DEFAULT &&
               m_ReadOnly == ShareConst.BOOL_DEFAULT &&
               m_ParentWindow == ShareConst.INT_DEFAULT_ &&
               m_Page == null &&
               Double.compare(m_ViewScale, ShareConst.DOUBLE_DEFAULT) == 0 &&
               Double.compare(m_ViewCenterX, ShareConst.DOUBLE_DEFAULT) == 0 &&
               Double.compare(m_ViewCenterY, ShareConst.DOUBLE_DEFAULT) == 0 &&
               m_StencilGroup.equals("0") &&
               m_StencilGroupPos == 0 &&
               m_ShowRulers == BOOL.FALSE &&
               m_ShowGrid == BOOL.FALSE &&
               m_ShowPageBreaks == BOOL.FALSE &&
               m_ShowGuides == BOOL.FALSE &&
               m_ShowConnectionPoints == BOOL.FALSE &&
               m_GlueSettings == GlueSettingsValue.GLUE_IS_ENABLED &&
               m_SnapSettings == SnapSettingsValue.SNAP_TO_NOTHING &&
               m_SnapExtensions == SnapExtensionsValue.SNAP_TO_NOTHING &&
               m_SnapAngles.isDefault() &&
               m_DynamicGridEnabled == BOOL.FALSE &&
               Double.compare(m_TabSplitterPos, 0) == 0;
    }


    /**
     * Specifies the group of merged stencil windows of which the window is a member. This attribute is relevant only for Window elements whose WindowType attribute is Stencil, and only if the stencil window is part of a merged group of stencil windows. All stencil windows that are part of the same merged group have the same StencilGroup element value.
     *
     * @return the group of merged stencil windows of which the window is a member. This attribute is relevant only for Window elements whose WindowType attribute is Stencil, and only if the stencil window is part of a merged group of stencil windows. All stencil windows that are part of the same merged group have the same StencilGroup element value.
     */
    public String getStencilGroup() {
        return m_StencilGroup;
    }

    /**
     * Sets the group of merged stencil windows of which the window is a member. This attribute is relevant only for Window elements whose WindowType attribute is Stencil, and only if the stencil window is part of a merged group of stencil windows. All stencil windows that are part of the same merged group have the same StencilGroup element value.
     *
     * @param value the new group of merged stencil windows of which the window is a member. This attribute is relevant only for Window elements whose WindowType attribute is Stencil, and only if the stencil window is part of a merged group of stencil windows. All stencil windows that are part of the same merged group have the same StencilGroup element value.
     */
    public void setStencilGroup(String value) {
        m_StencilGroup = value;
    }

    /**
     * Contains an integer that specifies the relative position of a stencil within a group in a window.
     *
     * @return an integer that specifies the relative position of a stencil within a group in a window.
     */
    public int getStencilGroupPos() {
        return m_StencilGroupPos;
    }

    /**
     * Sets an integer that specifies the relative position of a stencil within a group in a window.
     *
     * @param value the new integer that specifies the relative position of a stencil within a group in a window.
     */
    public void setStencilGroupPos(int value) {
        m_StencilGroupPos = value;
    }

    /**
     * Specifies whether rulers are shown in the drawing window.
     *
     * @return rulers are shown in the drawing window.
     */
    public int getShowRulers() {
        return m_ShowRulers;
    }

    /**
     * Sets whether rulers are shown in the drawing window.
     *
     * @param value the new show rulers.
     */
    public void setShowRulers(int value) {
        m_ShowRulers = value;
    }

    /**
     * Specifies whether a grid is shown in the drawing window.
     *
     * @return a grid is shown in the drawing window.
     */
    public int getShowGrid() {
        return m_ShowGrid;
    }

    /**
     * Sets whether a grid is shown in the drawing window.
     *
     * @param value the new grid is shown in the drawing window.
     */
    public void setShowGrid(int value) {
        m_ShowGrid = value;
    }

    /**
     * Specifies whether page breaks are shown in a window.
     *
     * @return page breaks are shown in a window.
     */
    public int getShowPageBreaks() {
        return m_ShowPageBreaks;
    }

    /**
     * Sets whether page breaks are shown in a window.
     *
     * @param value the new show page breaks.
     */
    public void setShowPageBreaks(int value) {
        m_ShowPageBreaks = value;
    }

    /**
     * Specifies whether guides are shown in the drawing window.
     *
     * @return guides are shown in the drawing window.
     */
    public int getShowGuides() {
        return m_ShowGuides;
    }

    /**
     * Sets whether guides are shown in the drawing window.
     *
     * @param value the new show guides.
     */
    public void setShowGuides(int value) {
        m_ShowGuides = value;
    }

    /**
     * Specifies whether connection points are shown in a window.
     *
     * @return connection points are shown in a window.
     */
    public int getShowConnectionPoints() {
        return m_ShowConnectionPoints;
    }

    /**
     * Sets whether connection points are shown in a window.
     *
     * @param value the new show connection points.
     */
    public void setShowConnectionPoints(int value) {
        m_ShowConnectionPoints = value;
    }

    /**
     * Specifies the objects that shapes glue to when glue is enabled in the document.
     *
     * @return the objects that shapes glue to when glue is enabled in the document.
     */
    public int getGlueSettings() {
        return m_GlueSettings;
    }

    /**
     * Sets the objects that shapes glue to when glue is enabled in the document.
     *
     * @param value the new objects that shapes glue to when glue is enabled in the document.
     */
    public void setGlueSettings(int value) {
        m_GlueSettings = value;
    }

    /**
     * Specifies the objects that shapes snap to when snap is active in the window. The value may be a sum of the values in the following table.
     *
     * @return the objects that shapes snap to when snap is active in the window. The value may be a sum of the values in the following table.
     */
    public int getSnapSettings() {
        return m_SnapSettings;
    }

    /**
     * Sets the objects that shapes snap to when snap is active in the window. The value may be a sum of the values in the following table.
     *
     * @param value the new objects that shapes snap to when snap is active in the window. The value may be a sum of the values in the following table.
     */
    public void setSnapSettings(int value) {
        m_SnapSettings = value;
    }

    /**
     * Specifies whether a specific snap extension setting is enabled or disabled for the active window. The value can be a sum of the values in the following table.
     *
     * @return a specific snap extension setting is enabled or disabled for the active window. The value can be a sum of the values in the following table.
     */
    public int getSnapExtensions() {
        return m_SnapExtensions;
    }

    /**
     * Sets whether a specific snap extension setting is enabled or disabled for the active window. The value can be a sum of the values in the following table.
     *
     * @param value the new specific snap extension setting is enabled or disabled for the active window. The value can be a sum of the values in the following table.
     */
    public void setSnapExtensions(int value) {
        m_SnapExtensions = value;
    }

    /**
     * Contains a collection of SnapAngle elements.
     *
     * @return a collection of SnapAngle elements.
     */
    public FloatPointNumCollection getSnapAngles() {
        return m_SnapAngles;
    }

    /**
     * Specifies whether the dynamic grid feature is enabled for a document or window.
     *
     * @return the dynamic grid feature is enabled for a document or window.
     */
    public int getDynamicGridEnabled() {
        return m_DynamicGridEnabled;
    }

    /**
     * Sets whether the dynamic grid feature is enabled for a document or window.
     *
     * @param value the new dynamic grid feature is enabled for a document or window.
     */
    public void setDynamicGridEnabled(int value) {
        m_DynamicGridEnabled = value;
    }

    /**
     * Specifies the width of the page tab control of a drawing window (as a fraction of the total width of the drawing window).
     *
     * @return the width of the page tab control of a drawing window (as a fraction of the total width of the drawing window).
     */
    public double getTabSplitterPos() {
        return m_TabSplitterPos;
    }

    /**
     * Sets the width of the page tab control of a drawing window (as a fraction of the total width of the drawing window).
     *
     * @param value the new width of the page tab control of a drawing window (as a fraction of the total width of the drawing window).
     */
    public void setTabSplitterPos(double value) {
        m_TabSplitterPos = value;
    }

    /**
     * The unique ID of the element within its parent element.
     *
     * @return the unique ID of the element within its parent element.
     */
    public int getID() {
        return m_Id;
    }

    /**
     * Sets the unique ID of the element within its parent element.
     *
     * @param value the new unique ID of the element within its parent element.
     */
    public void setID(int value) {
        m_Id = value;
    }

    /**
     * An enumerated value that may be one of the following: Drawing, Sheet, Stencil, or Icon.A Window element of WindowType='Stencil' must appear after its parent drawing window (WindowType='Drawing') and before any other drawing window elements.
     *
     * @return an enumerated value that may be one of the following: Drawing, Sheet, Stencil, or Icon.A Window element of WindowType='Stencil' must appear after its parent drawing window (WindowType='Drawing') and before any other drawing window elements.
     */
    public int getWindowType() {
        return m_WindowType;
    }

    /**
     * Sets the enumerated value that may be one of the following: Drawing, Sheet, Stencil, or Icon.A Window element of WindowType='Stencil' must appear after its parent drawing window (WindowType='Drawing') and before any other drawing window elements.
     *
     * @param value the new enumerated value that may be one of the following: Drawing, Sheet, Stencil, or Icon.A Window element of WindowType='Stencil' must appear after its parent drawing window (WindowType='Drawing') and before any other drawing window elements.
     */
    public void setWindowType(int value) {
        m_WindowType = value;
    }

    /**
     * This attribute can be a sum of the following values.
     *
     * @return this attribute can be a sum of the following values.
     */
    public int getWindowState() {
        return m_WindowState;
    }

    /**
     * Sets the window state.
     *
     * @param value the new window state.
     */
    public void setWindowState(int value) {
        m_WindowState = value;
    }

    /**
     * File path of the document displayed in this window. This attribute is relevant for windows whose WindowType is specified as Stencil.
     *
     * @return file path of the document displayed in this window. This attribute is relevant for windows whose WindowType is specified as Stencil.
     */
    public String getDocument() {
        return m_Document;
    }

    /**
     * Sets the document.
     *
     * @param value the new document.
     */
    public void setDocument(String value) {
        m_Document = value;
    }

    /**
     * Left coordinate of the window rectangle.
     *
     * @return left coordinate of the window rectangle.
     */
    public int getWindowLeft() {
        return m_WindowLeft;
    }

    /**
     * Sets the window left.
     *
     * @param value the new window left.
     */
    public void setWindowLeft(int value) {
        m_WindowLeft = value;
    }

    /**
     * Top coordinate of the window rectangle.
     *
     * @return top coordinate of the window rectangle.
     */
    public int getWindowTop() {
        return m_WindowTop;
    }

    /**
     * Sets the window top.
     *
     * @param value the new window top.
     */
    public void setWindowTop(int value) {
        m_WindowTop = value;
    }

    /**
     * Width of the window rectangle.
     *
     * @return width of the window rectangle.
     */
    public long getWindowWidth() {
        return m_WindowWidth;
    }

    /**
     * Sets the window width.
     *
     * @param value the new window width.
     */
    public void setWindowWidth(long value) {
        m_WindowWidth = value;
    }

    /**
     * Height of the window rectangle.
     *
     * @return height of the window rectangle.
     */
    public long getWindowHeight() {
        return m_WindowHeight;
    }

    /**
     * Sets the window height.
     *
     * @param value the new window height.
     */
    public void setWindowHeight(long value) {
        m_WindowHeight = value;
    }

    /**
     * Master ID if this window is displaying a master.
     *
     * @return master ID if this window is displaying a master.
     */
    public Master getMaster() {
        return m_Master;
    }

    /**
     * Sets the master.
     *
     * @param value the new master.
     */
    public void setMaster(Master value) {
        m_Master = value;
    }

    /**
     * May be one of the following values: Document, Page, or Master. Only relevant when WindowType is specified as Drawing or Sheet.
     *
     * @return may be one of the following values: Document, Page, or Master. Only relevant when WindowType is specified as Drawing or Sheet.
     */
    public int getContainerType() {
        return m_ContainerType;
    }

    /**
     * Sets the container type.
     *
     * @param value the new container type.
     */
    public void setContainerType(int value) {
        m_ContainerType = value;
    }

    /**
     * ID of container: Page, Sheet, or Master. Only relevant and necessary if ContainerType is specified.
     *
     * @return ID of container: Page, Sheet, or Master. Only relevant and necessary if ContainerType is specified.
     */
    public int getContainer() {
        return m_Container;
    }

    /**
     * Sets the container.
     *
     * @param value the new container.
     */
    public void setContainer(int value) {
        m_Container = value;
    }

    /**
     * ID of sheet in container. Relevant only when Container is specified as Sheet.
     *
     * @return ID of sheet in container. Relevant only when Container is specified as Sheet.
     */
    public int getSheet() {
        return m_Sheet;
    }

    /**
     * Sets the sheet.
     *
     * @param value the new sheet.
     */
    public void setSheet(int value) {
        m_Sheet = value;
    }

    /**
     * Read-only flag if this stencil is not a document stencil.
     *
     * @return read-only flag if this stencil is not a document stencil.
     */
    public int getReadOnly() {
        return m_ReadOnly;
    }

    /**
     * Sets the read only.
     *
     * @param value the new read only.
     */
    public void setReadOnly(int value) {
        m_ReadOnly = value;
    }

    /**
     * ID of window in which this stencil window is contained. Relevant only when WindowType is specified as Stencil.
     *
     * @return ID of window in which this stencil window is contained. Relevant only when WindowType is specified as Stencil.
     */
    public int getParentWindow() {
        return m_ParentWindow;
    }

    /**
     * Sets the parent window.
     *
     * @param value the new parent window.
     */
    public void setParentWindow(int value) {
        m_ParentWindow = value;
    }

    /**
     * Page ID if this window is displaying a page. Relevant only when WindowType is specified as Drawing and ContainerType is specified as Page.
     *
     * @return page ID if this window is displaying a page. Relevant only when WindowType is specified as Drawing and ContainerType is specified as Page.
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

    /**
     * Optional double.
     *
     * @return optional double.
     */
    public double getViewScale() {
        return m_ViewScale;
    }

    /**
     * Sets the view scale.
     *
     * @param value the new view scale.
     */
    public void setViewScale(double value) {
        m_ViewScale = value;
    }

    /**
     * Optional double.
     *
     * @return optional double.
     */
    public double getViewCenterX() {
        return m_ViewCenterX;
    }

    /**
     * Sets the view center x.
     *
     * @param value the new view center x.
     */
    public void setViewCenterX(double value) {
        m_ViewCenterX = value;
    }

    /**
     * Optional double.
     *
     * @return optional double.
     */
    public double getViewCenterY() {
        return m_ViewCenterY;
    }

    /**
     * Sets the view center y.
     *
     * @param value the new view center y.
     */
    public void setViewCenterY(double value) {
        m_ViewCenterY = value;
    }

    static class WindowNode extends Node {
        private Window m_obj;

        WindowNode(Window obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        WindowNode(Window obj) {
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
