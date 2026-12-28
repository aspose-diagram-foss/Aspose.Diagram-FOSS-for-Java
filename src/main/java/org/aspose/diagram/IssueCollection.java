package org.aspose.diagram;

/**
 * Issue collection.
 */
public class IssueCollection extends Collection<Issue> {

    private Node m_Node;

    /**
     * Constructs an IssueCollection with the given parent node.
     *
     * @param parent the parent {@link Node}
     */
    IssueCollection(Node parent) {
        this.m_Node = new IssueCollectionNode(this, parent);
    }

    /**
     * Gets the underlying {@link Node} that represents this collection.
     *
     * @return the node
     */
    Node getNode() {
        return this.m_Node;
    }

    /**
     * Gets the name of the node used for validation.
     *
     * @return the node name string
     */
    String getNodeName() {
        return ValidationConst.ISSUES;
    }

    /**
     * Adds the specified {@link Issue} to the collection.
     *
     * @param issue the issue to add
     * @return the index at which the issue was added
     */
    public int add(Issue issue) {
        issue.getNode().setParent(getNode());
        this.getInnerList().add(issue);
        int index = this.getInnerList().size() - 1;
        return index;
    }

    /**
     * Removes the specified {@link Issue} from the collection.
     *
     * @param issue the issue to remove
     */
    public void remove(Issue issue) {
        this.getInnerList().remove(issue);
    }

    /**
     * Internal node class used by {@link IssueCollection}.
     */
    static class IssueCollectionNode extends Node {

        private IssueCollection m_obj;

        /**
         * Constructs a new IssueCollectionNode.
         *
         * @param obj    the owning {@link IssueCollection}
         * @param parent the parent {@link Node}
         */
        IssueCollectionNode(IssueCollection obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        /**
         * Constructs a new IssueCollectionNode with no parent.
         *
         * @param obj the owning {@link IssueCollection}
         */
        IssueCollectionNode(IssueCollection obj) {
            this(obj, null);
        }

        /**
         * Indicates whether this node is the default node.
         *
         * @return {@code true} if default; otherwise {@code false}
         */
        @Override
        boolean isDefault() {
            return this.m_obj.isDefault();
        }
    }
}
