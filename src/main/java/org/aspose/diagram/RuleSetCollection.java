package org.aspose.diagram;

/** RuleSet collection. */
public class RuleSetCollection extends Collection<RuleSet> {
    // Private field
    private Node m_Node;

    RuleSetCollection(Node parent) {
        this.m_Node = new RuleSetCollectionNode(this, parent);
    }

    Node getNode() {
        return this.m_Node;
    }

    String getNodeName() {
        return ValidationConst.RULE_SETS;
    }

    /** Add the ruleSet in the collection. */
    public int add(RuleSet ruleSet) {
        ruleSet.getNode().setParent(getNode());
        getInnerList().add(ruleSet);
        int index = getInnerList().size() - 1;
        return index;
    }

    /** Remove the ruleSet from the collection. */
    public void remove(RuleSet ruleSet) {
        getInnerList().remove(ruleSet);
    }

    static class RuleSetCollectionNode extends Node {
        private RuleSetCollection m_obj;

        RuleSetCollectionNode(RuleSetCollection obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        RuleSetCollectionNode(RuleSetCollection obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }
    }
}
