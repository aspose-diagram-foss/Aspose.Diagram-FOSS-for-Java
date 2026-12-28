package org.aspose.diagram;

/**
 * Contains elements that contain information about comments inserted into a document page.
 */
public class Annotation {

    // Private fields
    private int m_Del = ShareConst.BOOL_DEFAULT;
    private int m_IX = ShareConst.INT_DEFAULT;
    private int m_ShapeID = ShareConst.INT_DEFAULT;
    private Node m_Node;
    private DoubleValue m_X = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_Y = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private IntValue m_ReviewerID = new IntValue(ShareConst.INT_DEFAULT, MeasureConst.UNDEFINED);
    private IntValue m_MarkerIndex = new IntValue(ShareConst.INT_DEFAULT, MeasureConst.UNDEFINED);
    private DateValue m_Date = new DateValue(ShareConst.dateDefault, MeasureConst.UNDEFINED);
    private DateValue m_EditDate = new DateValue(ShareConst.dateDefault, MeasureConst.UNDEFINED);
    private Str2Value m_Comment = new Str2Value(ShareConst.EMPTY);
    private IntValue m_LangID = new IntValue(ShareConst.INT_DEFAULT, MeasureConst.UNDEFINED);

    /**
     * Contains elements that contain information about comments inserted into a document page.
     *
     * @param parent parent node
     */
    Annotation(Node parent) {
        this.m_Node = new AnnotationNode(this, parent);
    }

    Node getNode() {
        return this.m_Node;
    }

    String getNodeName() {
        return DGConst.AnnotationConst.ANNOTATION;
    }

    /**
     * Is default state of object.
     */
    boolean isDefault() {
        return this.m_Del == ShareConst.BOOL_DEFAULT &&
               this.m_IX == ShareConst.INT_DEFAULT &&
               this.m_X.isDefault() &&
               this.m_Y.isDefault() &&
               this.m_ReviewerID.isDefault() &&
               this.m_MarkerIndex.isDefault() &&
               this.m_Date.isDefault() &&
               this.m_Comment.isDefault() &&
               this.m_LangID.isDefault();
    }

    /**
     * The shape ID of the comment.
     *
     * @return the shape ID of the comment.
     */
    public int getShapeID() {
        return this.m_ShapeID;
    }

    /**
     * Sets the shape ID of the comment.
     *
     * @param value the new shape ID of the comment.
     */
    public void setShapeID(int value) {
        this.m_ShapeID = value;
    }

    /**
     * The zero-based index of the element within its parent element.
     *
     * @return the zero-based index of the element within its parent element.
     */
    public int getIX() {
        return this.m_IX;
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
        return this.m_Del;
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
     * The x-coordinate of the comment marker in page coordinates.
     *
     * @return the x-coordinate of the comment marker in page coordinates.
     */
    public DoubleValue getX() {
        return this.m_X;
    }

    /**
     * The y-coordinate of the comment marker in page coordinates.
     *
     * @return the y-coordinate of the comment marker in page coordinates.
     */
    public DoubleValue getY() {
        return this.m_Y;
    }

    /**
     * Contains the ID number of the reviewer adding markup to the document.
     *
     * @return the ID number of the reviewer adding markup to the document.
     */
    public IntValue getReviewerID() {
        return this.m_ReviewerID;
    }

    /**
     * Specifies the index number assigned to a comment marker.
     *
     * @return the index number assigned to a comment marker.
     */
    public IntValue getMarkerIndex() {
        return this.m_MarkerIndex;
    }

    /**
     * Specifies when a comment was created.
     *
     * @return when a comment was created.
     */
    public DateValue getDate() {
        return this.m_Date;
    }

    /**
     * Specifies when a comment was last changed.
     *
     * @return when a comment was last changed.
     */
    public DateValue getEditDate() {
        return this.m_EditDate;
    }

    /**
     * Contains the comment text in string format for a shape.
     *
     * @return the comment text in string format for a shape.
     */
    public Str2Value getComment() {
        return this.m_Comment;
    }

    /**
     * Indicates the locale ID (LCID) of the language in which the cell formula, text, custom property, or comment was entered.
     *
     * @return the locale ID (LCID) of the language in which the cell formula, text, custom property, or comment was entered.
     */
    public IntValue getLangID() {
        return this.m_LangID;
    }

    static class AnnotationNode extends Node {
        // Private field
        private Annotation m_obj;

        /**
         *
         * @param obj    owning Annotation
         * @param parent parent node
         */
        AnnotationNode(Annotation obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        /**
         * Constructor delegating to the two‑argument version.
         *
         * @param obj owning Annotation
         */
        AnnotationNode(Annotation obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return this.m_obj.isDefault();
        }
    }
}
