package org.aspose.diagram;

/**
 * Specifies information about the validation rule that the parent validation issue pertains to.
 */
public class RuleInfo {
    // Private fields
    private long ruleSetID;
    private long ruleID;

    /**
     * Constructor.
     *
     * @param ruleSetID the rule set identifier
     * @param ruleID    the rule identifier
     */
    public RuleInfo(long ruleSetID, long ruleID) {
        this.ruleSetID = ruleSetID;
        this.ruleID = ruleID;
    }

    /**
     * Indicates whether this rule info represents the default rule.
     *
     * @return true if both identifiers equal ShareConst.LONG_DEFAULT
     */
    boolean isDefault() {
        return ruleSetID == ShareConst.LONG_DEFAULT && ruleID == ShareConst.LONG_DEFAULT;
    }

    /**
     * Specifies the unique identifier of the validation rule set that the parent issue pertains to.
     *
     * @return the rule set ID
     */
    public long getRuleSetId() {
        return ruleSetID;
    }

    /**
     * Sets the unique identifier of the validation rule set that the parent issue pertains to.
     *
     * @param value the new unique identifier of the validation rule set that the parent issue pertains to.
     */
    public void setRuleSetId(long value) {
        this.ruleSetID = value;
    }

    /**
     * Specifies the unique identifier of the validation rule that the parent issue pertains to.
     *
     * @return the rule ID
     */
    public long getRuleId() {
        return ruleID;
    }

    /**
     * Sets the unique identifier of the validation rule that the parent issue pertains to.
     *
     * @param value the new unique identifier of the validation rule that the parent issue pertains to.
     */
    public void setRuleId(long value) {
        this.ruleID = value;
    }
}
