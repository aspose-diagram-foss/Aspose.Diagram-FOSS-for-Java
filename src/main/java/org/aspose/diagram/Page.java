package org.aspose.diagram;

import java.util.ArrayList;
import java.util.Date;

/**
 * Contains elements that define a page in the document.
 */
public class Page implements IPage {

    // Private fields
    private int m_Id = ShareConst.INT_DEFAULT;

    private int m_IdIndex = Integer.MAX_VALUE;
    private String m_Name = ShareConst.EMPTY;
    private String m_NameU = ShareConst.EMPTY;
    private int m_Background = ShareConst.BOOL_DEFAULT;
    private Page m_BackPage = null;
    private int m_BackPageID = ShareConst.INT_DEFAULT_;
    private double m_ViewScale = ShareConst.DOUBLE_DEFAULT;
    private double m_ViewCenterX = ShareConst.DOUBLE_DEFAULT;
    private double m_ViewCenterY = ShareConst.DOUBLE_DEFAULT;
    private int m_ReviewerID = ShareConst.INT_DEFAULT_;
    private Page m_AssociatedPage = null;
    private int m_AssociatedPageID = ShareConst.INT_DEFAULT_;
    private Diagram m_Diagram;
    private PageSheet m_PageSheet;
    private ShapeCollection m_Shapes;
    private ConnectCollection m_Connects;
    private Node m_Node;
    private PageCollection m_pages;
    private String m_relId = null;
    private Theme m_theme = null;
    private long m_ticks = new Date().getTime() * 10000L;
    private boolean m_splitMultiPages = false;
    private boolean m_print = false;
    private int m_splitXPageIndex = ShareConst.INT_DEFAULT_;
    private int m_splitYPageIndex = ShareConst.INT_DEFAULT_;
    private int m_printIndex = ShareConst.INT_DEFAULT_;
    private int m_printCount = ShareConst.INT_DEFAULT_;
    private int m_xscale = ShareConst.INT_DEFAULT_;
    private int m_yscale = ShareConst.INT_DEFAULT_;

    static final int CHANGE_FLAG_PAGE = 0x01;
    static final int CHANGE_FLAG_SHAPES = 0x02;
    static final int CHANGE_FLAG_PROTECT = 0x04;
    static final int CHANGE_FLAG_SHAPE = 0x08;
    static final int CHANGE_FLAG_HYPERLINK = 0x80;

    private int m_ChangedFlags = 0x00;

    // MARK CHANGED
    void markChanged(int feature) {
        m_ChangedFlags |= feature;
    }

    boolean isChanged() {
        if (m_ChangedFlags != 0) {
            return true;
        }
        if (this.getShapes().isChanged()) {
            return true;
        }
        return false;
    }

    void clearChanged() {
        m_ChangedFlags = 0;
        this.getShapes().clearChanged();
    }

    // PUBLIC CONSTRUCTORS
    public Page() {
        this(null);
    }

    public Page(int ID) {
        this(null);
        m_Id = ID;
    }

    Page(Node parent) {
        m_Node = new PageNode(this, parent);
        init();
    }

    // PUBLIC PROPERTIES
    Node getNode() {
        return m_Node;
    }

    void setInternalDiagram(Diagram d) {
        m_Diagram = d;
    }

    String getNodeName() {
        return PageConst.PAGE;
    }

    boolean isDefault() {
        return m_Id == ShareConst.INT_DEFAULT &&
               m_Name.equals(ShareConst.EMPTY) &&
               m_NameU.equals(ShareConst.EMPTY) &&
               m_Background == ShareConst.BOOL_DEFAULT &&
               m_BackPage == null &&
               m_ViewScale == ShareConst.DOUBLE_DEFAULT &&
               m_ViewCenterX == ShareConst.DOUBLE_DEFAULT &&
               m_ViewCenterY == ShareConst.DOUBLE_DEFAULT &&
               m_ReviewerID == ShareConst.INT_DEFAULT_ &&
               m_AssociatedPage == null;
    }

    boolean isSplitMultiPages() {
        return this.m_splitMultiPages;
    }

    void setSplitMultiPages(boolean value) {
        this.m_splitMultiPages = value;
    }

    boolean isPrintGrid() {
        return this.m_print;
    }

    void setPrintGrid(boolean value) {
        this.m_print = value;
    }

    int getSplitXPageIndex() {
        return this.m_splitXPageIndex;
    }

    void setSplitXPageIndex(int value) {
        this.m_splitXPageIndex = value;
    }

    int getSplitYPageIndex() {
        return this.m_splitYPageIndex;
    }

    void setSplitYPageIndex(int value) {
        this.m_splitYPageIndex = value;
    }

    int getPrintIndex() {
        return this.m_printIndex;
    }

    void setPrintIndex(int value) {
        this.m_printIndex = value;
    }

    int getPrintCount() {
        return this.m_printCount;
    }

    void setPrintCount(int value) {
        this.m_printCount = value;
    }

    int getYScale() {
        return this.m_yscale;
    }

    void setYScale(int value) {
        this.m_yscale = value;
    }

    int getXScale() {
        return this.m_xscale;
    }

    void setXScale(int value) {
        this.m_xscale = value;
    }

    /**
     * Page collection.
     *
     * @return page collection.
     */
    public PageCollection getPages() {
        return this.m_pages;
    }

    /**
     * Sets the pages.
     *
     * @param value the new pages.
     */
    public void setPages(PageCollection value) {
        m_pages = value;
    }

    /**
     * Shape collection.
     *
     * @return shape collection.
     */
    public ShapeCollection getShapes() {
        return m_Shapes;
    }

    /**
     * Contains elements that define the page sheet for a Page or Master element.
     *
     * @return elements that define the page sheet for a Page or Master element.
     */
    public PageSheet getPageSheet() {
        return m_PageSheet;
    }

