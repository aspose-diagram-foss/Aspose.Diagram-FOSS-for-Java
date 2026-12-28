package org.aspose.diagram;

/**
 * Stores information about diagram validation for the document.
 */
public class Validation {

    // Private fields
    private ValidationProperties m_ValidationProperties = new ValidationProperties(ShareConst.dateDefault,
            ShareConst.BOOL_DEFAULT);
    private RuleSetCollection m_RuleSets;
    private IssueCollection m_Issues;
    private Node m_Node;

    /**
     */
    Validation(Node parent) {
        this.m_Node = new ValidationNode(this, parent);
        this.m_RuleSets = new RuleSetCollection(getNode());
        this.m_Issues = new IssueCollection(getNode());
    }


    /**
     * Gets the associated Node.
     */
    Node getNode() {
        return this.m_Node;
    }

    /**
     * Gets the node name used for validation.
     */
    String getNodeName() {
        return DiagramConst.VALIDATION;
    }

    /**
     * Indicates whether the validation object is in its default state.
     */
    boolean isDefault() {
        return this.m_ValidationProperties.isDefault()
                && this.m_RuleSets.isDefault()
                && this.m_Issues.isDefault();
    }



    /**
     * Includes a RuleSet element for each validation rule set in the document.
     *
     * @return includes a RuleSet element for each validation rule set in the document.
     */
    public RuleSetCollection getRuleSets() {
        return this.m_RuleSets;
    }

    /**
     * Contains all the Issue elements for the document.
     *
     * @return all the Issue elements for the document.
     */
    public IssueCollection getIssues() {
        return this.m_Issues;
    }

    /**
     * Encapsulates properties related to validation for the document.
     *
     * @return encapsulates properties related to validation for the document.
     */
    public ValidationProperties getValidationProperties() {
        return this.m_ValidationProperties;
    }


    /**
     * ValidationNode is a specialized Node used for validation hierarchy.
     */
    static class ValidationNode extends Node {

        // Private fields
        private Validation m_obj;

        /**
         */
        ValidationNode(Validation obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        /**
         */
        ValidationNode(Validation obj) {
            this(obj, null);
        }

        /**
         * Overrides Node.isDefault().
         */
        @Override
        boolean isDefault() {
            return this.m_obj.isDefault();
        }
    }
}
