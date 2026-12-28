package org.aspose.diagram;

/**
 * Contains information about a font.
 */
public class Font {

    private int m_ID = ShareConst.INT_DEFAULT;
    private String m_Name = null;
    private String m_UnicodeRanges = ShareConst.EMPTY;
    private String m_CharSets = ShareConst.EMPTY;
    private String m_Panos = ShareConst.EMPTY;
    private int m_Flags = ShareConst.INT_DEFAULT;
    private Node m_Node;

    /**
     * Constructor.
     */
    public Font() {
        this(null);
    }

    Font(Node parent) {
        m_Node = new FontNode(this, parent);
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return DiagramConst.FACE_NAME;
    }

    /** Is default state of object */
    boolean isDefault() {
        return m_ID == ShareConst.INT_DEFAULT &&
               m_Name == null &&
               m_UnicodeRanges.equals(ShareConst.EMPTY) &&
               m_CharSets.equals(ShareConst.EMPTY) &&
               m_Panos.equals(ShareConst.EMPTY) &&
               m_Flags == ShareConst.INT_DEFAULT;
    }

    /**
     * The ID of the element within its parent element.
     *
     * @return the ID of the element within its parent element.
     */
    public int getID() {
        return m_ID;
    }

    /**
     * Sets the ID of the element within its parent element.
     *
     * @param value the new ID of the element within its parent element.
     */
    public void setID(int value) {
        m_ID = value;
    }

    /**
     * The name of the font as a UTF-16 Unicode string.
     *
     * @return the name of the font as a UTF-16 Unicode string.
     */
    public String getName() {
        return m_Name;
    }

    /**
     * Sets the name of the font as a UTF-16 Unicode string.
     *
     * @param value the new name of the font as a UTF-16 Unicode string.
     */
    public void setName(String value) {
        m_Name = value;
    }

    /**
     * The supported Unicode ranges of the font.
     *
     * @return the supported Unicode ranges of the font.
     */
    public String getUnicodeRanges() {
        return m_UnicodeRanges;
    }

    /**
     * Sets the supported Unicode ranges of the font.
     *
     * @param value the new supported Unicode ranges of the font.
     */
    public void setUnicodeRanges(String value) {
        m_UnicodeRanges = value;
    }

    /**
     * The supported character sets of the font.
     *
     * @return the supported character sets of the font.
     */
    public String getCharSets() {
        return m_CharSets;
    }

    /**
     * Sets the supported character sets of the font.
     *
     * @param value the new supported character sets of the font.
     */
    public void setCharSets(String value) {
        m_CharSets = value;
    }

    /**
     * The panose signature for the font. Panose is a classification system for typefaces that
     * categorizes them based upon their visual characteristics.
     *
     * @return the panose signature for the font. Panose is a classification system for typefaces that categorizes them based upon their visual characteristics.
     */
    public String getPanos() {
        return m_Panos;
    }

    /**
     * Sets the panose signature for the font. Panose is a classification system for typefaces that categorizes them based upon their visual characteristics.
     *
     * @param value the new panose signature for the font. Panose is a classification system for typefaces that categorizes them based upon their visual characteristics.
     */
    public void setPanos(String value) {
        m_Panos = value;
    }

    /**
     * Flags that indicate the following: missing font, default font, asian font, complex font,
     * vertical font, and font type.
     *
     * @return flags that indicate the following: missing font, default font, asian font, complex font, vertical font, and font type.
     */
    public int getFlags() {
        return m_Flags;
    }

    /**
     * Sets the flags.
     *
     * @param value the new flags.
     */
    public void setFlags(int value) {
        m_Flags = value;
    }

    static class FontNode extends Node {
        private Font m_obj;

        FontNode(Font obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        FontNode(Font obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }

        @Override
        protected String getInternalPath() {
            return super.getInternalPath() + String.format(ShareConst.INDEX, m_obj.getID());
        }
    }
}