    /**
     * Contains a Connect element for each connection between two shapes in a drawing.
     *
     * @return a Connect element for each connection between two shapes in a drawing.
     */
    public ConnectCollection getConnects() {
        return m_Connects;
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
     * A flag indicating if the page is a background page.
     *
     * @return a flag indicating if the page is a background page.
     */
    public int getBackground() {
        return m_Background;
    }

    /**
     * Sets the flag indicating if the page is a background page.
     *
     * @param value the new flag indicating if the page is a background page.
     */
    public void setBackground(int value) {
        m_Background = value;
    }

    /**
     * The page's background page.
     *
     * @return the page's background page.
     */
    public Page getBackPage() {
        if (getBackPageID() != ShareConst.INT_DEFAULT_) {
            return this.getDiagram().getPages().getPage(getBackPageID());
        }
        return m_BackPage;
    }

    /**
     * Sets the page's background page.
     *
     * @param value the new page's background page.
     */
    public void setBackPage(Page value) {
        m_BackPage = value;
        if (m_BackPage != null) {
            m_BackPageID = m_BackPage.getID();
        }
    }

    int getBackPageID() {
        return m_BackPageID;
    }

    void setBackPageID(int value) {
        m_BackPageID = value;
    }

    /**
     * The default magnification factor to use when a new view (window) of the page is opened. For example, 1 = 100%; 1.5 = 150%, and so on.
     *
     * @return the default magnification factor to use when a new view (window) of the page is opened. For example, 1 = 100%; 1.5 = 150%, and so on.
     */
    public double getViewScale() {
        return m_ViewScale;
    }

    /**
     * Sets the default magnification factor to use when a new view (window) of the page is opened. For example, 1 = 100%; 1.5 = 150%, and so on.
     *
     * @param value the new default magnification factor to use when a new view (window) of the page is opened. For example, 1 = 100%; 1.5 = 150%, and so on.
     */
    public void setViewScale(double value) {
        m_ViewScale = value;
    }

    /**
     * ViewCenterX and ViewCenterY specify a center point on a page that a new view (window) assumes when it is opened initially.
     *
     * @return viewCenterX and ViewCenterY specify a center point on a page that a new view (window) assumes when it is opened initially.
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
     * ViewCenterX and ViewCenterY specify a center point on a page that a new view (window) assumes when it is opened initially.
     *
     * @return viewCenterX and ViewCenterY specify a center point on a page that a new view (window) assumes when it is opened initially.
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

    /**
     * The ID of the reviewer associated with the markup overlay.
     *
     * @return the ID of the reviewer associated with the markup overlay.
     */
    public int getReviewerID() {
        return m_ReviewerID;
    }

    /**
     * Sets the ID of the reviewer associated with the markup overlay.
     *
     * @param value the new ID of the reviewer associated with the markup overlay.
     */
    public void setReviewerID(int value) {
        m_ReviewerID = value;
    }

    /**
     * The ID of the original drawing page that was marked up on separate markup overlays by reviewers of the drawing.
     *
     * @return the ID of the original drawing page that was marked up on separate markup overlays by reviewers of the drawing.
     */
    public Page getAssociatedPage() {
        return m_AssociatedPage;
    }

    /**
     * Sets the ID of the original drawing page that was marked up on separate markup overlays by reviewers of the drawing.
     *
     * @param value the new ID of the original drawing page that was marked up on separate markup overlays by reviewers of the drawing.
     */
    public void setAssociatedPage(Page value) {
        m_AssociatedPage = value;
    }

    /**
     * Sets the preset theme.
     *
     * @param value the new preset theme.
     * @throws Exception if the theme cannot be applied.
     */
    public void setPresetTheme(int value) throws Exception {
        this.markChanged(Page.CHANGE_FLAG_PAGE);
        this.getDiagram().getThemes().confirmThemeImported(value);
        Theme.setPresetTheme(this.getPageSheet().getThemeProps(), value);
    }

    /**
     * Sets the preset theme variant.
     *
     * @param value the new preset theme variant.
     */
    public void setPresetThemeVariant(int value) {
        Theme.setPresetThemeVariant(this.getPageSheet().getThemeProps(), value);
    }

    /**
     * Sets the preset theme quick style.
     *
     * @param value the new preset theme quick style.
     */
    public void setPresetThemeQuickStyle(int value) {
        Theme.setPresetThemeQuickStyle(this.getPageSheet().getThemeProps(), value);
    }

    String getRelId() {
        return m_relId;
    }

    void setRelId(String value) {
        m_relId = value;
    }

    Theme getTheme() {
        return m_theme;
    }

    void setTheme(Theme value) {
        m_theme = value;
    }

    int getIndex() {
        PageCollection pages = this.getDiagram().getPages();
        for (int i = 0; i < pages.getCount(); i++) {
            Page p = pages.get(i);
            if (p == this)
                return i;
        }
        return -1;
    }

    // PUBLIC METHODS
    public void copy(Page source) {
        m_PageSheet = new PageSheet(getNode());
        m_PageSheet.copy(source.m_PageSheet);
        this.setName(source.getName());
        this.setNameU(source.getNameU());
        this.m_Shapes = new ShapeCollection(getNode());
        for (Shape shape : source.getShapes()) {
            Shape newShape = new Shape(this.getShapes().getNode());
            newShape.setPage(this);
            newShape.copy(shape);
            this.getShapes().add(newShape);
        }
        if (source.m_BackPage != null) {
            m_BackPage = new Page();
            this.m_BackPage.copy(source.m_BackPage);
            this.m_BackPage.setID(source.m_BackPage.getID());
            this.m_BackPageID = source.m_BackPage.getID();
        }
        this.m_Connects = new ConnectCollection(getNode());
        for (Connect conn : source.getConnects()) {
            Connect newConn = new Connect();
            newConn = (Connect) conn.clone();
            this.m_Connects.add(newConn);
        }
    }

    public void dispose() {
        m_BackPage = null;
        m_AssociatedPage = null;
        m_PageSheet = null;
        if (m_Shapes != null) {
            m_Shapes.dispose();
        }
        m_Shapes = null;
        m_Connects = null;

        m_pages = null;
        m_theme = null;

    }

    public void applyStyle(int textStyle, int lineStyle, int fillStyle) {
        this.markChanged(Page.CHANGE_FLAG_PAGE);
        if (this.getDiagram() != null) {
            for (Shape shape : this.getShapes()) {
                if (lineStyle != -1) {
                    shape.setLineStyle(this.m_Diagram.getStyleSheets().getStyleSheet(lineStyle));
                }

                if (textStyle != -1) {
                    shape.setTextStyle(this.m_Diagram.getStyleSheets().getStyleSheet(textStyle));
                }

                if (fillStyle != -1) {
                    shape.setFillStyle(this.m_Diagram.getStyleSheets().getStyleSheet(fillStyle));
                }
            }
        }
    }

    public void moveTo(int index) {
        this.setPages(this.getDiagram().getPages());
        this.getPages().remove(this);
        this.getPages().insert(index, this);
    }

    public long addShape(double pinX, double pinY, String masterName, boolean isCalculate) {
        return this.addShape(pinX, pinY, ShareConst.DOUBLE_DEFAULT,
                ShareConst.DOUBLE_DEFAULT, masterName, isCalculate);
    }

    public long addShape(double pinX, double pinY,
                          double width, double height, String masterName, boolean isCalculate) {
        Shape newShape = new Shape();
        Shape masterShape = null;
        Master master = this.getMaster(masterName);
        if (!(master.getShapes().getCount() > 10 && master.getShapes().get(0).getType() == TypeValue.SHAPE)) {
            masterShape = master.getShapes().get(0);
            newShape.setXForm((XForm) masterShape.getXForm().clone());
        } else {
            newShape.getXForm().getWidth().setValue(master.getPageSheet().getPageProps().getPageWidth().getValue());
            newShape.getXForm().getHeight().setValue(master.getPageSheet().getPageProps().getPageHeight().getValue());
        }
        FormulasHelper.setInheritedFormulas(newShape.getXForm());

        if (pinX != ShareConst.DOUBLE_DEFAULT) {
            newShape.getXForm().getPinX().setValue(pinX);

            if (masterShape == null || (masterShape.getXForm().getPinX().getUfe().isDefault()
                    || FormulasParser.isSimpleFormula(masterShape.getXForm().getPinX().getUfe().getF()))) {
                FormulasHelper.setEmptyFormulas(newShape.getXForm().getPinX());
            }
        }
        if (pinY != ShareConst.DOUBLE_DEFAULT) {
            newShape.getXForm().getPinY().setValue(pinY);
            if (masterShape == null || (masterShape.getXForm().getPinY().getUfe().isDefault()
                    || FormulasParser.isSimpleFormula(masterShape.getXForm().getPinX().getUfe().getF()))) {
                FormulasHelper.setEmptyFormulas(newShape.getXForm().getPinY());
            }
        }
        if (width != ShareConst.DOUBLE_DEFAULT) {
            newShape.getXForm().getWidth().setValue(width);
            FormulasHelper.setEmptyFormulas(newShape.getXForm().getWidth());
        }
        if (height != ShareConst.DOUBLE_DEFAULT) {
            newShape.getXForm().getHeight().setValue(height);
            FormulasHelper.setEmptyFormulas(newShape.getXForm().getHeight());
        }
        newShape.setPage(this);
        return this.addShape(newShape, masterName, isCalculate);
    }

    public long addShape(double pinX, double pinY, String masterName) {
        return this.addShape(pinX, pinY, ShareConst.DOUBLE_DEFAULT,
                ShareConst.DOUBLE_DEFAULT, masterName);
    }

    public long addShape(double pinX, double pinY,
                         double width, double height, String masterName) {
        Shape newShape = new Shape();
        Shape masterShape = null;
        Master master = this.getMaster(masterName);
        if (!(master.getShapes().getCount() > 10 && master.getShapes().get(0).getType() == TypeValue.SHAPE)) {
            masterShape = master.getShapes().get(0);
            newShape.setXForm((XForm) masterShape.getXForm().clone());
        } else {
            newShape.getXForm().getWidth().setValue(master.getPageSheet().getPageProps().getPageWidth().getValue());
            newShape.getXForm().getHeight().setValue(master.getPageSheet().getPageProps().getPageHeight().getValue());
        }
        FormulasHelper.setInheritedFormulas(newShape.getXForm());
        if (pinX != ShareConst.DOUBLE_DEFAULT) {
            newShape.getXForm().getPinX().setValue(pinX);

            if (masterShape == null || (masterShape.getXForm().getPinX().getUfe().isDefault()
                    || FormulasParser.isSimpleFormula(masterShape.getXForm().getPinX().getUfe().getF()))) {
                FormulasHelper.setEmptyFormulas(newShape.getXForm().getPinX());
            }
        }
        if (pinY != ShareConst.DOUBLE_DEFAULT) {
            newShape.getXForm().getPinY().setValue(pinY);
            if (masterShape == null || (masterShape.getXForm().getPinY().getUfe().isDefault()
                    || FormulasParser.isSimpleFormula(masterShape.getXForm().getPinX().getUfe().getF()))) {
                FormulasHelper.setEmptyFormulas(newShape.getXForm().getPinY());
            }
        }
        if (width != ShareConst.DOUBLE_DEFAULT) {
            newShape.getXForm().getWidth().setValue(width);
            FormulasHelper.setEmptyFormulas(newShape.getXForm().getWidth());
        }
        if (height != ShareConst.DOUBLE_DEFAULT) {
            newShape.getXForm().getHeight().setValue(height);
            FormulasHelper.setEmptyFormulas(newShape.getXForm().getHeight());
        }
        newShape.setPage(this);
        return this.addShape(newShape, masterName);
    }

    public long addShape(Shape newShape, String masterName) {
        if (newShape == null)
            Except.diagramException(Resource.getString("shapenullerr"));
        Master master = this.getMaster(masterName);
        return this.addShape(newShape, master, true);
    }

    long addShape(Shape newShape, String masterName, boolean isCalculate) {
        if (newShape == null)
            Except.diagramException(Resource.getString("shapenullerr"));
        Master master = this.getMaster(masterName);
        return this.addShape(newShape, master, isCalculate);
    }

    private long addShape(Shape newShape, Master master, boolean isCalculate) {
        this.markChanged(Page.CHANGE_FLAG_PAGE);

        newShape.setDiagram(this.getDiagram());
        newShape.setMaster(master);

        VariablesKeeper variables = null;
        if (!(master.getShapes().getCount() > 10 && master.getShapes().get(0).getType() == TypeValue.SHAPE)) {
            newShape.setMasterShape(master.getShapes().get(0));
            newShape.setType(master.getShapes().get(0).getType());
        }
        newShape.setID(this.getNextShapeId());
        if (master.getPageSheet().getLayers().getCount() > 0) {
            for (Layer l : master.getPageSheet().getLayers()) {
                Layer layer = new Layer(this.getPageSheet().getNode());
                layer.copy(l);
                this.getPageSheet().getLayers().add(layer);
            }
        }
        if (newShape.getNameU().length() == 0) {
            if (this.getShapes().getShapeIncludingChild(master.getNameU()) == null) {
                newShape.setNameU(master.getNameU());
            } else {
                newShape.setNameU(String.format("%s.%d", master.getNameU(), newShape.getID()));
            }
        } else {
            if (this.getShapes().getShapeIncludingChild(newShape.getNameU()) != null) {
                newShape.setNameU(String.format("%s.%d", newShape.getNameU(), newShape.getID()));
            }
            if (this.getShapes().getShapeIncludingChild(newShape.getName()) != null) {
                newShape.setName(String.format("%s.%d", newShape.getName(), newShape.getID()));
            }
        }

        this.createShapeXFormIfNeed(newShape);

        if (newShape.getXForm1D().isDefault()) {
            if (newShape.getMasterShape() != null && newShape.getMasterShape().isOneD()) {
                if (newShape.getXForm().getAngle().getValue() == 0) {
                    newShape.getXForm1D().getBeginX().setValue(newShape.getXForm().getPinX().getValue() - newShape.getXForm().getWidth().getValue() / 2);
                    newShape.getXForm1D().getBeginY().setValue(newShape.getXForm().getPinY().getValue());
                    newShape.getXForm1D().getEndX().setValue(newShape.getXForm().getPinX().getValue() + newShape.getXForm().getWidth().getValue() / 2);
                    newShape.getXForm1D().getEndY().setValue(newShape.getXForm().getPinY().getValue());
                    FormulasHelper.setEmptyFormulas(newShape.getXForm1D());
                } else {
                    newShape.getXForm1D().getBeginX().setValue(newShape.getXForm().getPinX().getValue());
                    newShape.getXForm1D().getBeginY().setValue(newShape.getXForm().getPinY().getValue() + newShape.getXForm().getWidth().getValue() / 2);
                    newShape.getXForm1D().getEndX().setValue(newShape.getXForm().getPinX().getValue() + newShape.getXForm().getHeight().getValue() / 2);
                    newShape.getXForm1D().getEndY().setValue(newShape.getXForm().getPinY().getValue() - newShape.getXForm().getLocPinX().getValue());
                    FormulasHelper.setEmptyFormulas(newShape.getXForm1D());
                }
            } else {
                if (newShape.getMasterShape() != null && master.getShapes() != null && master.getShapes().get(0).getXForm1D() != null && !master.getShapes().get(0).getXForm1D().isDefault()) {
                    newShape.setXForm1D((XForm1D) master.getShapes().get(0).getXForm1D().clone());
                    FormulasHelper.setInheritedFormulas(newShape.getXForm1D());
                }
                if (newShape.getMasterShape() != null && master.getShapes() != null && master.getShapes().get(0).getType() == TypeValue.SHAPE && master.getShapes().get(0).getXForm() != null && master.getShapes().get(0).getXForm().getWidth().getUfe().isDefault()) {
                    FormulasHelper.setEmptyFormulas(newShape.getXForm());
                }
                if (master.getShapes() != null) {
                    newShape.getXForm().getLocPinX().getUfe().setF(master.getShapes().get(0).getXForm().getLocPinX().getUfe().getF());
                    newShape.getXForm().getLocPinY().getUfe().setF(master.getShapes().get(0).getXForm().getLocPinY().getUfe().getF());
                }
            }
        }
        this.getShapes().add(newShape);
        this.createShapeControls(newShape.getControls(), master.getShapes().get(0).getControls());
        if (isCalculate) {
            variables = new VariablesKeeper(newShape);
            new ShapeManipulationHelper(newShape).recalculateControls(newShape, variables);

            if (master.getShapes().getCount() == 1 &&
                    ((newShape.getXForm().getWidth().getValue() != master.getShapes().get(0).getXForm().getWidth().getValue()) ||
                            (newShape.getXForm().getHeight().getValue() != master.getShapes().get(0).getXForm().getHeight().getValue()))) {
                GeomsHelper.setShapePositionF(newShape, variables);
                variables.addShapeRecords(newShape);
                GeomsHelper.createShapeGeomsF(newShape, variables, false);
            }
            GeomsHelper.createShapeConnectionsF(newShape, variables);
        }
        this.createShapeScratchs(newShape.getScratchs(), master.getShapes().get(0).getScratchs());

        if ((getPageSheet().getPageLayout().getResizePage().getValue() == BOOL.TRUE
                || !(getPageSheet().getPageProps().getDrawingResizeType().getValue() == DrawingResizeTypeValue.NOT_AUTOMATICALLY
                && getPageSheet().getPageProps().getDrawingSizeType().getValue() == DrawingSizeTypeValue.STANDARD))
                && (newShape.getXForm().getWidth().getValue() > this.getPageSheet().getPageProps().getPageWidth().getValue()
                || newShape.getXForm().getHeight().getValue() > this.getPageSheet().getPageProps().getPageHeight().getValue())) {
            if (newShape.getXForm().getWidth().getValue() > this.getPageSheet().getPageProps().getPageWidth().getValue() * 2
                    || newShape.getXForm().getHeight().getValue() > this.getPageSheet().getPageProps().getPageHeight().getValue() * 2) {
                this.getPageSheet().getPageProps().getPageWidth().setValue(this.getPageSheet().getPageProps().getPageWidth().getValue() * 10);
                this.getPageSheet().getPageProps().getPageHeight().setValue(this.getPageSheet().getPageProps().getPageHeight().getValue() * 10);
            }
        }

        if (newShape.getMasterShape() != null && master.getShapes().get(0).getEvent() != null) {
            newShape.setEvent((Event) master.getShapes().get(0).getEvent().clone());
            FormulasHelper.setEmptyFormulas(newShape.getEvent());

            FormulasHelper.setInheritedFormulas(newShape.getEvent().getEventDblClick());
        }
        if (newShape.getMasterShape() != null && master.getShapes().get(0).getLayerMem() != null) {
            newShape.setInternalLayerMem((LayerMem) master.getShapes().get(0).getLayerMem().clone());
            FormulasHelper.setEmptyFormulas(newShape.getLayerMem());
        }
        if (master.getShapes().getCount() == 1) {
            if (newShape.getShapes() != null && master.getShapes().get(0).getShapes() != null && newShape.getShapes().getCount() == master.getShapes().get(0).getShapes().getCount())
                newShape.getShapes().clear();
            this.createChildShapesCollection(master.getShapes().get(0).getShapes(),
                    newShape, master, variables);
        } else {
            newShape.setType(TypeValue.GROUP);
            this.createChildShapesCollection(master.getShapes(),
                    newShape, master, variables);
        }
        if (isCalculate) {
            if (variables.getValues().get("Width") != null) {
                variables.addOrRewriteRecord(FormulaConst.Variables.WIDTH, newShape.getXForm().getWidth().getValue());
                if (!newShape.isHasText())
                    variables.addOrRewriteRecord(FormulaConst.Variables.TXT_WIDTH, (double) 0);
            }
            if (variables.getValues().get("Height") != null) {
                variables.addOrRewriteRecord(FormulaConst.Variables.HEIGHT, newShape.getXForm().getHeight().getValue());
                if (!newShape.isHasText())
                    variables.addOrRewriteRecord(FormulaConst.Variables.TXT_HEIGHT, (double) 0);
            }
            if (newShape.getMasterShape() != null && (newShape.getUsers() == null || newShape.getUsers().getCount() == 0)) {
                new ShapeManipulationHelper(newShape).recalculateUsers(newShape, variables);
                variables = new VariablesKeeper(newShape);
                variables.update();
                new ShapeManipulationHelper(newShape).recalculateConnections(newShape, variables);
                new ShapeManipulationHelper(newShape).recalculateUsers(newShape, variables);
                variables.update();
            }

            if (newShape.getShapes() != null) {
                for (int j = newShape.getShapes().getCount() - 1; j >= 0; j--) {
                    Shape shape = newShape.getShapes().get(j);
                    VariablesKeeper child = new VariablesKeeper(shape);
                }
            }

            if (newShape.getMasterShape() != null && newShape.getMasterShape().getTextXForm() != null && !newShape.getMasterShape().getTextXForm().isDefault()) {
                GeomsHelper.createShapeTextXFormF(newShape, variables);
            }
        }

        return newShape.getID();
    }

    private void createShapeControls(ControlCollection newControls,
                                      ControlCollection sourceControls) {
        if (sourceControls == null)
            return;
        for (Control item : sourceControls) {
            Control newControl = (Control) item.clone();
            newControl.setID(newControls.add(newControl) + 1);
        }
    }

    private void createShapeUsers(UserCollection newUsers,
                                   UserCollection sourceUsers) {
        if (sourceUsers == null)
            return;
        for (User item : sourceUsers) {
            User newUser = (User) item.clone();
            newUser.setID(newUsers.add(newUser) + 1);
            FormulasHelper.setInheritedFormulas(newUser);
        }
    }

    private void createShapeScratchs(ScratchCollection newScratchs,
                                     ScratchCollection sourceScratchs) {
        if (sourceScratchs == null)
            return;
        for (Scratch item : sourceScratchs) {
            Scratch newScratch = (Scratch) item.clone();
            newScratch.setIX(newScratchs.add(newScratch) + 1);
        }
    }

    /**
     * Adds comment to a shape with shape's id.
     * @param shapeID The ID of shape which is adding comment.
     * @param comment Comment's string.
     */
    public void addComment(long shapeID, String comment) {
        this.markChanged(Page.CHANGE_FLAG_PAGE);
        Annotation annotation = new Annotation(this.getPageSheet().getNode());
        annotation.getComment().setValue(comment);
        annotation.setShapeID((int) shapeID);
        annotation.setIX(getPageSheet().getAnnotations().getCount());

        annotation.getLangID().setValue(1033);
        annotation.getMarkerIndex().setValue(getPageSheet().getAnnotations().getCount());
        annotation.getDate().setValue(new DateTime(m_ticks / 10000L));
        Diagram diagram = m_Diagram;
        if (diagram != null && diagram.getDocumentSheet().getReviewers().getCount() == 0) {
            Reviewer author = new Reviewer(diagram.getDocumentSheet().getNode());
            author.getReviewerID().setValue(1);
            annotation.getReviewerID().setValue(1);
            diagram.getDocumentSheet().getReviewers().add(author);
        } else if (annotation.getReviewerID().isDefault()) {
            annotation.getReviewerID().setValue(1);
        }

        getPageSheet().getAnnotations().add(annotation);
        m_ticks += 10000000L;
    }

    /**
     * Adds comment to a shape.
     * @param shape Specifies the shape which is adding comment.
     * @param comment Comment's string.
     */
    public void addComment(Shape shape, String comment) {
        int id = (int) shape.getID();
        addComment(id, comment);
    }

    /**
     * Adds comment with defined PinX and PinY.
     * @param pinX Specifies the x-coordinate of the comment's pin (center of rotation) in relation to the page.
     * @param pinY Specifies the y-coordinate of the comment's pin (center of rotation) in relation to the page.
     * @param comment Comment's string.
     */
    public void addComment(double pinX, double pinY, String comment) {
        this.markChanged(Page.CHANGE_FLAG_PAGE);
        Annotation annotation = new Annotation(this.getPageSheet().getNode());
        annotation.getX().setValue(pinX);
        annotation.getY().setValue(pinY);
        annotation.getComment().setValue(comment);
        annotation.setIX(getPageSheet().getAnnotations().getCount());
        annotation.getReviewerID().setValue(1);
        annotation.getLangID().setValue(1033);

        Diagram diagram = m_Diagram;
        if (diagram != null && diagram.getDocumentSheet().getReviewers().getCount() == 0) {
            Reviewer author = new Reviewer(diagram.getDocumentSheet().getNode());
            author.getReviewerID().setValue(1);
            annotation.getReviewerID().setValue(1);
            diagram.getDocumentSheet().getReviewers().add(author);
        }
        annotation.getMarkerIndex().setValue(getPageSheet().getAnnotations().getCount());
        annotation.getDate().setValue(new DateTime(m_ticks / 10000L));
        getPageSheet().getAnnotations().add(annotation);
        m_ticks += 10000000L;
    }

    /**
     * Adds Text with defined PinX and PinY.
     * @param pinX Specifies the x-coordinate of the text's pin (center of rotation) in relation to the page.
     * @param pinY Specifies the y-coordinate of the text's pin (center of rotation) in relation to the page.
     * @param width Specifies the width of the text.
     * @param height Specifies the height of the text.
     * @param text text string.
     * @param fontName text font name.
     * @param fontColor text font color.
     * @param size text font size.
     * @return Returns a shape object that represents the new text object.
     */
    public Shape addText(double pinX, double pinY, double width, double height, String text, String fontName, String fontColor, double size) {
        this.markChanged(Page.CHANGE_FLAG_PAGE);
        Shape shape = new Shape(this.getShapes().getNode());
        shape.setDiagram(m_Diagram);
        shape.setType(TypeValue.SHAPE);
        shape.getXForm().getWidth().setValue(width);
        shape.getXForm().getHeight().setValue(height);
        shape.getXForm().getPinX().setValue(pinX);
        shape.getXForm().getPinY().setValue(pinY);
        shape.getXForm().getLocPinX().setValue(width / 2);
        shape.getXForm().getLocPinY().setValue(height / 2);
        shape.getXForm().getAngle().setValue(0);
        shape.getText().getValue().add(new Txt(text));
        shape.getLine().getLineColor().setValue("0");
        shape.getLine().getLinePattern().setValue(0);
        shape.setID(getNextShapeId());
        shape.getFill().getFillForegnd().setValue("#ffffff");
        shape.getFill().getFillBkgnd().setValue("#000000");
        shape.getFill().getFillPattern().setValue(1);
        shape.getFill().getShdwForegnd().setValue("#000000");
        shape.getFill().getShdwBkgnd().setValue("#ffffff");
        shape.getFill().getShdwPattern().setValue(0);
        shape.getFill().getFillForegndTrans().setValue(1);
        Char ch = new Char(shape.getNode());
        shape.getChars().add(ch);
        ch.setIX(0);
        ch.getFontName().setValue(fontName);
        ch.getColor().setValue(fontColor);
        ch.getSize().setValue(size);

        ShapeManipulationHelper.addRangeShape(width, height, shape);

        this.getShapes().add(shape);
        return shape;
    }

    /**
     * Adds Text with defined PinX and PinY.
     *
     * @param pinX Specifies the x-coordinate of the text's pin (center of rotation) in relation to the page.
     * @param pinY Specifies the y-coordinate of the text's pin (center of rotation) in relation to the page.
     * @param text text string.
     * @return Returns a shape object that represents the new text object.
     * @param height the height
     * @param width the width
     */
    public Shape addText(double pinX, double pinY, double width, double height, String text) {
        this.markChanged(Page.CHANGE_FLAG_PAGE);
        Shape shape = new Shape();
        shape.setDiagram(getDiagram());
        shape.setType(TypeValue.SHAPE);
        shape.getXForm().getWidth().setValue(width);
        shape.getXForm().getHeight().setValue(height);
        shape.getXForm().getPinX().setValue(pinX);
        shape.getXForm().getPinY().setValue(pinY);
        shape.getXForm().getLocPinX().setValue(width / 2);
        shape.getXForm().getLocPinY().setValue(height / 2);
        shape.getXForm().getAngle().setValue(0);
        shape.getText().getValue().add(new Txt(text));
        shape.getLine().getLineColor().setValue("0");
        shape.getLine().getLinePattern().setValue(0);
        shape.setID(getNextShapeId());
        shape.getFill().getFillForegnd().setValue("#ffffff");
        shape.getFill().getFillBkgnd().setValue("#000000");
        shape.getFill().getFillPattern().setValue(1);
        shape.getFill().getShdwForegnd().setValue("#000000");
        shape.getFill().getShdwBkgnd().setValue("#ffffff");
        shape.getFill().getShdwPattern().setValue(0);
        shape.getFill().getFillForegndTrans().setValue(1);
        ShapeManipulationHelper.addRangeShape(width, height, shape);

        this.getShapes().add(shape);
        return shape;
    }

    /**
     * The process of drawing a single line.
     * @param beginX Specifies the begin x-coordinate of the shape's position in relation to the page.
     * @param beginY Specifies the begin y-coordinate of the shape's position in relation to the page.
     * @param endX Specifies the end x-coordinate of the shape's position in relation to the page.
     * @param endY Specifies the end y-coordinate of the shape's position in relation to the page.
     * @return The unique ID of the shape within shapes collection on the specified page.
     */
    public long drawLine(double beginX, double beginY, double endX, double endY) {
        this.markChanged(Page.CHANGE_FLAG_PAGE);
        Shape newShape = new Shape();
        newShape.setDiagram(getDiagram());
        if (beginX != ShareConst.DOUBLE_DEFAULT) {
            newShape.getXForm().getPinX().setValue((beginX + endX) / 2);
            FormulasHelper.rewriteFormulas(newShape.getXForm().getPinX(), "(BeginX+EndX)/2");
            newShape.getXForm().getWidth().setValue(Math.sqrt(Math.pow(endX - beginX, 2) + Math.pow(endY - beginY, 2)));
            FormulasHelper.rewriteFormulas(newShape.getXForm().getWidth(), "SQRT((EndX-BeginX)^2+(EndY-BeginY)^2)");
            newShape.getXForm().getLocPinX().setValue(newShape.getXForm().getWidth().getValue() / 2);
            FormulasHelper.rewriteFormulas(newShape.getXForm().getLocPinX(), "Width*0.5");
            newShape.getXForm().getFlipX().setValue(0);
            FormulasHelper.setEmptyFormulas(newShape.getXForm().getFlipX());
        }
        if (beginY != ShareConst.DOUBLE_DEFAULT) {
            newShape.getXForm().getPinY().setValue((beginY + endY) / 2);
            FormulasHelper.rewriteFormulas(newShape.getXForm().getPinY(), "(BeginY+EndY)/2");
            newShape.getXForm().getHeight().setValue(0);
            FormulasHelper.setEmptyFormulas(newShape.getXForm().getHeight());
            newShape.getXForm().getLocPinY().setValue(newShape.getXForm().getHeight().getValue() / 2);
            FormulasHelper.rewriteFormulas(newShape.getXForm().getLocPinY(), "Height*0.5");
            newShape.getXForm().getAngle().setValue(Math.atan2(endY - beginY, endX - beginX));
            FormulasHelper.rewriteFormulas(newShape.getXForm().getAngle(), "ATAN2(EndY-BeginY,EndX-BeginX)");
            newShape.getXForm().getFlipY().setValue(0);
            FormulasHelper.setEmptyFormulas(newShape.getXForm().getFlipY());
        }
        newShape.getXForm1D().getBeginX().setValue(beginX > endX ? beginX : endX);
        newShape.getXForm1D().getBeginY().setValue(beginY);
        newShape.getXForm1D().getEndX().setValue(beginX > endX ? endX : beginX);
        newShape.getXForm1D().getEndY().setValue(endY);
        FormulasHelper.setEmptyFormulas(newShape.getXForm1D().getBeginX());
        FormulasHelper.setEmptyFormulas(newShape.getXForm1D().getBeginY());
        FormulasHelper.setEmptyFormulas(newShape.getXForm1D().getEndX());
        FormulasHelper.setEmptyFormulas(newShape.getXForm1D().getEndY());

        newShape.setType(TypeValue.SHAPE);
        newShape.setID(this.getNextShapeId());
        if (newShape.getNameU().length() == 0) {
            newShape.setNameU(Long.toString(newShape.getID()));
        }

        this.createShapeXFormIfNeed(newShape);

        this.getShapes().add(newShape);

        PointF[] ps = new PointF[] { new PointF(0, 0), new PointF((float) newShape.getXForm().getWidth().getValue(), 0) };
        GeomsHelper.addLineTo(newShape, ps);
        for (Coordinate coord : newShape.getGeoms().get(0).getCoordinateCol()) {
            if (coord instanceof MoveTo) {
                ((MoveTo) coord).getX().getUfe().setF("Width*0");
            } else if (coord instanceof LineTo) {
                ((LineTo) coord).getX().getUfe().setF("Width*1");
            }
        }
        if (newShape.getDiagram() != null) {
            StyleSheet style = newShape.getDiagram().getStyleSheets().getStyleSheet("No Style");
            newShape.setLineStyle(style);
            newShape.setTextStyle(style);
            newShape.setFillStyle(style);
        }
        VariablesKeeper variables = new VariablesKeeper(newShape);

        GeomsHelper.setShapePositionF(newShape, variables);
        variables.addShapeRecords(newShape);

        FormulasHelper.setEmptyFormulas(newShape.getEvent());

        return newShape.getID();
    }

    /**
     * The process of drawing rectangle.
     * @param x1 Specifies the x-coordinate representing the lower-left corner of the rectangle.
     * @param y1 Specifies the y-coordinate representing the lower-left corner of the rectangle.
     * @param x2 Specifies the x-coordinate representing the top-right corner of the rectangle.
     * @param y2 Specifies the y-coordinate representing the top-right corner of the rectangle.
     * @return The unique ID of the shape within shapes collection on the specified page.
     */
    public long drawRectangle(double x1, double y1, double x2, double y2) {
        this.markChanged(Page.CHANGE_FLAG_PAGE);
        Shape newShape = new Shape();
        newShape.setDiagram(getDiagram());
        double pinX = (x2 + x1) / 2;
        double pinY = (y1 + y2) / 2;
        double width = x2 - x1;
        double height = y2 - y1;
        if (pinX != ShareConst.DOUBLE_DEFAULT) {
            newShape.getXForm().getPinX().setValue(pinX);
            FormulasHelper.setEmptyFormulas(newShape.getXForm().getPinX());
        }
        if (pinY != ShareConst.DOUBLE_DEFAULT) {
            newShape.getXForm().getPinY().setValue(pinY);
            FormulasHelper.setEmptyFormulas(newShape.getXForm().getPinY());
        }
        if (width != ShareConst.DOUBLE_DEFAULT) {
            newShape.getXForm().getWidth().setValue(width);
            FormulasHelper.setEmptyFormulas(newShape.getXForm().getWidth());
            newShape.getXForm().getLocPinX().setValue(height / 2);
            FormulasHelper.rewriteFormulas(newShape.getXForm().getLocPinX(), "Width*0.5");
        }
        if (height != ShareConst.DOUBLE_DEFAULT) {
            newShape.getXForm().getHeight().setValue(height);
            FormulasHelper.setEmptyFormulas(newShape.getXForm().getHeight());

            newShape.getXForm().getLocPinY().setValue(height / 2);
            FormulasHelper.rewriteFormulas(newShape.getXForm().getLocPinY(), "Height*0.5");
        }
        newShape.setType(TypeValue.SHAPE);
        newShape.setID(this.getNextShapeId());
        if (newShape.getDiagram() != null) {
            StyleSheet style = newShape.getDiagram().getStyleSheets().getStyleSheet("No Style");
            newShape.setLineStyle(style);
            newShape.setTextStyle(style);
            newShape.setFillStyle(style);
        }
        if (newShape.getNameU().length() == 0) {
            newShape.setNameU(Long.toString(newShape.getID()));
        }

        this.createShapeXFormIfNeed(newShape);

        this.getShapes().add(newShape);

        GeomsHelper.addRectangle(newShape);

        VariablesKeeper variables = new VariablesKeeper(newShape);

        GeomsHelper.setShapePositionF(newShape, variables);
        variables.addShapeRecords(newShape);

        FormulasHelper.setEmptyFormulas(newShape.getEvent());

        return newShape.getID();
    }

    /**
     * The process of drawing line.
     * @param pinX Specifies the x-coordinate of the shape's pin (center of rotation) in relation to the page.
     * @param pinY Specifies the y-coordinate of the shape's pin (center of rotation) in relation to the page.
     * @param width Specifies the width of the shape.
     * @param height Specifies the height of the shape.
     * @param xyArray An array of alternating x and y values that defines points in the new shape.
     * @return The unique ID of the shape within shapes collection on the specified page.
     */
    public long drawLine(double pinX, double pinY, double width, double height, double[] xyArray) {
        int len = xyArray.length / 2;
        PointF[] points = new PointF[len];
        for (int i = 0; i < xyArray.length; i += 2) {
            points[i / 2] = new PointF();
            points[i / 2].setX((float) xyArray[i]);
            points[i / 2].setY((float) xyArray[i + 1]);
        }

        return drawLine(pinX, pinY, width, height, points);
    }

    /**
     * The process of drawing line.
     * @param pinX Specifies the x-coordinate of the shape's pin (center of rotation) in relation to the page.
     * @param pinY Specifies the y-coordinate of the shape's pin (center of rotation) in relation to the page.
     * @param width Specifies the width of the shape.
     * @param height Specifies the height of the shape.
     * @param points Specifies the points of the line.
     * @return The unique ID of the shape within shapes collection on the specified page.
     */
    public long drawLine(double pinX, double pinY, double width, double height, PointF[] points) {
        Shape newShape = new Shape();
        newShape.setDiagram(this.getDiagram());
        if (pinX != ShareConst.DOUBLE_DEFAULT) {
            newShape.getXForm().getPinX().setValue(pinX);
            FormulasHelper.setEmptyFormulas(newShape.getXForm().getPinX());
        }
        if (pinY != ShareConst.DOUBLE_DEFAULT) {
            newShape.getXForm().getPinY().setValue(pinY);
            FormulasHelper.setEmptyFormulas(newShape.getXForm().getPinY());
        }
        if (width != ShareConst.DOUBLE_DEFAULT) {
            newShape.getXForm().getWidth().setValue(width);
            FormulasHelper.setEmptyFormulas(newShape.getXForm().getWidth());
        }
        if (height != ShareConst.DOUBLE_DEFAULT) {
            newShape.getXForm().getHeight().setValue(height);
            FormulasHelper.setEmptyFormulas(newShape.getXForm().getHeight());
        }
        newShape.setType(TypeValue.SHAPE);
        newShape.setID(this.getNextShapeId());
        if (newShape.getDiagram() != null) {
            StyleSheet style = newShape.getDiagram().getStyleSheets().getStyleSheet("No Style");
            newShape.setLineStyle(style);
            newShape.setTextStyle(style);
            newShape.setFillStyle(style);
        }
        if (newShape.getNameU().length() == 0) {
            newShape.setNameU(Long.toString(newShape.getID()));
        }

        this.createShapeXFormIfNeed(newShape);

        this.getShapes().add(newShape);

        GeomsHelper.addLineTo(newShape, points);

        VariablesKeeper variables = new VariablesKeeper(newShape);

        GeomsHelper.setShapePositionF(newShape, variables);
        variables.addShapeRecords(newShape);

        FormulasHelper.setEmptyFormulas(newShape.getEvent());

        return newShape.getID();
    }

    /**
     * The process of drawing owal.
     * @param x1 Specifies the x-coordinate representing the lower-left corner of the rectangle.
     * @param y1 Specifies the y-coordinate representing the lower-left corner of the rectangle.
     * @param x2 Specifies the x-coordinate representing the top-right corner of the rectangle.
     * @param y2 Specifies the y-coordinate representing the top-right corner of the rectangle.
     * @return The unique ID of the shape within shapes collection on the specified page.
     */
    public long drawOwal(double x1, double y1, double x2, double y2) {
        this.markChanged(Page.CHANGE_FLAG_PAGE);
        Shape newShape = new Shape();
        newShape.setDiagram(this.getDiagram());
        double pinX = (x2 + x1) / 2;
        double pinY = (y1 + y2) / 2;
        double width = x2 - x1;
        double height = y2 - y1;
        if (pinX != ShareConst.DOUBLE_DEFAULT) {
            newShape.getXForm().getPinX().setValue(pinX);
            FormulasHelper.setEmptyFormulas(newShape.getXForm().getPinX());
        }
        if (pinY != ShareConst.DOUBLE_DEFAULT) {
            newShape.getXForm().getPinY().setValue(pinY);
            FormulasHelper.setEmptyFormulas(newShape.getXForm().getPinY());
        }
        if (width != ShareConst.DOUBLE_DEFAULT) {
            newShape.getXForm().getWidth().setValue(width);
            FormulasHelper.setEmptyFormulas(newShape.getXForm().getWidth());
            newShape.getXForm().getLocPinX().setValue(width / 2);
            FormulasHelper.setEmptyFormulas(newShape.getXForm().getLocPinX());
        }
        if (height != ShareConst.DOUBLE_DEFAULT) {
            newShape.getXForm().getHeight().setValue(height);
            FormulasHelper.setEmptyFormulas(newShape.getXForm().getHeight());
            newShape.getXForm().getLocPinY().setValue(height / 2);
            FormulasHelper.setEmptyFormulas(newShape.getXForm().getLocPinY());
        }
        newShape.setType(TypeValue.SHAPE);
        newShape.setID(this.getNextShapeId());
        if (newShape.getDiagram() != null) {
            StyleSheet style = newShape.getDiagram().getStyleSheets().getStyleSheet("No Style");
            newShape.setLineStyle(style);
            newShape.setTextStyle(style);
            newShape.setFillStyle(style);
        }
        if (newShape.getNameU().length() == 0) {
            newShape.setNameU(Long.toString(newShape.getID()));
        }

        this.createShapeXFormIfNeed(newShape);

        this.getShapes().add(newShape);

        GeomsHelper.addEllipse(newShape, pinX, pinY, width, height);

        VariablesKeeper variables = new VariablesKeeper(newShape);

        GeomsHelper.setShapePositionF(newShape, variables);
        variables.addShapeRecords(newShape);

        FormulasHelper.setEmptyFormulas(newShape.getEvent());

        return newShape.getID();
    }

    /**
     * The process of drawing Polyline.
     * @param xyArray An array of alternating x and y values that defines points in the new shape.
     * @return The unique ID of the shape within shapes collection on the specified page.
     */
    public long drawPolyline(double[] xyArray) {
        this.markChanged(Page.CHANGE_FLAG_PAGE);
        int len = xyArray.length / 2;
        PointF[] points = new PointF[len];
        for (int i = 0; i < xyArray.length; i += 2) {
            points[i / 2] = new PointF();
            points[i / 2].setX((float) xyArray[i]);
            points[i / 2].setY((float) xyArray[i + 1]);
        }

        double minX = xyArray[0];
        double maxX = xyArray[0];
        double minY = xyArray[1];
        double maxY = xyArray[1];

        for (int i = 0; i < xyArray.length; i += 2) {
            double x = xyArray[i];
            double y = xyArray[i + 1];

            if (x < minX) minX = x;
            if (x > maxX) maxX = x;

            if (y < minY) minY = y;
            if (y > maxY) maxY = y;
        }

        double width = maxX - minX;
        double height = maxY - minY;

        double pinX = 0;
        double pinY = 0;

        return drawPolyline(pinX, pinY, width, height, points);
    }

    /**
     * The process of drawing polyline.
     * @param pinX Specifies the x-coordinate of the shape's pin (center of rotation) in relation to the page.
     * @param pinY Specifies the y-coordinate of the shape's pin (center of rotation) in relation to the page.
     * @param width Specifies the width of the shape.
     * @param height Specifies the height of the shape.
     * @param points Specifies the points of the polyline.
     * @return The unique ID of the shape within shapes collection on the specified page.
     */
    public long drawPolyline(double pinX, double pinY, double width, double height, PointF[] points) {
        Shape newShape = new Shape();
        newShape.setDiagram(this.getDiagram());
        if (pinX != ShareConst.DOUBLE_DEFAULT) {
            newShape.getXForm().getPinX().setValue(pinX);
            FormulasHelper.setEmptyFormulas(newShape.getXForm().getPinX());
        }
        if (pinY != ShareConst.DOUBLE_DEFAULT) {
            newShape.getXForm().getPinY().setValue(pinY);
            FormulasHelper.setEmptyFormulas(newShape.getXForm().getPinY());
        }
        if (width != ShareConst.DOUBLE_DEFAULT) {
            newShape.getXForm().getWidth().setValue(width);
            FormulasHelper.setEmptyFormulas(newShape.getXForm().getWidth());
        }
        if (height != ShareConst.DOUBLE_DEFAULT) {
            newShape.getXForm().getHeight().setValue(height);
            FormulasHelper.setEmptyFormulas(newShape.getXForm().getHeight());
        }
        newShape.setType(TypeValue.SHAPE);
        newShape.setID(this.getNextShapeId());
        if (newShape.getDiagram() != null) {
            StyleSheet style = newShape.getDiagram().getStyleSheets().getStyleSheet("No Style");
            newShape.setLineStyle(style);
            newShape.setTextStyle(style);
            newShape.setFillStyle(style);
        }
        if (newShape.getNameU().length() == 0) {
            newShape.setNameU(Long.toString(newShape.getID()));
        }

        this.createShapeXFormIfNeed(newShape);

        this.getShapes().add(newShape);

        GeomsHelper.addPolyLineTo(newShape, points);

        VariablesKeeper variables = new VariablesKeeper(newShape);

        GeomsHelper.setShapePositionF(newShape, variables);
        variables.addShapeRecords(newShape);

        FormulasHelper.setEmptyFormulas(newShape.getEvent());

        return newShape.getID();
    }

    /**
     * The process of drawing bezier.
     * The length of points should be equal or greater than 3.
     * @param pinX Specifies the x-coordinate of the shape's pin (center of rotation) in relation to the page.
     * @param pinY Specifies the y-coordinate of the shape's pin (center of rotation) in relation to the page.
     * @param width Specifies the width of the shape.
     * @param height Specifies the height of the shape.
     * @param points Specifies the points of the bezier.
     * @return The unique ID of the shape within shapes collection on the specified page.
     */
    public long drawBezier(double pinX, double pinY, double width, double height, PointF[] points) {
        if (points.length < 3)
            Except.diagramException("The length of points should larger than 3");
        this.markChanged(Page.CHANGE_FLAG_PAGE);
        Shape newShape = new Shape();
        newShape.setDiagram(this.getDiagram());
        if (pinX != ShareConst.DOUBLE_DEFAULT) {
            newShape.getXForm().getPinX().setValue(pinX);
            FormulasHelper.setEmptyFormulas(newShape.getXForm().getPinX());
        }
        if (pinY != ShareConst.DOUBLE_DEFAULT) {
            newShape.getXForm().getPinY().setValue(pinY);
            FormulasHelper.setEmptyFormulas(newShape.getXForm().getPinY());
        }
        if (width != ShareConst.DOUBLE_DEFAULT) {
            newShape.getXForm().getWidth().setValue(width);
            FormulasHelper.setEmptyFormulas(newShape.getXForm().getWidth());
        }
        if (height != ShareConst.DOUBLE_DEFAULT) {
            newShape.getXForm().getHeight().setValue(height);
            FormulasHelper.setEmptyFormulas(newShape.getXForm().getHeight());
        }
        newShape.setType(TypeValue.SHAPE);
        newShape.setID(this.getNextShapeId());
        if (newShape.getDiagram() != null) {
            StyleSheet style = newShape.getDiagram().getStyleSheets().getStyleSheet("No Style");
            newShape.setLineStyle(style);
            newShape.setTextStyle(style);
            newShape.setFillStyle(style);
        }
        if (newShape.getNameU().length() == 0) {
            newShape.setNameU(Long.toString(newShape.getID()));
        }

        this.createShapeXFormIfNeed(newShape);

        this.getShapes().add(newShape);

        GeomsHelper.addBezier(newShape, points);

        VariablesKeeper variables = new VariablesKeeper(newShape);

        GeomsHelper.setShapePositionF(newShape, variables);
        variables.addShapeRecords(newShape);

        FormulasHelper.setEmptyFormulas(newShape.getEvent());

        return newShape.getID();
    }

    /**
     * The process of drawing spline.
     * @param pinX Specifies the x-coordinate of the shape's pin (center of rotation) in relation to the page.
     * @param pinY Specifies the y-coordinate of the shape's pin (center of rotation) in relation to the page.
     * @param width Specifies the width of the shape.
     * @param height Specifies the height of the shape.
     * @param points Specifies the points of the spline.
     * @return The unique ID of the shape within shapes collection on the specified page.
     */
    public long drawSpline(double pinX, double pinY, double width, double height, PointF[] points) {
        this.markChanged(Page.CHANGE_FLAG_PAGE);
        Shape newShape = new Shape();
        newShape.setDiagram(this.getDiagram());
        if (pinX != ShareConst.DOUBLE_DEFAULT) {
            newShape.getXForm().getPinX().setValue(pinX);
            FormulasHelper.setEmptyFormulas(newShape.getXForm().getPinX());
        }
        if (pinY != ShareConst.DOUBLE_DEFAULT) {
            newShape.getXForm().getPinY().setValue(pinY);
            FormulasHelper.setEmptyFormulas(newShape.getXForm().getPinY());
        }
        if (width != ShareConst.DOUBLE_DEFAULT) {
            newShape.getXForm().getWidth().setValue(width);
            FormulasHelper.setEmptyFormulas(newShape.getXForm().getWidth());
        }
        if (height != ShareConst.DOUBLE_DEFAULT) {
            newShape.getXForm().getHeight().setValue(height);
            FormulasHelper.setEmptyFormulas(newShape.getXForm().getHeight());
        }
        newShape.setType(TypeValue.SHAPE);
        newShape.setID(this.getNextShapeId());
        if (newShape.getDiagram() != null) {
            StyleSheet style = newShape.getDiagram().getStyleSheets().getStyleSheet("No Style");
            newShape.setLineStyle(style);
            newShape.setTextStyle(style);
            newShape.setFillStyle(style);
        }
        if (newShape.getNameU().length() == 0) {
            newShape.setNameU(Long.toString(newShape.getID()));
        }

        this.createShapeXFormIfNeed(newShape);

        this.getShapes().add(newShape);

        GeomsHelper.addSpline(newShape, points);

        VariablesKeeper variables = new VariablesKeeper(newShape);

        GeomsHelper.setShapePositionF(newShape, variables);
        variables.addShapeRecords(newShape);

        FormulasHelper.setEmptyFormulas(newShape.getEvent());

        return newShape.getID();
    }

    boolean checkShapeHasHyperlink(Shape shape) {
        boolean result = false;
        if (shape.getHyperlinks() != null && shape.getHyperlinks().getCount() > 0) {
            result = true;
        } else {
            if (shape.getShapes() != null) {
                for (Shape child : shape.getShapes()) {
                    if (checkShapeHasHyperlink(child)) {
                        return true;
                    }
                }
            }
        }
        return result;
    }

    boolean hasHyperlink() {
        boolean result = false;
        for (Shape shape : this.getShapes()) {
            result = checkShapeHasHyperlink(shape);
            if (result) {
                return true;
            }
        }
        return false;
    }

    long getNextShapeId() {
        long nextID = 0;

        if (this.getShapes() != null) {
            for (Shape shape : this.getShapes()) {
                long temp = getMaxShapeID(shape);
                if (temp > nextID)
                    nextID = temp;
            }
            nextID++;
        }

        return nextID;
    }

    private static long getMaxShapeID(Shape shape) {
        long max = shape.getID();
        if (shape.getShapes() != null) {
            for (Shape child : shape.getShapes()) {
                if (child.getDel() != BOOL.TRUE) {
                    long temp = getMaxShapeID(child);
                    if (temp > max)
                        max = temp;
                }
            }
        }
        return max;
    }

    private long getNextShapeIdRecvursively(Shape shape) {
        long result;
        if (shape.getShapes() == null || shape.getShapes().getCount() == 0) {
            if (shape.getID() >= 4294967295L) {
                result = shape.getID() - 4294967295L + 1;
            } else {
                result = shape.getID() + 1;
            }
        } else {
            result = getNextShapeIdRecvursively(
                    shape.getShapes().get(shape.getShapes().getCount() - 1));
        }
        return result;
    }

    private Master getMaster(String masterName) {
        Diagram diagram = this.getDiagram();
        Master master = diagram.getMasters().getMasterByName(masterName);
        if (master == null)
            Except.diagramException(Resource.getString("masternotpresenterr", masterName));
        return master;
    }

    Diagram getDiagram() {
        Diagram.DiagramNode diagramNode =
                (Diagram.DiagramNode) this.getNode().getParent().getParent();
        return (Diagram) diagramNode.getObj();
    }

    private void createChildShapesCollection(ShapeCollection sourceCollection,
                                              Shape parent, Master master, VariablesKeeper variables) {
        if (sourceCollection == null)
            return;
        ShapeCollection targetCollection = parent.getShapes();
        for (Shape childMasterShape : sourceCollection) {
            Shape newChildShape = new Shape();
            if (childMasterShape.getXForm() != null) {
                newChildShape.setXForm((XForm) childMasterShape.getXForm().clone());
                FormulasHelper.setInheritedFormulas(newChildShape.getXForm());
            }
            if (childMasterShape.getXForm1D() != null) {
                newChildShape.setXForm1D((XForm1D) childMasterShape.getXForm1D().clone());
                FormulasHelper.setInheritedFormulas(newChildShape.getXForm1D());
            }
            newChildShape.setNameU(childMasterShape.getNameU());
            newChildShape.setName(childMasterShape.getName());
            newChildShape.setDiagram(m_Diagram);

            newChildShape.setPage(this);

            newChildShape.setMasterShape(childMasterShape);
            newChildShape.setType(childMasterShape.getType());
            newChildShape.setID(this.getNextShapeId());
            targetCollection.add(newChildShape);

            if (newChildShape.getParentShape() != null
                    && newChildShape.getParentShape().getType() == TypeValue.GROUP) {

                if (!childMasterShape.isOneD()) {
                    if (childMasterShape.getXForm().getPinX().getUfe().isDefault()
                            || childMasterShape.getXForm().getPinX().getUfe().getF().length() == 0) {
                        if (childMasterShape.getParentShape() == null) {
                            newChildShape.getXForm().getPinX().getUfe().setF("Sheet." + MiscUtils.longToString(newChildShape.getParentShape().getID()) + "!Width*" + MiscUtils.doubleToString(newChildShape.getXForm().getPinX().getValue() / newChildShape.getParentShape().getXForm().getWidth().getValue()));
                        } else {
                            FormulasHelper.setEmptyFormulas(newChildShape.getXForm().getPinX());
                        }
                    }

                    if (childMasterShape.getXForm().getPinY().getUfe().isDefault()
                            || childMasterShape.getXForm().getPinY().getUfe().getF().length() == 0) {
                        if (childMasterShape.getParentShape() == null) {
                            newChildShape.getXForm().getPinY().getUfe().setF("Sheet." + MiscUtils.longToString(newChildShape.getParentShape().getID()) + "!Height*" + MiscUtils.doubleToString(newChildShape.getXForm().getPinY().getValue() / newChildShape.getParentShape().getXForm().getHeight().getValue()));
                        } else {
                            FormulasHelper.setEmptyFormulas(newChildShape.getXForm().getPinY());
                        }
                    }

                    if (childMasterShape.getXForm().getWidth().getUfe().isDefault()
                            || childMasterShape.getXForm().getWidth().getUfe().getF().length() == 0) {
                        if (childMasterShape.getParentShape() == null) {
                            newChildShape.getXForm().getWidth().getUfe().setF("Sheet." + MiscUtils.longToString(newChildShape.getParentShape().getID()) + "!Width*" + MiscUtils.doubleToString(newChildShape.getXForm().getWidth().getValue() / newChildShape.getParentShape().getXForm().getWidth().getValue()));
                        } else {
                            FormulasHelper.setEmptyFormulas(newChildShape.getXForm().getWidth());
                        }
                    }
                    if (childMasterShape.getXForm().getHeight().getUfe().isDefault()
                            || childMasterShape.getXForm().getHeight().getUfe().getF().length() == 0) {
                        if (childMasterShape.getParentShape() == null) {
                            newChildShape.getXForm().getHeight().getUfe().setF("Sheet." + MiscUtils.longToString(newChildShape.getParentShape().getID()) + "!Height*" + MiscUtils.doubleToString(newChildShape.getXForm().getHeight().getValue() / newChildShape.getParentShape().getXForm().getHeight().getValue()));
                        } else {
                            FormulasHelper.setEmptyFormulas(newChildShape.getXForm().getHeight());
                        }
                    }
                }
            }

            this.createShapeControls(newChildShape.getControls(), childMasterShape.getControls());
            this.createShapeUsers(newChildShape.getUsers(), childMasterShape.getUsers());
            this.createShapeScratchs(newChildShape.getScratchs(), childMasterShape.getScratchs());

            if (variables != null) {
                new ShapeManipulationHelper(newChildShape).recalculateControls(newChildShape, variables);

                variables.addShapeRecords(newChildShape);
                GeomsHelper.createShapeXFormF(newChildShape, variables);
                GeomsHelper.createShapeControlsF(newChildShape, variables);
                variables.addShapeRecords(newChildShape);
                GeomsHelper.createShapeGeomsF(newChildShape, variables, false);
            }
            if (childMasterShape.getEvent() != null) {
                newChildShape.setEvent((Event) childMasterShape.getEvent().clone());
                FormulasHelper.setEmptyFormulas(newChildShape.getEvent());

                FormulasHelper.setInheritedFormulas(newChildShape.getEvent().getEventDblClick());
            }

            if (childMasterShape.getLayerMem() != null) {
                newChildShape.setInternalLayerMem((LayerMem) childMasterShape.getLayerMem().clone());
                FormulasHelper.setEmptyFormulas(newChildShape.getLayerMem());
            }

            if (childMasterShape.getShapes() != null) {
                this.createChildShapesCollection(childMasterShape.getShapes(),
                        newChildShape, master, variables);
            }
        }
    }

    private void init() {
        m_PageSheet = new PageSheet(getNode());
        m_Shapes = m_PageSheet.getShapes();
        m_Connects = new ConnectCollection(getNode());

        DiagramMaker.fillPageDefaultValue(this);
        this.m_NameU = "Page NameU";
    }

    private void createShapeXFormIfNeed(Shape newShape) {
        if (newShape.getXForm().isDefault()) {
            newShape.setXForm((XForm) newShape.getMasterShape().getXForm().clone());
            FormulasHelper.setInheritedFormulas(newShape.getXForm());
        } else {
            if (newShape.getMasterShape() != null) {
                newShape.getXForm().getWidth().setValue(newShape.getXForm().getWidth().isDefault()
                        ? newShape.getMasterShape().getXForm().getWidth().getValue() : newShape.getXForm().getWidth().getValue());
                newShape.getXForm().getHeight().setValue(newShape.getXForm().getHeight().isDefault()
                        ? newShape.getMasterShape().getXForm().getHeight().getValue() : newShape.getXForm().getHeight().getValue());
                newShape.getXForm().getPinX().setValue(newShape.getXForm().getPinX().isDefault()
                        ? newShape.getMasterShape().getXForm().getPinX().getValue() : newShape.getXForm().getPinX().getValue());
                newShape.getXForm().getPinY().setValue(newShape.getXForm().getPinY().isDefault()
                        ? newShape.getMasterShape().getXForm().getPinY().getValue() : newShape.getXForm().getPinY().getValue());
                newShape.getXForm().getLocPinX().setValue(newShape.getXForm().getLocPinX().isDefault()
                        ? newShape.getMasterShape().getXForm().getLocPinX().getValue() : newShape.getXForm().getLocPinX().getValue());
                newShape.getXForm().getLocPinY().setValue(newShape.getXForm().getLocPinY().isDefault()
                        ? newShape.getMasterShape().getXForm().getLocPinY().getValue() : newShape.getXForm().getLocPinY().getValue());
                newShape.getXForm().getAngle().setValue(newShape.getXForm().getAngle().isDefault()
                        ? newShape.getMasterShape().getXForm().getAngle().getValue() : newShape.getXForm().getAngle().getValue());
                newShape.getXForm().getFlipX().setValue(newShape.getXForm().getFlipX().isDefault()
                        ? newShape.getMasterShape().getXForm().getFlipX().getValue() : newShape.getXForm().getFlipX().getValue());
                newShape.getXForm().getFlipY().setValue(newShape.getXForm().getFlipY().isDefault()
                        ? newShape.getMasterShape().getXForm().getFlipY().getValue() : newShape.getXForm().getFlipY().getValue());
            }
        }
    }

    // Nested class
    static class PageNode extends Node {
        private Page m_obj;

        PageNode(Page obj, Node parent) {
            super(obj.getNodeName(), parent);
            m_obj = obj;
        }

        PageNode(Page obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }

        Page getObj() {
            return m_obj;
        }

        @Override
        protected String getInternalPath() {
            return super.getInternalPath() + String.format(ShareConst.INDEX, getObj().getID());
        }
    }
}
