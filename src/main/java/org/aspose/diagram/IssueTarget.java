package org.aspose.diagram;

/**
 * Depending on the target of the parent validation issue, specifies either the page,
 * or both the page and the shape, that the parent validation issue is associated with.
 * If the target of the parent validation issue is a document, IssueTarget specifies
 * neither a page nor a shape.
 */
public class IssueTarget {

    // Private fields
    private long pageID;
    private long shapeID;

    /**
     * Constructor.
     *
     * @param pageID  the page identifier
     * @param shapeID the shape identifier
     */
    public IssueTarget(long pageID, long shapeID) {
        this.pageID = pageID;
        this.shapeID = shapeID;
    }

    boolean isDefault() {
        return pageID == ShareConst.LONG_DEFAULT && shapeID == ShareConst.LONG_DEFAULT;
    }

    /**
     * Specifies the unique identifier of the page that is associated with the parent validation issue.
     * If the target is the document, the PageId value can be 0xFFFFFFFF.
     *
     * @return the page identifier
     */
    public long getPageId() {
        return pageID;
    }

    /**
     * Sets the unique identifier of the page that is associated with the parent validation issue.
     *
     * @param pageId the page identifier to set
     */
    public void setPageId(long pageId) {
        this.pageID = pageId;
    }

    /**
     * Specifies the unique identifier of the shape that is associated with the parent validation issue.
     * If the target is the document or a page, the ShapeId value can be 0xFFFFFFFF.
     *
     * @return the shape identifier
     */
    public long getShapeId() {
        return shapeID;
    }

    /**
     * Sets the unique identifier of the shape that is associated with the parent validation issue.
     *
     * @param shapeId the shape identifier to set
     */
    public void setShapeId(long shapeId) {
        this.shapeID = shapeId;
    }
}
