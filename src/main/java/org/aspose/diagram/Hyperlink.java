package org.aspose.diagram;

/**
 * Contains elements for creating multiple jumps between a shape or drawing page and another drawing page,
 * another file, or a Web site.
 */
public class Hyperlink implements Cloneable {

    private int m_Del = ShareConst.BOOL_DEFAULT;
    private String m_Name = ShareConst.EMPTY;
    private String m_NameU = ShareConst.EMPTY;
    private int m_ID = ShareConst.INT_DEFAULT;
    private Node m_Node;

    private Str2Value m_Description = new Str2Value(ShareConst.EMPTY);
    private Str2Value m_Address = new Str2Value(ShareConst.EMPTY);
    private Str2Value m_SubAddress = new Str2Value(ShareConst.EMPTY);
    private Str2Value m_ExtraInfo = new Str2Value(ShareConst.EMPTY);
    private Str2Value m_Frame = new Str2Value(ShareConst.EMPTY);
    private BoolValue m_NewWindow = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_Default = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_Invisible = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private Str2Value m_SortKey = new Str2Value(ShareConst.EMPTY);

    // public constructor
    public Hyperlink() {
        this(null);
    }

    Hyperlink(Node parent) {
        this.m_Node = new HyperlinkNode(this, parent);
        this.setID(1);
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return DGConst.HyperlinkConst.HYPERLINK;
    }

    boolean isDefault() {
        return m_Del == ShareConst.BOOL_DEFAULT &&
               m_Name.equals(ShareConst.EMPTY) &&
               m_NameU.equals(ShareConst.EMPTY) &&
               m_ID == ShareConst.INT_DEFAULT &&
               m_Description.isDefault() &&
               m_Address.isDefault() &&
               m_SubAddress.isDefault() &&
               m_ExtraInfo.isDefault() &&
               m_Frame.isDefault() &&
               m_NewWindow.isDefault() &&
               m_Default.isDefault() &&
               m_Invisible.isDefault() &&
               m_SortKey.isDefault();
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
        if (value != null) {
            this.m_Name = value.replace(" ", "");
        } else {
            this.m_Name = null;
        }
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
        this.m_NameU = value;
    }


    /**
     * The unique ID of the element within its parent element.
     *
     * @return the unique ID of the element within its parent element.
     */
    public int getID() {
        return m_ID;
    }

    /**
     * Sets the unique ID of the element within its parent element.
     *
     * @param value the new unique ID of the element within its parent element.
     */
    public void setID(int value) {
        this.m_ID = value;
    }

    /**
     * A flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     *
     * @return a flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     */
    public int getDel() {
        return m_Del;
    }

    /**
     * Sets the flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     *
     * @param value the new flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     */
    public void setDel(int value) {
        this.m_Del = value;
    }

    /**
     * Description element contains a text string that describes the hyperlink.
     *
     * @return description element contains a text string that describes the hyperlink.
     */
    public Str2Value getDescription() {
        return m_Description;
    }

    /**
     * Specifies a URL address, DOS file name, or UNC path to jump to.
     *
     * @return a URL address, DOS file name, or UNC path to jump to.
     */
    public Str2Value getAddress() {
        return m_Address;
    }

    /**
     * Specifies a location within the target document to link to.
     *
     * @return a location within the target document to link to.
     */
    public Str2Value getSubAddress() {
        return m_SubAddress;
    }

    /**
     * Contains information to be used in resolving a URL, such as the coordinates of an image map. For example, x=41 y=7 would specify the coordinates of an image map.
     *
     * @return information to be used in resolving a URL, such as the coordinates of an image map. For example, x=41 y=7 would specify the coordinates of an image map.
     */
    public Str2Value getExtraInfo() {
        return m_ExtraInfo;
    }

    /**
     * Contains the name of a frame to target when Microsoft Visio is open as an active document in a container application. The default is an empty string.
     *
     * @return the name of a frame to target when Microsoft Visio is open as an active document in a container application. The default is an empty string.
     */
    public Str2Value getFrame() {
        return m_Frame;
    }

    /**
     * Specifies whether Microsoft Visio opens a window in a new location when it follows a hyperlink to open a Web page or another Visio document.
     *
     * @return microsoft Visio opens a window in a new location when it follows a hyperlink to open a Web page or another Visio document.
     */
    public BoolValue getNewWindow() {
        return m_NewWindow;
    }

    /**
     * Specifies the default hyperlink for a shape or page.
     *
     * @return the default hyperlink for a shape or page.
     */
    public BoolValue getDefault() {
        return m_Default;
    }

    /**
     * Invisible element indicates whether a hyperlink appears on the shortcut menu for a shape or page.
     *
     * @return invisible element indicates whether a hyperlink appears on the shortcut menu for a shape or page.
     */
    public BoolValue getInvisible() {
        return m_Invisible;
    }

    /**
     * Invisible element indicates whether a hyperlink appears on the shortcut menu for a shape or page.
     *
     * @return invisible element indicates whether a hyperlink appears on the shortcut menu for a shape or page.
     */
    public Str2Value getSortKey() {
        return m_SortKey;
    }

    /**
     * Creates deep copy of this instance.
     */
    @Override
    public Object clone() {
        Hyperlink copy = new Hyperlink(this.getNode());

        copy.m_Description = new Str2Value(ShareConst.EMPTY);
        copy.m_Description = (Str2Value) this.m_Description.clone();

        copy.m_Address = new Str2Value(ShareConst.EMPTY);
        copy.m_Address = (Str2Value) this.m_Address.clone();

        copy.m_SubAddress = new Str2Value(ShareConst.EMPTY);
        copy.m_SubAddress = (Str2Value) this.m_SubAddress.clone();

        copy.m_ExtraInfo = new Str2Value(ShareConst.EMPTY);
        copy.m_ExtraInfo = (Str2Value) this.m_ExtraInfo.clone();

        copy.m_Frame = new Str2Value(ShareConst.EMPTY);
        copy.m_Frame = (Str2Value) this.m_Frame.clone();

        copy.m_NewWindow = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
        copy.m_NewWindow = (BoolValue) this.m_NewWindow.clone();

        copy.m_Default = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
        copy.m_Default = (BoolValue) this.m_Default.clone();

        copy.m_Invisible = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
        copy.m_Invisible = (BoolValue) this.m_Invisible.clone();

        copy.m_SortKey = new Str2Value(ShareConst.EMPTY);
        copy.m_SortKey = (Str2Value) this.m_SortKey.clone();

        copy.setName(this.getName());
        copy.setNameU(this.getNameU());
        copy.setID(this.getID());
        copy.setDel(this.getDel());

        return copy;
    }

    /**
     * Internal class representing the hyperlink node in the diagram tree.
     */
    static class HyperlinkNode extends Node {
        private Hyperlink m_obj;

        HyperlinkNode(Hyperlink obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        HyperlinkNode(Hyperlink obj) {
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
