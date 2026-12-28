package org.aspose.diagram;

/**
 * Contains elements that control how the drawing page is formatted (appears) on the printer page.
 */
public class PrintProps implements Cloneable {

    // Private fields
    private int m_Del = ShareConst.BOOL_DEFAULT;
    private Node m_Node;
    private DoubleValue m_PageLeftMargin = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_PageRightMargin = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_PageTopMargin = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_PageBottomMargin = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_ScaleX = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_ScaleY = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private IntValue m_PagesX = new IntValue(ShareConst.INT_DEFAULT, MeasureConst.UNDEFINED);
    private IntValue m_PagesY = new IntValue(ShareConst.INT_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_CenterX = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_CenterY = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_OnPage = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_PrintGrid = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private PrintPageOrientation m_PrintPageOrientation;
    private IntValue m_PaperKind = new IntValue(ShareConst.INT_DEFAULT, MeasureConst.UNDEFINED);
    private IntValue m_PaperSource = new IntValue(ShareConst.INT_DEFAULT, MeasureConst.UNDEFINED);

    // Public constructor
    /** Contains elements that control how the drawing page is formatted (appears) on the printer page. */
    PrintProps(Node parent) {
        this.m_Node = new PrintPropsNode(this, parent);
        this.m_PrintPageOrientation = new PrintPageOrientation(this, PrintPageOrientationValue.UNDEFINED);
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return DGConst.PrintPropsConst.PRINT_PROPS;
    }

    /** Is default state of object. */
    boolean isDefault() {
        return m_Del == ShareConst.BOOL_DEFAULT &&
               m_PageLeftMargin.isDefault() &&
               m_PageRightMargin.isDefault() &&
               m_PageTopMargin.isDefault() &&
               m_PageBottomMargin.isDefault() &&
               m_ScaleX.isDefault() &&
               m_ScaleY.isDefault() &&
               m_PagesX.isDefault() &&
               m_PagesY.isDefault() &&
               m_CenterX.isDefault() &&
               m_CenterY.isDefault() &&
               m_OnPage.isDefault() &&
               m_PrintGrid.isDefault() &&
               m_PrintPageOrientation.isDefault() &&
               m_PaperKind.isDefault() &&
               m_PaperSource.isDefault();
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
     * Specifies the margin at the left of the printed page.
     *
     * @return the margin at the left of the printed page.
     */
    public DoubleValue getPageLeftMargin() {
        return m_PageLeftMargin;
    }

    /**
     * Specifies the margin at the right of the printed page.
     *
     * @return the margin at the right of the printed page.
     */
    public DoubleValue getPageRightMargin() {
        return m_PageRightMargin;
    }

    /**
     * Specifies the margin at the top of the printer page.
     *
     * @return the margin at the top of the printer page.
     */
    public DoubleValue getPageTopMargin() {
        return m_PageTopMargin;
    }

    /**
     * Specifies the margin at the bottom of the printed page.
     *
     * @return the margin at the bottom of the printed page.
     */
    public DoubleValue getPageBottomMargin() {
        return m_PageBottomMargin;
    }

    /**
     * Specifies the percentage of magnification of the drawing page on the printer page, in the x (horizontal) direction.
     *
     * @return the percentage of magnification of the drawing page on the printer page, in the x (horizontal) direction.
     */
    public DoubleValue getScaleX() {
        return m_ScaleX;
    }

    /**
     * Specifies the percentage of magnification of the drawing page on the printer page, in the y (vertical) direction.
     *
     * @return the percentage of magnification of the drawing page on the printer page, in the y (vertical) direction.
     */
    public DoubleValue getScaleY() {
        return m_ScaleY;
    }

    /**
     * Determines the number of printer pages on which to fit the drawing page horizontally.
     *
     * @return the number of printer pages on which to fit the drawing page horizontally.
     */
    public IntValue getPagesX() {
        return m_PagesX;
    }

    /**
     * Determines the number of printer pages on which to fit the drawing page vertically.
     *
     * @return the number of printer pages on which to fit the drawing page vertically.
     */
    public IntValue getPagesY() {
        return m_PagesY;
    }

    /**
     * Determines whether the drawing page is centered horizontally on the printed page.
     *
     * @return the drawing page is centered horizontally on the printed page.
     */
    public BoolValue getCenterX() {
        return m_CenterX;
    }

    /**
     * Determines whether the drawing page is centered vertically on the printed page.
     *
     * @return the drawing page is centered vertically on the printed page.
     */
    public BoolValue getCenterY() {
        return m_CenterY;
    }

    /**
     * Indicates whether the drawing is printed on a specific number of printer pages.
     *
     * @return the drawing is printed on a specific number of printer pages.
     */
    public BoolValue getOnPage() {
        return m_OnPage;
    }

    /**
     * Specifies whether to print the grid when printing a document page.
     *
     * @return to print the grid when printing a document page.
     */
    public BoolValue getPrintGrid() {
        return m_PrintGrid;
    }

    /**
     * Determines whether the page is printed in portrait or landscape orientation.
     *
     * @return the page is printed in portrait or landscape orientation.
     */
    public PrintPageOrientation getPrintPageOrientation() {
        return m_PrintPageOrientation;
    }

    /**
     * Specifies the type of paper on which to print the page.
     *
     * @return the type of paper on which to print the page.
     */
    public IntValue getPaperKind() {
        return m_PaperKind;
    }

    /**
     * Determines the paper source for the page.
     *
     * @return the paper source for the page.
     */
    public IntValue getPaperSource() {
        return m_PaperSource;
    }

    /** Creates deep copy of this instance. */
    @Override
    public Object clone() {
        PrintProps copy = new PrintProps(getNode());
        copy.m_Del = this.m_Del;
        copy.m_PageLeftMargin = (DoubleValue) this.m_PageLeftMargin.clone();
        copy.m_PageRightMargin = (DoubleValue) this.m_PageRightMargin.clone();
        copy.m_PageTopMargin = (DoubleValue) this.m_PageTopMargin.clone();
        copy.m_PageBottomMargin = (DoubleValue) this.m_PageBottomMargin.clone();
        copy.m_ScaleX = (DoubleValue) this.m_ScaleX.clone();
        copy.m_ScaleY = (DoubleValue) this.m_ScaleY.clone();
        copy.m_PagesX = (IntValue) this.m_PagesX.clone();
        copy.m_PagesY = (IntValue) this.m_PagesY.clone();
        copy.m_CenterX = (BoolValue) this.m_CenterX.clone();
        copy.m_CenterY = (BoolValue) this.m_CenterY.clone();
        copy.m_OnPage = (BoolValue) this.m_OnPage.clone();
        copy.m_PrintGrid = (BoolValue) this.m_PrintGrid.clone();
        copy.m_PrintPageOrientation = (PrintPageOrientation) this.m_PrintPageOrientation.clone();
        copy.m_PaperKind = (IntValue) this.m_PaperKind.clone();
        copy.m_PaperSource = (IntValue) this.m_PaperSource.clone();
        return copy;
    }


    // Nested class
    static class PrintPropsNode extends Node {
        private PrintProps m_obj;

        // Public constructor
        PrintPropsNode(PrintProps obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        PrintPropsNode(PrintProps obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }
    }
}
