package org.aspose.diagram;

import java.awt.Color;

/**
 * Specifies an Outer Shadow Effect.
 */
class OuterShdw {
    // Private fields
    private Node m_Node;
    private SchemeColor m_schemeClr;
    private Color m_rgbClr;
    private int m_alpha;
    int m_Direction;
    int m_Distance;
    int m_BlurRadius;
    boolean m_RotWithShape = true;
    private int m_kx, m_ky;
    private double m_sx, m_sy;

    // Public Constructors
    OuterShdw(Node parent) {
        m_Node = new OuterShdwNode(this, parent);
        m_schemeClr = new SchemeColor(getNode());
    }


    SchemeColor getSchemeColor() {
        return m_schemeClr;
    }

    void setSchemeColor(SchemeColor value) {
        m_schemeClr = value;
    }

    Color getRgbClr() {
        return m_rgbClr;
    }

    void setRgbClr(Color value) {
        m_rgbClr = value;
    }

    int getAlpha() {
        return m_alpha;
    }

    void setAlpha(int value) {
        m_alpha = value;
    }

    /**
     * Gets and sets how far to offset the shadow, in unit of pt.
     */
    double getDistance() {
        return UnitHelper.emuToPt(m_Distance);
    }

    void setDistance(double value) {
        m_Distance = UnitHelper.ptToEmu(value);
    }

    /**
     * Gets and sets the blur radius, in unit of points.
     */
    double getBlur() {
        return UnitHelper.emuToPt(m_BlurRadius);
    }

    void setBlur(double value) {
        m_BlurRadius = UnitHelper.ptToEmu(value);
    }

    /**
     * Gets and sets the direction to offset the shadow.
     */
    double getDir() {
        return UnitHelper.from60000ths(m_Direction);
    }

    void setDir(double value) {
        m_Direction = UnitHelper.to60000ths(value);
    }

    /**
     * Gets and sets whether the shadow should rotate with the shape if the shape is rotated.
     */
    boolean isRotWithShape() {
        return m_RotWithShape;
    }

    void setRotWithShape(boolean value) {
        m_RotWithShape = value;
    }

    double getKx() {
        return UnitHelper.from60000ths(m_kx);
    }

    void setKx(double value) {
        m_kx = UnitHelper.to60000ths(value);
    }

    double getKy() {
        return UnitHelper.from60000ths(m_ky);
    }

    void setKy(double value) {
        m_ky = UnitHelper.to60000ths(value);
    }

    double getSx() {
        return m_sx;
    }

    void setSx(double value) {
        m_sx = value;
    }

    double getSy() {
        return m_sy;
    }

    void setSy(double value) {
        m_sy = value;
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
        return VsdxConst.Themes.OUTER_SHDW;
    }

    /**
     */
    static class OuterShdwNode extends Node {
        // Private fields
        private OuterShdw m_obj;

        // Public Constructors
        OuterShdwNode(OuterShdw obj, Node parent) {
            super(obj.getNodeName(), parent);
            m_obj = obj;
        }

        OuterShdwNode(OuterShdw obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }

    }
}
