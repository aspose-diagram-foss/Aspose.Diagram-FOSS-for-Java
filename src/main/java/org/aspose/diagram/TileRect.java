package org.aspose.diagram;

/// <summary>
/// This element specifies a lin in the gradFill.
/// </summary>
class TileRect {

    // Private fields
    private Node m_Node;
    private int m_l;
    private int m_t;
    private int m_r;
    private int m_b;

    // Public properties

    int getL() {
        return m_l;
    }

    void setL(int value) {
        m_l = value;
    }

    int getT() {
        return m_t;
    }

    void setT(int value) {
        m_t = value;
    }

    int getR() {
        return m_r;
    }

    void setR(int value) {
        m_r = value;
    }

    int getB() {
        return m_b;
    }

    void setB(int value) {
        m_b = value;
    }


    /**
     * Is default state of object
     */
    boolean isDefault() {
        return false;
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return VsdxConst.Themes.TILE_RECT;
    }
}
