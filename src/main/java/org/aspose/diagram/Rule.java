package org.aspose.diagram;

/**
 * Represents a single validation rule in a diagram validation rule set.
 */
public class Rule {

    // Private fields
    private long m_Id = ShareConst.LONG_DEFAULT;
    private String m_NameU = ShareConst.EMPTY;
    private String m_Category = ShareConst.EMPTY;
    private String m_Description = ShareConst.EMPTY;
    private int m_RuleTarget = VisRuleTargetsValue.UNDEFINED;
    private Node m_Node;
    private int m_Ignored = ShareConst.BOOL_DEFAULT;
    private RuleValue m_RuleFilter = new RuleValue(ShareConst.EMPTY, ShareConst.EMPTY);
    private RuleValue m_RuleTest = new RuleValue(ShareConst.EMPTY, ShareConst.EMPTY);


    /**
     * Specifies the logical expression that determines whether the validation rule should be applied to a target object.
     *
     * @return the logical expression that determines whether the validation rule should be applied to a target object.
     */
    public RuleValue getRuleFilter() {
        return m_RuleFilter;
    }

    /**
     * Sets the logical expression that determines whether the validation rule should be applied to a target object.
     *
     * @param value the new logical expression that determines whether the validation rule should be applied to a target object.
     */
    public void setRuleFilter(RuleValue value) {
        this.m_RuleFilter = value;
    }

    /**
     * Specifies the logical expression that determines whether the target object satisfies the validation rule
     *
     * @return the logical expression that determines whether the target object satisfies the validation rule.
     */
    public RuleValue getRuleTest() {
        return m_RuleTest;
    }

    /**
     * Sets the logical expression that determines whether the target object satisfies the validation rule.
     *
     * @param value the new logical expression that determines whether the target object satisfies the validation rule.
     */
    public void setRuleTest(RuleValue value) {
        this.m_RuleTest = value;
    }


    Rule(Node parent) {
        this.m_Node = new RuleNode(this, parent);
    }

    /**
     * Constructor.
     */
    public Rule() {
        this(null);
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return ValidationConst.RULE;
    }

    /** Is default state of object */
    boolean isDefault() {
        return m_Id == ShareConst.LONG_DEFAULT &&
               m_NameU.equals(ShareConst.EMPTY) &&
               m_Category.equals(ShareConst.EMPTY) &&
               m_Description.equals(ShareConst.EMPTY) &&
               m_RuleTarget == VisRuleTargetsValue.UNDEFINED &&
               m_Ignored == ShareConst.BOOL_DEFAULT;
    }


    /**
     * Specifies the unique identifier of the validation rule.
     *
     * @return the unique identifier of the validation rule.
     */
    public long getID() {
        return m_Id;
    }

    /**
     * Sets the unique identifier of the validation rule.
     *
     * @param value the new unique identifier of the validation rule.
     */
    public void setID(long value) {
        this.m_Id = value;
    }

    /**
     * Specifies the universal name of the validation rule.
     *
     * @return the universal name of the validation rule.
     */
    public String getNameU() {
        return m_NameU;
    }

    /**
     * Sets the universal name of the validation rule.
     *
     * @param value the new universal name of the validation rule.
     */
    public void setNameU(String value) {
        this.m_NameU = value;
    }

    /**
     * Specifies the text displayed in the Category column of the Issues window. Default is an empty string.
     *
     * @return the text displayed in the Category column of the Issues window. Default is an empty string.
     */
    public String getCategory() {
        return m_Category;
    }

    /**
     * Sets the text displayed in the Category column of the Issues window. Default is an empty string.
     *
     * @param value the new text displayed in the Category column of the Issues window. Default is an empty string.
     */
    public void setCategory(String value) {
        this.m_Category = value;
    }

    /**
     * the description of the validation rule that appears in the user interface. Default is "Unknown".
     *
     * @return the description of the validation rule that appears in the user interface. Default is "Unknown".
     */
    public String getDescription() {
        return m_Description;
    }

    /**
     * Sets the description.
     *
     * @param value the new description of the validation rule that appears in the user interface. Default is "Unknown".
     */
    public void setDescription(String value) {
        this.m_Description = value;
    }

    /**
     * Specifies the type of object to which the validation rule applies.
     *
     * @return the type of object to which the validation rule applies.
     */
    public int getRuleTarget() {
        return m_RuleTarget;
    }

    /**
     * Sets the type of object to which the validation rule applies.
     *
     * @param value the new type of object to which the validation rule applies.
     */
    public void setRuleTarget(int value) {
        this.m_RuleTarget = value;
    }

    /**
     * Specifies whether the validation rule is currently ignored. Default is False.
     *
     * @return the validation rule is currently ignored. Default is False.
     */
    public int getIgnored() {
        return m_Ignored;
    }

    /**
     * Sets whether the validation rule is currently ignored. Default is False.
     *
     * @param value the new validation rule is currently ignored. Default is False.
     */
    public void setIgnored(int value) {
        this.m_Ignored = value;
    }

    static class RuleNode extends Node {
        private Rule m_obj;

        RuleNode(Rule obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        RuleNode(Rule obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }

        @Override
        protected String getInternalPath() {
            return super.getInternalPath() + String.format(ShareConst.INDEX, m_obj.getID());
        }
    }
}
