package org.aspose.diagram;

/**
 * Specifies a set of twelve color properties, as specified in [ISO/IEC29500-1:2011] section 20.1.6.2, and one additional color property extension, as specified in [ISO/IEC29500-1:2011] section 18.2.10.
 */
class ColorScheme {
    // private static field (original name preserved)
    private static ColorScheme COLORSCHEME0;

    // Private fields
    private Node m_Node;
    private String m_name;
    private int m_SchemeID;
    private Guid m_SchemeGUID;

    private Color m_dk1;
    private Color m_lt1;
    private Color m_dk2;
    private Color m_lt2;
    private Color m_accent1;
    private Color m_accent2;
    private Color m_accent3;
    private Color m_accent4;
    private Color m_accent5;
    private Color m_accent6;
    private Color m_hlink;
    private Color m_folHlink;
    private Color m_bkgnd;

    private VariationColorSchemeCollection m_VariationColorSchemeLst;

    // Helper for Guid.Empty equivalent
    private static final Guid GUID_EMPTY = Guid.EMPTY;

    ColorScheme(Node parent) {
        this.m_Node = new ColorSchemeNode(this, parent);
        this.m_VariationColorSchemeLst = new VariationColorSchemeCollection(getNode());
    }

    // ----- Properties -----
    String getName() {
        return m_name;
    }

    void setName(String value) {
        this.m_name = value;
    }

    int getSchemeID() {
        return m_SchemeID;
    }

    void setSchemeID(int value) {
        this.m_SchemeID = value;
    }

    Guid getSchemeGUID() {
        return m_SchemeGUID;
    }

    void setSchemeGUID(Guid value) {
        this.m_SchemeGUID = value;
    }

    Color getDk1() {
        return m_dk1;
    }

    void setDk1(Color value) {
        this.m_dk1 = value;
    }

    Color getLt1() {
        return m_lt1;
    }

    void setLt1(Color value) {
        this.m_lt1 = value;
    }

    Color getDk2() {
        return m_dk2;
    }

    void setDk2(Color value) {
        this.m_dk2 = value;
    }

    Color getLt2() {
        return m_lt2;
    }

    void setLt2(Color value) {
        this.m_lt2 = value;
    }

    Color getAccent1() {
        return m_accent1;
    }

    void setAccent1(Color value) {
        this.m_accent1 = value;
    }

    Color getAccent2() {
        return m_accent2;
    }

    void setAccent2(Color value) {
        this.m_accent2 = value;
    }

    Color getAccent3() {
        return m_accent3;
    }

    void setAccent3(Color value) {
        this.m_accent3 = value;
    }

    Color getAccent4() {
        return m_accent4;
    }

    void setAccent4(Color value) {
        this.m_accent4 = value;
    }

    Color getAccent5() {
        return m_accent5;
    }

    void setAccent5(Color value) {
        this.m_accent5 = value;
    }

    Color getAccent6() {
        return m_accent6;
    }

    void setAccent6(Color value) {
        this.m_accent6 = value;
    }

    Color getHlink() {
        return m_hlink;
    }

    void setHlink(Color value) {
        this.m_hlink = value;
    }

    Color getFolHlink() {
        return m_folHlink;
    }

    void setFolHlink(Color value) {
        this.m_folHlink = value;
    }

    Color getBkgnd() {
        return m_bkgnd;
    }

    void setBkgnd(Color value) {
        this.m_bkgnd = value;
    }

    VariationColorSchemeCollection getVariationColorSchemeLst() {
        return m_VariationColorSchemeLst;
    }

    /**
     * Is default state of object
     */
    boolean isDefault() {
        return m_name == null
                && m_SchemeID == 0
                && (m_SchemeGUID == null || m_SchemeGUID.equals(GUID_EMPTY))
                && m_dk1 == null
                && m_lt1 == null
                && m_dk2 == null
                && m_lt2 == null
                && m_accent1 == null
                && m_accent2 == null
                && m_accent3 == null
                && m_accent4 == null
                && m_accent5 == null
                && m_accent6 == null
                && m_hlink == null
                && m_folHlink == null
                && m_bkgnd == null;
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return VsdxConst.Themes.CLR_SCHEME;
    }

    // ----- Nested class -----
    static class ColorSchemeNode extends Node {
        private ColorScheme m_obj;

        ColorSchemeNode(ColorScheme obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        ColorSchemeNode(ColorScheme obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }

        @Override
        protected String getInternalPath() {
            return super.getInternalPath() + String.format(ShareConst.Index, m_obj.getSchemeID());
        }
    }
}
