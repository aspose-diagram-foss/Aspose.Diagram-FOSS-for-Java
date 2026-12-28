package org.aspose.diagram;

/**
 * Represents a single validation issue in the document.
 */
public class Issue {

    // Private fields
    private long m_Id = ShareConst.LONG_DEFAULT;
    private int m_Ignored = ShareConst.BOOL_DEFAULT;
    private IssueTarget m_IssueTarget = new IssueTarget(0L, 0L);
    private RuleInfo m_RuleInfo = new RuleInfo(0L, 0L);
    private Node m_Node;

    // Public Constructors
    Issue(Node parent) {
        m_Node = new IssueNode(this, parent);
    }

    /**
     * Constructor
     */
    public Issue() {
        m_Node = new Node(ValidationConst.ISSUE);
    }


    /**
     * Gets the underlying Node.
     */
    Node getNode() {
        return m_Node;
    }

    /**
     * Gets the node name for this Issue.
     */
    String getNodeName() {
        return ValidationConst.ISSUE;
    }

    /**
     * Determines whether the object is in its default state.
     */
    boolean isDefault() {
        return m_Id == ShareConst.LONG_DEFAULT &&
               m_Ignored == ShareConst.BOOL_DEFAULT &&
               m_IssueTarget.isDefault() &&
               m_RuleInfo.isDefault();
    }

    /**
     * Specifies the unique identifier of the validation issue.
     *
     * @return the unique identifier of the validation issue.
     */
    public long getID() {
        return m_Id;
    }

    /**
     * Sets the unique identifier of the validation issue.
     *
     * @param value the new unique identifier of the validation issue.
     */
    public void setID(long value) {
        m_Id = value;
    }

    /**
     * Specifies whether the validation issue is currently ignored. The default is False.
     *
     * @return the validation issue is currently ignored. The default is False.
     */
    public int getIgnored() {
        return m_Ignored;
    }

    /**
     * Sets whether the validation issue is currently ignored. The default is False.
     *
     * @param value the new validation issue is currently ignored. The default is False.
     */
    public void setIgnored(int value) {
        m_Ignored = value;
    }

    /**
     * Depending on the target of the parent validation issue, specifies either the page,
     * or both the page and the shape, that the parent validation issue is associated with.
     * If the target of the parent validation issue is a document, IssueTarget specifies
     * neither a page nor a shape.
     *
     * @return depending on the target of the parent validation issue, specifies either the page, or both the page and the shape, that the parent validation issue is associated with. If the target of the parent validation issue is a document, IssueTarget specifies neither a page nor a shape.
     */
    public IssueTarget getIssueTarget() {
        return m_IssueTarget;
    }

    /**
     * Specifies information about the validation rule that the parent validation issue pertains to.
     *
     * @return information about the validation rule that the parent validation issue pertains to.
     */
    public RuleInfo getRuleInfo() {
        return m_RuleInfo;
    }

    static class IssueNode extends Node {

        // Private fields
        private Issue m_obj;

        // Public Constructors
        IssueNode(Issue obj, Node parent) {
            super(obj.getNodeName(), parent);
            m_obj = obj;
        }

        IssueNode(Issue obj) {
            this(obj, null);
        }

        // Public Properties
        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }

        // Protected Methods
        @Override
        protected String getInternalPath() {
            // String.format replaces C# String.Format
            return super.getInternalPath() + String.format(ShareConst.INDEX, m_obj.getID());
        }
    }
}
