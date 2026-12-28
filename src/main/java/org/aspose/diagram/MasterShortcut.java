package org.aspose.diagram;

/**
 * Specifies a master shortcut defined in the document.
 */
public class MasterShortcut {

    // Private fields
    private int m_Id = ShareConst.INT_DEFAULT;
    private String m_Name = ShareConst.EMPTY;
    private String m_NameU = ShareConst.EMPTY;
    private int m_IconSize = IconSizeValue.UNDEFINED;
    private int m_PatternFlags = ShareConst.INT_DEFAULT;
    private String m_Prompt = ShareConst.EMPTY;
    private String m_ShortcutURL = ShareConst.EMPTY;
    private String m_ShortcutHelp = ShareConst.EMPTY;
    private int m_AlignName = AlignNameValue.UNDEFINED;
    private byte[] m_Icon = null;
    private Node m_Node;

    // Public Constructors

    /**
     * Constructor.
     */
    public MasterShortcut() {
        this(null);
    }

    MasterShortcut(Node parent) {
        m_Node = new MasterShortcutNode(this, parent);
    }


    /**
     * Gets the underlying Node.
     */
    Node getNode() {
        return m_Node;
    }

    /**
     * Gets the node name constant.
     */
    String getNodeName() {
        return MasterShortcutConst.MASTER_SHORTCUT;
    }

    /**
     * Determines whether the object is in its default state.
     */
    boolean isDefault() {
        return m_Id == ShareConst.INT_DEFAULT &&
               m_Name.equals(ShareConst.EMPTY) &&
               m_NameU.equals(ShareConst.EMPTY) &&
               m_IconSize == IconSizeValue.UNDEFINED &&
               m_PatternFlags == ShareConst.INT_DEFAULT &&
               m_Prompt.equals(ShareConst.EMPTY) &&
               m_ShortcutURL.equals(ShareConst.EMPTY) &&
               m_ShortcutHelp.equals(ShareConst.EMPTY) &&
               m_AlignName == AlignNameValue.UNDEFINED &&
               m_Icon == null;
    }


    /**
     * The unique ID of the element within its parent element.
     *
     * @return the unique ID of the element within its parent element.
     */
    public int getId() {
        return m_Id;
    }

    /**
     * Sets the unique ID of the element within its parent element.
     *
     * @param value the new unique ID of the element within its parent element.
     */
    public void setId(int value) {
        m_Id = value;
    }

    /**
     * The name of the element.
     *
     * @return the name of the element.
     */
    public String getName() {
        return m_Name;
    }

    /**
     * Sets the name of the element.
     *
     * @param value the new name of the element.
     */
    public void setName(String value) {
        m_Name = value;
    }

    /**
     * The universal name of the element.
     *
     * @return the universal name of the element.
     */
    public String getNameU() {
        return m_NameU;
    }

    /**
     * Sets the universal name of the element.
     *
     * @param value the new universal name of the element.
     */
    public void setNameU(String value) {
        m_NameU = value;
    }

    /**
     * The size of the element's icon.
     *
     * @return the size of the element's icon.
     */
    public int getIconSize() {
        return m_IconSize;
    }

    /**
     * Sets the size of the element's icon.
     *
     * @param value the new size of the element's icon.
     */
    public void setIconSize(int value) {
        m_IconSize = value;
    }

    /**
     * Determines whether a master behaves as a custom pattern.
     *
     * @return a master behaves as a custom pattern.
     */
    public int getPatternFlags() {
        return m_PatternFlags;
    }

    /**
     * Sets whether a master behaves as a custom pattern.
     *
     * @param value the new master behaves as a custom pattern.
     */
    public void setPatternFlags(int value) {
        m_PatternFlags = value;
    }

    /**
     * The status bar and tool tip prompt for the element.
     *
     * @return the status bar and tool tip prompt for the element.
     */
    public String getPrompt() {
        return m_Prompt;
    }

    /**
     * Sets the status bar and tool tip prompt for the element.
     *
     * @param value the new status bar and tool tip prompt for the element.
     */
    public void setPrompt(String value) {
        m_Prompt = value;
    }

    /**
     * A URL to a MasterShortcut element. If this attribute is present, this MasterShortcut element is a shortcut.
     *
     * @return a URL to a MasterShortcut element. If this attribute is present, this MasterShortcut element is a shortcut.
     */
    public String getShortcutURL() {
        return m_ShortcutURL;
    }

    /**
     * Sets the URL to a MasterShortcut element. If this attribute is present, this MasterShortcut element is a shortcut.
     *
     * @param value the new URL to a MasterShortcut element. If this attribute is present, this MasterShortcut element is a shortcut.
     */
    public void setShortcutURL(String value) {
        m_ShortcutURL = value;
    }

    /**
     * A help string for the element.
     *
     * @return a help string for the element.
     */
    public String getShortcutHelp() {
        return m_ShortcutHelp;
    }

    /**
     * Sets the help string for the element.
     *
     * @param value the new help string for the element.
     */
    public void setShortcutHelp(String value) {
        m_ShortcutHelp = value;
    }

    /**
     * Specifies whether the element's text in the stencil window is aligned left, right, or center.
     *
     * @return the element's text in the stencil window is aligned left, right, or center.
     */
    public int getAlignName() {
        return m_AlignName;
    }

    /**
     * Sets whether the element's text in the stencil window is aligned left, right, or center.
     *
     * @param value the new element's text in the stencil window is aligned left, right, or center.
     */
    public void setAlignName(int value) {
        m_AlignName = value;
    }

    /**
     * Specifies a MIME (Multipurpose Internet Mail Extensions) encoded binary icon (in .ico format) for a Master or MasterShortcut element in a document.
     *
     * @return a MIME (Multipurpose Internet Mail Extensions) encoded binary icon (in .ico format) for a Master or MasterShortcut element in a document.
     */
    public byte[] getIcon() {
        return m_Icon;
    }

    /**
     * Sets a MIME (Multipurpose Internet Mail Extensions) encoded binary icon (in .ico format) for a Master or MasterShortcut element in a document.
     *
     * @param value the new MIME (Multipurpose Internet Mail Extensions) encoded binary icon (in .ico format) for a Master or MasterShortcut element in a document.
     */
    public void setIcon(byte[] value) {
        m_Icon = value;
    }

    // ------------------------------------------------------------------------
    // Internal Class
    // ------------------------------------------------------------------------

    /**
     * Node implementation for MasterShortcut.
     */
    static class MasterShortcutNode extends Node {

        private MasterShortcut m_obj;

        MasterShortcutNode(MasterShortcut obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        MasterShortcutNode(MasterShortcut obj) {
            this(obj, null);
        }

        // Overrides

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }

        @Override
        protected String getInternalPath() {
            return super.getInternalPath() + String.format(ShareConst.INDEX, m_obj.getId());
        }
    }
}
