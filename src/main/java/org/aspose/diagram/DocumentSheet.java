package org.aspose.diagram;

/**
 * Specifies a document's ShapeSheet structure.
 */
public class DocumentSheet {

    // Private fields
    private String m_Name = ShareConst.EMPTY;
    private String m_NameU = ShareConst.EMPTY;
    private Guid m_UniqueID = Guid.EMPTY;
    private StyleSheet m_LineStyle;
    private StyleSheet m_FillStyle;
    private StyleSheet m_TextStyle;
    private Node m_Node;

    private DocProps m_DocProps;
    private ScratchCollection m_Scratchs;
    private ConnectionCollection m_Connections;
    private ConnectionABCDCollection m_ConnectionABCDs;
    private UserCollection m_Users;
    private PropCollection m_Props;
    private HyperlinkCollection m_Hyperlinks;
    private ReviewerCollection m_Reviewers;
    private AnnotationCollection m_Annotations;
    private Foreign m_Foreign;
    private ForeignData m_ForeignData;

    /**
     */
    DocumentSheet(Node parent) {
        this.m_Node = new DocumentSheetNode(this, parent);
        init();
    }


    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return DocumentSheetConst.DOCUMENT_SHEET;
    }

    boolean isDefault() {
        return m_Name.equals(ShareConst.EMPTY) &&
               m_NameU.equals(ShareConst.EMPTY) &&
               m_UniqueID.equals(Guid.EMPTY) &&
               m_LineStyle == null &&
               m_FillStyle == null &&
               m_TextStyle == null &&
               m_DocProps.isDefault() &&
               m_Scratchs.isDefault() &&
               m_Connections.isDefault() &&
               m_ConnectionABCDs.isDefault() &&
               m_Users.isDefault() &&
               m_Props.isDefault() &&
               m_Hyperlinks.isDefault() &&
               m_Reviewers.isDefault() &&
               m_Annotations.isDefault() &&
               m_Foreign.isDefault() &&
               m_ForeignData.isDefault();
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
     * A GUID (globally unique identifier) identifying the shape.
     *
     * @return a GUID (globally unique identifier) identifying the shape.
     */
    public Guid getUniqueID() {
        return m_UniqueID;
    }

    /**
     * Sets the GUID (globally unique identifier) identifying the shape.
     *
     * @param value the new GUID (globally unique identifier) identifying the shape.
     */
    public void setUniqueID(Guid value) {
        m_UniqueID = value;
    }

    /**
     * Contains elements that control the document's preview quality, scope, and output format.
     *
     * @return elements that control the document's preview quality, scope, and output format.
     */
    public DocProps getDocProps() {
        return m_DocProps;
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
     * Contains elements that contain identifying information about a document reviewer.
     *
     * @return elements that contain identifying information about a document reviewer.
     */
    public ReviewerCollection getReviewers() {
        return m_Reviewers;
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
     * Contains a MIME (Multipurpose Internet Mail Extensions) encoded BLOB of picture data, such as Windows metafile, bitmap, or OLE data.
     *
     * @return a MIME (Multipurpose Internet Mail Extensions) encoded BLOB of picture data, such as Windows metafile, bitmap, or OLE data.
     */
    public ForeignData getForeignData() {
        return m_ForeignData;
    }


    /**
     * Contains elements specifying the width and height of an object from another program used in a Microsoft Visio document. Also includes elements specifying the distance the object's image is offset within its borders.
     *
     * @return elements specifying the width and height of an object from another program used in a Microsoft Visio document. Also includes elements specifying the distance the object's image is offset within its borders.
     */
    public Foreign getForeign() {
        return m_Foreign;
    }


    Diagram getDiagram() {
        Diagram.DiagramNode diagramNode =
                (Diagram.DiagramNode) this.getNode().getParent();
        return (Diagram) diagramNode.getObj();
    }



    private void init() {
        m_DocProps = new DocProps(getNode());
        m_Scratchs = new ScratchCollection(getNode());
        m_Connections = new ConnectionCollection(getNode());
        m_ConnectionABCDs = new ConnectionABCDCollection(getNode());
        m_Users = new UserCollection(getNode());
        m_Props = new PropCollection(getNode());
        m_Hyperlinks = new HyperlinkCollection(getNode());
        m_Reviewers = new ReviewerCollection(getNode());
        m_Annotations = new AnnotationCollection(getNode());
        m_Foreign = new Foreign(getNode());
        m_ForeignData = new ForeignData(getNode());
    }


    /**
     */
    static class DocumentSheetNode extends Node {
        private DocumentSheet m_obj;

        /**
         */
        DocumentSheetNode(DocumentSheet obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        /**
         */
        DocumentSheetNode(DocumentSheet obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }
    }
}
