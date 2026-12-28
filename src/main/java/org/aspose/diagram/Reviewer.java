package org.aspose.diagram;

/**
 * Contains elements that contain identifying information about a document reviewer.
 */
public class Reviewer {

    // Private fields
    private int m_Del = ShareConst.BOOL_DEFAULT;
    private int m_IX = ShareConst.INT_DEFAULT;
    private Node m_Node;
    private Str2Value m_Name = new Str2Value(ShareConst.EMPTY);
    private Str2Value m_Initials = new Str2Value(ShareConst.EMPTY);
    private ColorValue m_Color = new ColorValue(ShareConst.EMPTY, MeasureConst.UNDEFINED);
    private IntValue m_ReviewerID = new IntValue(ShareConst.INT_DEFAULT, MeasureConst.UNDEFINED);
    private IntValue m_CurrentIndex = new IntValue(ShareConst.INT_DEFAULT, MeasureConst.UNDEFINED);

    // Public Constructors
    /**
     * Constructor.
     */
    public Reviewer() {
        this(null);
    }

    Reviewer(Node parent) {
        m_Node = new ReviewerNode(this, parent);
    }

    /**
     * Gets the underlying Node.
     */
    Node getNode() {
        return m_Node;
    }

    /**
     * Gets the node name.
     */
    String getNodeName() {
        return DGConst.ReviewerConst.REVIEWER;
    }

    /**
     * Is default state of object
     */
    boolean isDefault() {
        return m_Del == ShareConst.BOOL_DEFAULT &&
               m_IX == ShareConst.INT_DEFAULT &&
               m_Name.isDefault() &&
               m_Initials.isDefault() &&
               m_Color.isDefault() &&
               m_ReviewerID.isDefault() &&
               m_CurrentIndex.isDefault();
    }

    // Public properties

    /**
     * The zero-based index of the element within its parent element.
     *
     * @return the zero-based index of the element within its parent element.
     */
    public int getIX() {
        return m_IX;
    }

    /**
     * Sets the zero-based index of the element within its parent element.
     *
     * @param value the new zero-based index of the element within its parent element.
     */
    public void setIX(int value) {
        m_IX = value;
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
     * Name element specifies the name of a document reviewer.
     *
     * @return name element specifies the name of a document reviewer.
     */
    public Str2Value getName() {
        return m_Name;
    }

    /**
     * Contains the initials of a document reviewer.
     *
     * @return the initials of a document reviewer.
     */
    public Str2Value getInitials() {
        return m_Initials;
    }

    /**
     * Color element specifies an RGB value representing the color assigned to a document reviewer's markup.
     *
     * @return color element specifies an RGB value representing the color assigned to a document reviewer's markup.
     */
    public ColorValue getColor() {
        return m_Color;
    }

    /**
     * Contains the ID number of the reviewer adding markup to the document.
     *
     * @return the ID number of the reviewer adding markup to the document.
     */
    public IntValue getReviewerID() {
        return m_ReviewerID;
    }

    /**
     * Indicates the value of the MarkerIndex element that will be added when the current reviewer adds another comment to the document.
     *
     * @return the value of the MarkerIndex element that will be added when the current reviewer adds another comment to the document.
     */
    public IntValue getCurrentIndex() {
        return m_CurrentIndex;
    }

    static class ReviewerNode extends Node {

        private Reviewer m_obj;

        ReviewerNode(Reviewer obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        ReviewerNode(Reviewer obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }

        @Override
        protected String getInternalPath() {
            return super.getInternalPath() + String.format(ShareConst.INDEX, m_obj.getIX());
        }
    }
}
