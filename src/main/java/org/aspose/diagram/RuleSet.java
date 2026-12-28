package org.aspose.diagram;

/**
 * Represents one set of diagram validation rules.
 */
public class RuleSet {

    // Private fields
    private long m_Id = ShareConst.LONG_DEFAULT;
    private String m_NameU = ShareConst.EMPTY;
    private String m_Name = ShareConst.EMPTY;
    private String m_Description = ShareConst.EMPTY;
    private int m_Enabled = ShareConst.BOOL_DEFAULT;
    private int m_RuleSetFlags = ShareConst.BOOL_DEFAULT;
    private RuleCollection m_Rules;
    private Node m_Node;

    RuleSet(Node parent) {
        this.m_Rules = new RuleCollection(getNode()); // passes current node (may be null)
        this.m_Node = new RuleSetNode(this, parent);
    }

    /**
     * Constructor.
     */
    public RuleSet() {
        this(null);
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return ValidationConst.RULE_SET;
    }

    /** Is default state of object */
    boolean isDefault() {
        return m_Id == ShareConst.LONG_DEFAULT &&
               m_NameU.equals(ShareConst.EMPTY) &&
               m_Name.equals(ShareConst.EMPTY) &&
               m_Description.equals(ShareConst.EMPTY) &&
               m_Enabled == ShareConst.BOOL_DEFAULT &&
               m_RuleSetFlags == ShareConst.BOOL_DEFAULT &&
               m_Rules.isDefault();
    }

    /**
     * Specifies the unique identifier of the validation rule set.
     *
     * @return the unique identifier of the validation rule set.
     */
    public long getID() {
        return m_Id;
    }

    /**
     * Sets the unique identifier of the validation rule set.
     *
     * @param value the new unique identifier of the validation rule set.
     */
    public void setID(long value) {
        this.m_Id = value;
    }

    /**
     * Specifies the universal name of the validation rule set.
     *
     * @return the universal name of the validation rule set.
     */
    public String getNameU() {
        return m_NameU;
    }

    /**
     * Sets the universal name of the validation rule set.
     *
     * @param value the new universal name of the validation rule set.
     */
    public void setNameU(String value) {
        this.m_NameU = value;
    }

    /**
     * Specifies the local name of the validation rule set. Defaults to NameU attribute value.
     *
     * @return the local name of the validation rule set. Defaults to NameU attribute value.
     */
    public String getName() {
        return m_Name;
    }

    /**
     * Sets the local name of the validation rule set. Defaults to NameU attribute value.
     *
     * @param value the new local name of the validation rule set. Defaults to NameU attribute value.
     */
    public void setName(String value) {
        this.m_Name = value;
    }

    /**
     * Specifies the description of the validation rule set that appears in the user interface. Default is an empty string.
     *
     * @return the description of the validation rule set that appears in the user interface. Default is an empty string.
     */
    public String getDescription() {
        return m_Description;
    }

    /**
     * Sets the description of the validation rule set that appears in the user interface. Default is an empty string.
     *
     * @param value the new description of the validation rule set that appears in the user interface. Default is an empty string.
     */
    public void setDescription(String value) {
        this.m_Description = value;
    }

    /**
     * Specifies whether the rules in the specified validation rule set are checked when validation is triggered for the current document. Default is True.
     *
     * @return the rules in the specified validation rule set are checked when validation is triggered for the current document. Default is True.
     */
    public int getEnabled() {
        return m_Enabled;
    }

    /**
     * Sets whether the rules in the specified validation rule set are checked when validation is triggered for the current document. Default is True.
     *
     * @param value the new rules in the specified validation rule set are checked when validation is triggered for the current document. Default is True.
     */
    public void setEnabled(int value) {
        this.m_Enabled = value;
    }

    /**
     * Specifies whether the rule set appears in the Rules to Check list.
     *
     * @return the rule set appears in the Rules to Check list.
     */
    public int getRuleSetFlags() {
        return m_RuleSetFlags;
    }

    /**
     * Sets whether the rule set appears in the Rules to Check list.
     *
     * @param value the new rule set appears in the Rules to Check list.
     */
    public void setRuleSetFlags(int value) {
        this.m_RuleSetFlags = value;
    }

    /**
     * Rule collection.
     *
     * @return rule collection.
     */
    public RuleCollection getRules() {
        return m_Rules;
    }

    /**
     * Nested class representing the node for this RuleSet.
     */
    static class RuleSetNode extends Node {
        private RuleSet m_obj;

        RuleSetNode(RuleSet obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        RuleSetNode(RuleSet obj) {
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
