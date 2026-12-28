package org.aspose.diagram;


/**
 * Specifies a color bound to a user's theme. As with all elements which define a color,
 * it is possible to apply a list of color transforms to the base color defined.
 */
class SchemeColor {

    // Private fields
    private Node m_Node;
    private int m_schemeClr;
    private Color m_rgbClr;
    private int m_alpha;
    private int m_satMod;
    private int m_lumMod;
    private int m_shade;
    private int m_tint;

    // Public constructor
    SchemeColor(Node parent) {
        m_Node = new SchemeColorNode(this, parent);
    }


    int getSchemeClr() {
        return m_schemeClr;
    }

    void setSchemeClr(int value) {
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

    int getSatMod() {
        return m_satMod;
    }

    void setSatMod(int value) {
        m_satMod = value;
    }

    int getLumMod() {
        return m_lumMod;
    }

    void setLumMod(int value) {
        m_lumMod = value;
    }

    int getShade() {
        return m_shade;
    }

    void setShade(int value) {
        m_shade = value;
    }

    int getTint() {
        return m_tint;
    }

    void setTint(int value) {
        m_tint = value;
    }


    /**
     * Is default state of object.
     */
    boolean isDefault() {
        return false;
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return VsdxConst.Themes.SCHEME_COLOR;
    }

    /**
     * Nested class representing the node for SchemeColor.
     */
    static class SchemeColorNode extends Node {

        private SchemeColor m_obj;

        // Public constructors

        SchemeColorNode(SchemeColor obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        SchemeColorNode(SchemeColor obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }
    }
}
