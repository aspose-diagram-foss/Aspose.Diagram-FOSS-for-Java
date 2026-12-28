package org.aspose.diagram;

/**
 * Contains the LayerMember element, which specifies each layer to which the shape is assigned.
 */
public class LayerMem implements Cloneable {
    // Private fields
    private int m_Del = ShareConst.BoolDefault;
    private Node m_Node;
    private Str2Value m_LayerMember = new Str2Value(ShareConst.Empty);

    LayerMem(Node parent) {
        m_Node = new LayerMemNode(this, parent);
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return DGConst.LayerMemConst.LAYER_MEM;
    }

    boolean isDefault() {
        return m_Del == ShareConst.BoolDefault && m_LayerMember.isDefault();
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
     * Specifies the layer or layers to which the shape is assigned. Layer assignment is specified based on the zero-based index of layers for the page. If a shape is assigned to more than one layer, each layer index appears separated by a semicolon.
     *
     * @return the layer or layers to which the shape is assigned. Layer assignment is specified based on the zero-based index of layers for the page. If a shape is assigned to more than one layer, each layer index appears separated by a semicolon.
     */
    public Str2Value getLayerMember() {
        return m_LayerMember;
    }

    // Clone method
    @Override
    public Object clone() {
        LayerMem copy = new LayerMem(getNode());
        copy.m_LayerMember = new Str2Value(ShareConst.Empty);
        copy.m_LayerMember = (Str2Value) this.m_LayerMember.clone();
        copy.m_Del = this.m_Del;
        return copy;
    }

    // Nested class
    static class LayerMemNode extends Node {
        private LayerMem m_obj;

        LayerMemNode(LayerMem obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        LayerMemNode(LayerMem obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }
    }
}
