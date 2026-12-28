package org.aspose.diagram;

/**
 * Specifies a set of six font properties, as specified in [ISO/IEC29500-1:2011] section 20.1.4.1.18.
 */
class FontScheme {

    private Node m_Node;
    private String m_name;
    private int m_SchemeID;
    private Guid m_SchemeGUID;

    private MajorFontCollection m_majorFont;
    private MinorFontCollection m_minorFont;

    /**
     * Constructs a FontScheme with the given parent node.
     *
     * @param parent the parent {@link Node}
     */
    FontScheme(Node parent) {
        this.m_Node = new FontSchemeNode(this, parent);
        this.m_majorFont = new MajorFontCollection(getNode());
        this.m_minorFont = new MinorFontCollection(getNode());
    }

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

    TextFontCollection getMajorFont() {
        return m_majorFont;
    }

    TextFontCollection getMinorFont() {
        return m_minorFont;
    }

    /**
     * Indicates whether the object is in its default state.
     *
     * @return true if default, false otherwise
     */
    boolean isDefault() {
        return m_name == null
                && m_SchemeID == 0
                && (m_SchemeGUID == null || m_SchemeGUID.equals(Guid.Empty))
                && m_majorFont.getCount() == 0
                && m_minorFont.getCount() == 0;
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return VsdxConst.Themes.FONT_SCHEME;
    }

    /**
     * Node implementation for FontScheme.
     */
    static class FontSchemeNode extends Node {

        private FontScheme m_obj;

        /**
         * Constructs a FontSchemeNode with the given FontScheme object and parent node.
         *
         * @param obj    the owning {@link FontScheme}
         * @param parent the parent {@link Node}
         */
        FontSchemeNode(FontScheme obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        /**
         * Constructs a FontSchemeNode with the given FontScheme object and no parent.
         *
         * @param obj the owning {@link FontScheme}
         */
        FontSchemeNode(FontScheme obj) {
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
