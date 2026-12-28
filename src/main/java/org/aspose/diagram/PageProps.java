package org.aspose.diagram;

/**
 * Contains cells that control page attributes, such as the page width, height, and scale.
 */
public class PageProps implements Cloneable {

    // Private Fields
    private int m_Del = ShareConst.BOOL_DEFAULT;
    private Node m_Node;
    private DoubleValue m_PageWidth = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_PageHeight = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_ShdwOffsetX = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_ShdwOffsetY = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_PageScale = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_DrawingScale = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DrawingSizeType m_DrawingSizeType = new DrawingSizeType(DrawingSizeTypeValue.UNDEFINED);
    private DrawingScaleType m_DrawingScaleType = new DrawingScaleType(DrawingScaleTypeValue.UNDEFINED);
    private BoolValue m_InhibitSnap = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private UIVisibility m_UIVisibility = new UIVisibility(UIVisibilityValue.UNDEFINED);
    private ShdwType m_ShdwType = new ShdwType(ShdwTypeValue.UNDEFINED);
    private DoubleValue m_ShdwObliqueAngle = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_ShdwScaleFactor = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DrawingResizeType m_DrawingResizeType = new DrawingResizeType(DrawingResizeTypeValue.UNDEFINED);

    PageProps(Node parent) {
        m_Node = new PagePropsNode(this, parent);
    }


    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return DGConst.PagePropsConst.PAGE_PROPS;
    }

    /**
     * Is default state of object
     */
    boolean isDefault() {
        return m_Del == ShareConst.BOOL_DEFAULT &&
               m_PageWidth.isDefault() &&
               m_PageHeight.isDefault() &&
               m_ShdwOffsetX.isDefault() &&
               m_ShdwOffsetY.isDefault() &&
               m_PageScale.isDefault() &&
               m_DrawingScale.isDefault() &&
               m_DrawingSizeType.isDefault() &&
               m_DrawingScaleType.isDefault() &&
               m_InhibitSnap.isDefault() &&
               m_UIVisibility.isDefault() &&
               m_ShdwType.isDefault() &&
               m_ShdwObliqueAngle.isDefault() &&
               m_ShdwScaleFactor.isDefault() &&
               m_DrawingResizeType.isDefault();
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
     * Specifies the width of the page in drawing units.
     *
     * @return the width of the page in drawing units.
     */
    public DoubleValue getPageWidth() {
        return m_PageWidth;
    }

    /**
     * Specifies the height of the page in drawing units.
     *
     * @return the height of the page in drawing units.
     */
    public DoubleValue getPageHeight() {
        return m_PageHeight;
    }

    /**
     * Specifies the distance in page units that a shape's drop shadow is offset horizontally from the shape.
     *
     * @return the distance in page units that a shape's drop shadow is offset horizontally from the shape.
     */
    public DoubleValue getShdwOffsetX() {
        return m_ShdwOffsetX;
    }

    /**
     * Specifies the distance in page units that a shape's drop shadow is offset vertically from the shape.
     *
     * @return the distance in page units that a shape's drop shadow is offset vertically from the shape.
     */
    public DoubleValue getShdwOffsetY() {
        return m_ShdwOffsetY;
    }

    /**
     * Specifies the value of the default page unit in the current drawing scale. The drawing scale for the page is the ratio of the page unit in the PageScale element to the drawing unit shown in the DrawingScale element.
     *
     * @return the value of the default page unit in the current drawing scale. The drawing scale for the page is the ratio of the page unit in the PageScale element to the drawing unit shown in the DrawingScale element.
     */
    public DoubleValue getPageScale() {
        return m_PageScale;
    }

    /**
     * Represents the value of the drawing unit in the current drawing scale. The drawing scale for the page is the ratio of the page unit contained in the PageScale element to the drawing unit. The units of this element determine default length (DL) units for the page.
     *
     * @return the value of the drawing unit in the current drawing scale. The drawing scale for the page is the ratio of the page unit contained in the PageScale element to the drawing unit. The units of this element determine default length (DL) units for the page.
     */
    public DoubleValue getDrawingScale() {
        return m_DrawingScale;
    }

    /**
     * Specifies the drawing size of a page.
     *
     * @return the drawing size of a page.
     */
    public DrawingSizeType getDrawingSizeType() {
        return m_DrawingSizeType;
    }

    /**
     * Specifies the type of drawing scale to use for a page.
     *
     * @return the type of drawing scale to use for a page.
     */
    public DrawingScaleType getDrawingScaleType() {
        return m_DrawingScaleType;
    }

    /**
     * Specifies whether the shapes on a foreground page snap to other objects on the page and shapes on the background page.
     *
     * @return the shapes on a foreground page snap to other objects on the page and shapes on the background page.
     */
    public BoolValue getInhibitSnap() {
        return m_InhibitSnap;
    }

    /**
     * Determines whether the page name is exposed in the user interface (UI).
     * A value of one specifies that the page is not visible; a value of zero specifies the page is visible
     *
     * @return the page name is exposed in the user interface (UI). A value of one specifies that the page is not visible; a value of zero specifies the page is visible.
     */
    public UIVisibility getUIVisibility() {
        return m_UIVisibility;
    }

    /**
     * Indicates the default shadow type for a page.
     *
     * @return the default shadow type for a page.
     */
    public ShdwType getShdwType() {
        return m_ShdwType;
    }

    /**
     * Contains a number that specifies the angle of oblique direction when the default page shadow type is applied.
     *
     * @return a number that specifies the angle of oblique direction when the default page shadow type is applied.
     */
    public DoubleValue getShdwObliqueAngle() {
        return m_ShdwObliqueAngle;
    }

    /**
     * Specifies the percentage to enlarge or reduce a shape's shadow.
     *
     * @return the percentage to enlarge or reduce a shape's shadow.
     */
    public DoubleValue getShdwScaleFactor() {
        return m_ShdwScaleFactor;
    }

    /**
     * Determines whether the drawing page resizes automatically to fit the diagram.
     *
     * @return the drawing page resizes automatically to fit the diagram.
     */
    public DrawingResizeType getDrawingResizeType() {
        return m_DrawingResizeType;
    }

    // Cloneable Members
    /**
     * Creates deep copy of this instance.
     */
    public Object clone() {
        PageProps copy = new PageProps(this.getNode().getParent());
        copy.m_Del = this.m_Del;
        copy.m_DrawingResizeType = (DrawingResizeType) this.m_DrawingResizeType.clone();
        copy.m_DrawingScale = (DoubleValue) this.m_DrawingScale.clone();
        copy.m_DrawingScaleType = (DrawingScaleType) this.m_DrawingScaleType.clone();
        copy.m_DrawingSizeType = (DrawingSizeType) this.m_DrawingSizeType.clone();
        copy.m_PageHeight = (DoubleValue) this.m_PageHeight.clone();
        copy.m_PageScale = (DoubleValue) this.m_PageScale.clone();
        copy.m_PageWidth = (DoubleValue) this.m_PageWidth.clone();
        copy.m_ShdwObliqueAngle = (DoubleValue) this.m_ShdwObliqueAngle.clone();
        copy.m_ShdwOffsetX = (DoubleValue) this.m_ShdwOffsetX.clone();
        copy.m_ShdwOffsetY = (DoubleValue) this.m_ShdwOffsetY.clone();
        copy.m_ShdwScaleFactor = (DoubleValue) this.m_ShdwScaleFactor.clone();
        copy.m_ShdwType = (ShdwType) this.m_ShdwType.clone();
        copy.m_UIVisibility = (UIVisibility) this.m_UIVisibility.clone();
        return copy;
    }

    

    static class PagePropsNode extends Node {
        private PageProps m_obj;

        PagePropsNode(PageProps obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        PagePropsNode(PageProps obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }
    }
}
