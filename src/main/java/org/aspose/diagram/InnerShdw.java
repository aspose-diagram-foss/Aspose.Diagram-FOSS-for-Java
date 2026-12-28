package org.aspose.diagram;

/**
 */
class InnerShdw {
    // Private fields
    private Node m_Node;
    private SchemeColor m_schemeClr;
    private Color m_rgbClr;
    private int m_alpha;

    int m_BlurRadius;
    int m_Direction;
    int m_Distance;

    // Public constructor
    InnerShdw(Node parent) {
        this.m_Node = new InnerShdwNode(this, parent);
        this.m_schemeClr = new SchemeColor(getNode());
    }


    SchemeColor getSchemeColor() {
        return m_schemeClr;
    }

    void setSchemeColor(SchemeColor value) {
        this.m_schemeClr = value;
    }

    Color getRgbClr() {
        return m_rgbClr;
    }

    void setRgbClr(Color value) {
        this.m_rgbClr = value;
    }

    int getAlpha() {
        return m_alpha;
    }

    void setAlpha(int value) {
        this.m_alpha = value;
    }

    /**
     * Gets and sets how far to offset the shadow, in unit of pt.
     */
    double getDistance() {
        return UnitHelper.emuToPt(m_Distance);
    }

    void setDistance(double value) {
        this.m_Distance = UnitHelper.ptToEmu(value);
    }

    /**
     * Gets and sets the blur radius, in unit of points.
     */
    double getBlur() {
        return UnitHelper.emuToPt(m_BlurRadius);
    }

    void setBlur(double value) {
        this.m_BlurRadius = UnitHelper.ptToEmu(value);
    }

    /**
     * Gets and sets the direction to offset the shadow.
     */
    double getDir() {
        return UnitHelper.from60000ths(m_Direction);
    }

    void setDir(double value) {
        this.m_Direction = UnitHelper.to60000ths(value);
    }

    boolean isDefault() {
        // Original implementation always returns false
        return false;
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return VsdxConst.Themes.INNER_SHDW;
    }

    /**
     * Internal class representing the node for InnerShdw.
     */
    static class InnerShdwNode extends Node {
        // Private field
        private InnerShdw m_obj;

        InnerShdwNode(InnerShdw obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        InnerShdwNode(InnerShdw obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }

    }
}
