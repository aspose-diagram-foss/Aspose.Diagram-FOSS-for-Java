package org.aspose.diagram;

/**
 * This element specifies a gradient color fill. The properties of this class are read from theme{n}.xml
 */
class GradFill extends FillStyle {
    // Private fields
    private Node m_Node;
    private int m_flip;
    private int m_rotWithShape;
    private GsLst m_gsLst;
    private Lin m_lin;
    private int m_path;
    private TileRect m_tileRect;

    // Public constructor
    GradFill(Node parent) {
        this.m_Node = new GradFillNode(this, parent);
        this.m_gsLst = new GsLst(getNode());
    }


    int getFlip() {
        return m_flip;
    }

    void setFlip(int value) {
        this.m_flip = value;
    }

    int getRotWithShape() {
        return m_rotWithShape;
    }

    void setRotWithShape(int value) {
        this.m_rotWithShape = value;
    }

    GsLst getGsLst() {
        return m_gsLst;
    }

    Lin getLin() {
        return m_lin;
    }

    void setLin(Lin value) {
        this.m_lin = value;
    }

    int getPath() {
        return m_path;
    }

    void setPath(int value) {
        this.m_path = value;
    }

    TileRect getTileRect() {
        return m_tileRect;
    }

    void setTileRect(TileRect value) {
        this.m_tileRect = value;
    }

    boolean isDefault() {
        return false;
    }

    @Override
    Node getNode() {
        return m_Node;
    }

    @Override
    String getNodeName() {
        return VsdxConst.Themes.GRAD_FILL;
    }

    /**
     */
    static class GradFillNode extends Node {
        // Private fields
        private GradFill m_obj;

        // Constructors
        GradFillNode(GradFill obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        GradFillNode(GradFill obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }

        @Override
        protected String getInternalPath() {
            return super.getInternalPath() + String.format(ShareConst.Index, m_obj.getIX());
        }
    }
}
