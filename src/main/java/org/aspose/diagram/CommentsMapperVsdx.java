package org.aspose.diagram;

/**
 * Mapper for Windows Collection class (Vsdx).
 */
class CommentsMapperVsdx extends VsdxMapper {
    // Private fields
    private Diagram m_Diagram;

    // Public Constructors
    CommentsMapperVsdx(Diagram diagram, VsdxXmlHelper xmlHelper) {
        super(diagram.getNode(), xmlHelper);
        this.m_Diagram = diagram;
    }

    // Protected methods
    @Override
    protected void readChildElements() throws Exception {
        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readElement(element, getNode().getNodeName())) {
            switch (element.getValue()) {
                case "AuthorList":
                    loadAuthor();
                    break;
                case "CommentList":
                    loadComment();
                    break;
                default:
                    // No action for other elements
                    break;
            }
        }
    }

    // Load
    void loadComment() throws Exception {
        new CommentMapperVsdx(this.m_Diagram, getXmlHelperR()).load();
    }

    void loadAuthor() throws Exception {
        new CommentMapperVsdx(this.m_Diagram, getXmlHelperR()).load();
    }
}
