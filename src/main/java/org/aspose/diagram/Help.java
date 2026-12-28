package org.aspose.diagram;

/**
 * Contains elements specifying the Shape element's Help file topic and copyright information.
 */
public class Help {

    // Private fields
    private int m_Del = ShareConst.BOOL_DEFAULT;
    private Node m_Node;
    private Str2Value m_HelpTopic = new Str2Value(ShareConst.EMPTY);
    private Str2Value m_Copyright = new Str2Value(ShareConst.EMPTY);

    Help(Node parent) {
        m_Node = new HelpNode(this, parent);
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return DGConst.HelpConst.HELP;
    }

    boolean isDefault() {
        return m_Del == ShareConst.BOOL_DEFAULT &&
               m_HelpTopic.isDefault() &&
               m_Copyright.isDefault();
    }

    /**
     * A flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     *
     * @return a flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     */
    public int getDel() {
        return m_Del;
    }

    /**
     * Sets the flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     *
     * @param value the new flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     */
    public void setDel(int value) {
        m_Del = value;
    }

    /**
     * Specifies the Shape element's Help topic ID.
     *
     * @return the Shape element's Help topic ID.
     */
    public Str2Value getHelpTopic() {
        return m_HelpTopic;
    }

    /**
     * Contains a string representing a human-readable copyright statement.
     *
     * @return a string representing a human-readable copyright statement.
     */
    public Str2Value getCopyright() {
        return m_Copyright;
    }

    /**
     * Internal class HelpNode : Node
     */
    static class HelpNode extends Node {
        private Help m_obj;

        HelpNode(Help obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        HelpNode(Help obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }
    }
}
