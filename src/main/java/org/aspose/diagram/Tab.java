package org.aspose.diagram;

/**
 * Contains a collection of Tab elements.
 */
public class Tab implements Cloneable {

    private int m_Del = ShareConst.BOOL_DEFAULT;
    private int m_IX = ShareConst.INT_DEFAULT;
    private Node m_Node;
    private DoubleValue m_Position = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private Alignment m_Alignment = new Alignment(AlignmentValue.UNDEFINED);
    private StrValue m_Leader = new StrValue(ShareConst.EMPTY);

    Tab(Node parent) {
        this.m_Node = new TabNode(this, parent);
        this.m_Position = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
        this.m_Alignment = new Alignment(AlignmentValue.UNDEFINED);
    }

    Node getNode() {
        return this.m_Node;
    }

    String getNodeName() {
        return DGConst.TabsConst.TAB;
    }

    boolean isDefault() {
        return this.m_Del == ShareConst.BOOL_DEFAULT &&
               this.m_IX == ShareConst.INT_DEFAULT &&
               this.m_Leader.isDefault();
    }

    /**
     * The zero-based index of the element within its parent element.
     *
     * @return the zero-based index of the element within its parent element.
     */
    public int getIX() {
        return this.m_IX;
    }

    /**
     * Sets the zero-based index of the element within its parent element.
     *
     * @param value the new zero-based index of the element within its parent element.
     */
    public void setIX(int value) {
        this.m_IX = value;
    }

    /**
     * A flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     *
     * @return a flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     */
    public int getDel() {
        return this.m_Del;
    }

    /**
     * Sets the flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     *
     * @param value the new flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     */
    public void setDel(int value) {
        this.m_Del = value;
    }

    /**
     * Specifies the position of a tab stop.
     *
     * @return the position of a tab stop.
     */
    public DoubleValue getPosition() {
        return this.m_Position;
    }

    /**
     * Sets the position of a tab stop.
     *
     * @param value the new position of a tab stop.
     */
    public void setPosition(DoubleValue value) {
        this.m_Position = value;
    }

    /**
     * Specifies the tab alignment.
     *
     * @return the tab alignment.
     */
    public Alignment getAlignment() {
        return this.m_Alignment;
    }

    /**
     * Sets the tab alignment.
     *
     * @param value the new tab alignment.
     */
    public void setAlignment(Alignment value) {
        this.m_Alignment = value;
    }

    /**
     * Specified the leader.
     *
     * @return specified the leader.
     */
    public StrValue getLeader() {
        return this.m_Leader;
    }

    /**
     * Sets the leader.
     *
     * @param value the new leader.
     */
    public void setLeader(StrValue value) {
        this.m_Leader = value;
    }

    @Override
    public Object clone() {
        Object copy;
        try {
            copy = super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
        CloneHelper.createDeepCopy(copy);
        return copy;
    }

    /**
     * Internal class representing the node for a Tab.
     */
    static class TabNode extends Node {
        private Tab m_obj;

        TabNode(Tab obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        TabNode(Tab obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return this.m_obj.isDefault();
        }

        @Override
        protected String getInternalPath() {
            return super.getInternalPath() + String.format(ShareConst.INDEX, this.m_obj.getIX());
        }
    }
}
