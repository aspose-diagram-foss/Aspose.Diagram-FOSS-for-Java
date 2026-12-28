package org.aspose.diagram;

/**
 * Rule collection.
 */
public class RuleCollection extends Collection<Rule> {

    // Private field
    private Node m_parent;

    RuleCollection(Node parent) {
        this.m_parent = parent;
    }

    /**
     * Add the rule in the collection.
     *
     * @param rule the rule to add
     * @return the index at which the rule was added
     */
    public int add(Rule rule) {
        rule.getNode().setParent(this.m_parent);
        getInnerList().add(rule);
        int index = getInnerList().size() - 1;
        return index;
    }

    /**
     * Remove the rule from the collection.
     *
     * @param rule the rule to remove
     */
    public void remove(Rule rule) {
        getInnerList().remove(rule);
    }
}
