package org.aspose.diagram;

class Reflection {

    // Private fields
    private Node m_Node;
    private SchemeColor m_schemeClr;
    private Color m_rgbClr;
    private int m_alpha;

    // Public fields
    int m_Direction;
    int m_Distance;       // in unit of EMUs
    int m_BlurRadius;     // in unit of EMUs
    boolean m_RotWithShape = true;

    private int m_kx, m_ky;
    private double m_sx, m_sy;

    private double m_stA;
    private double m_stPos;
    private double m_endA;
    private double m_endPos;
    private int m_fadeDir;

    // Public constructor
    Reflection(Node parent) {
        this.m_Node = new ReflectionNode(this, parent);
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

    /**
     * Gets and sets whether the shadow should rotate with the shape if the shape is rotated.
     */
    boolean isRotWithShape() {
        return m_RotWithShape;
    }

    void setRotWithShape(boolean value) {
        this.m_RotWithShape = value;
    }

    double getKx() {
        return UnitHelper.from60000ths(m_kx);
    }

    void setKx(double value) {
        this.m_kx = UnitHelper.to60000ths(value);
    }

    double getKy() {
        return UnitHelper.from60000ths(m_ky);
    }

    void setKy(double value) {
        this.m_ky = UnitHelper.to60000ths(value);
    }

    double getSx() {
        return m_sx;
    }

    void setSx(double value) {
        this.m_sx = value;
    }

    double getSy() {
        return m_sy;
    }

    void setSy(double value) {
        this.m_sy = value;
    }

    double getStA() {
        return m_stA;
    }

    void setStA(double value) {
        this.m_stA = value;
    }

    double getStPos() {
        return m_stPos;
    }

    void setStPos(double value) {
        this.m_stPos = value;
    }

    double getEndA() {
        return m_endA;
    }

    void setEndA(double value) {
        this.m_endA = value;
    }

    double getEndPos() {
        return m_endPos;
    }

    void setEndPos(double value) {
        this.m_endPos = value;
    }

    int getFadeDir() {
        return m_fadeDir;
    }

    void setFadeDir(int value) {
        this.m_fadeDir = value;
    }


    /** Is default state of object. */
    boolean isDefault() {
        // Always returns false
        return false;
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return VsdxConst.Themes.REFLECTION;
    }

    static class ReflectionNode extends Node {
        // Private field
        private Reflection m_obj;

        ReflectionNode(Reflection obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        ReflectionNode(Reflection obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }
    }
}
