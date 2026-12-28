package org.aspose.diagram;

import java.util.ArrayList;

/**
 * Contains elements that define a master for the document. A master is a shape on a stencil that you use repeatedly to create drawings.
 * When you drag a shape from a stencil onto the drawing page, the shape becomes an instance of that master, and a local copy of the master is included in the document.
 */
public class Master implements Cloneable {

    // Private fields
    private int m_Id = ShareConst.INT_DEFAULT;
    private Guid m_BaseId = Guid.EMPTY;
    private Guid m_UniqueId = Guid.EMPTY;
    private int m_MatchByName = ShareConst.BOOL_DEFAULT;
    private String m_Name = ShareConst.EMPTY;
    private String m_NameU = ShareConst.EMPTY;
    private int m_IconSize = IconSizeValue.UNDEFINED;
    private int m_PatternFlags = ShareConst.INT_DEFAULT;
    private int m_MasterType = ShareConst.INT_DEFAULT;
    private String m_Prompt = null;
    private int m_Hidden = ShareConst.BOOL_DEFAULT;
    private int m_IconUpdate = ShareConst.BOOL_DEFAULT;
    private int m_AlignName = AlignNameValue.UNDEFINED;
    private ArrayList m_relList = new ArrayList();
    private PageSheet m_PageSheet;
    private ShapeCollection m_Shapes;
    private byte[] m_Icon = null;
    private ConnectCollection m_Connects;
    private Node m_Node;
    private String m_relId = null;


    // Constructors
    public Master() {
        this(null);
    }

    Master(Node parent) {
        m_Node = new MasterNode(this, parent);
        init();
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return MasterConst.MASTER;
    }

    boolean isDefault() {
        return m_Id == ShareConst.INT_DEFAULT &&
               m_BaseId.equals(Guid.EMPTY) &&
               m_UniqueId.equals(Guid.EMPTY) &&
               m_MatchByName == ShareConst.BOOL_DEFAULT &&
               (m_Name == null ? ShareConst.EMPTY == null : m_Name.equals(ShareConst.EMPTY)) &&
               (m_NameU == null ? ShareConst.EMPTY == null : m_NameU.equals(ShareConst.EMPTY)) &&
               m_IconSize == IconSizeValue.UNDEFINED &&
               m_PatternFlags == ShareConst.INT_DEFAULT &&
               m_Prompt == null &&
               m_Hidden == ShareConst.BOOL_DEFAULT &&
               m_IconUpdate == ShareConst.BOOL_DEFAULT &&
               m_AlignName == AlignNameValue.UNDEFINED &&
               m_PageSheet != null && m_PageSheet.isDefault() &&
               m_Shapes != null && m_Shapes.isDefault() &&
               m_Icon == null &&
               m_Connects != null && m_Connects.isDefault();
    }

    public void dispose() {
        m_PageSheet = null;
        if (m_Shapes != null) {
            m_Shapes.dispose();
        }
        m_Shapes = null;
        m_Connects = null;
    }

    /**
     * The unique ID of the element within its parent element.
     *
     * @return the unique ID of the element within its parent element.
     */
    public int getID() {
        return m_Id;
    }

    /**
     * Sets the unique ID of the element within its parent element.
     *
     * @param value the new unique ID of the element within its parent element.
     */
    public void setID(int value) {
        m_Id = value;
    }

    /**
     * A GUID (globally unique identifier) that identifies the master across documents.
     *
     * @return a GUID (globally unique identifier) that identifies the master across documents.
     */
    public Guid getBaseID() {
        return m_BaseId;
    }

    /**
     * Sets the GUID (globally unique identifier) that identifies the master across documents.
     *
     * @param value the new GUID (globally unique identifier) that identifies the master across documents.
     */
    public void setBaseID(Guid value) {
        m_BaseId = value;
    }

    /**
     * A GUID that identifies the master within the document.
     *
     * @return a GUID that identifies the master within the document.
     */
    public Guid getUniqueID() {
        return m_UniqueId;
    }

    /**
     * Sets the GUID that identifies the master within the document.
     *
     * @param value the new GUID that identifies the master within the document.
     */
    public void setUniqueID(Guid value) {
        m_UniqueId = value;
    }

    /**
     * The MatchByName attribute determines how Microsoft Visio decides if a document master is already present when an instance of a master is dropped on the drawing page. It allows changes made to a document master to apply to new instances of the master, even if the instances are dragged from a stand-alone stencil file.
     *
     * @return the MatchByName attribute determines how Microsoft Visio decides if a document master is already present when an instance of a master is dropped on the drawing page. It allows changes made to a document master to apply to new instances of the master, even if the instances are dragged from a stand-alone stencil file.
     */
    public int getMatchByName() {
        return m_MatchByName;
    }

    /**
     * Sets the MatchByName attribute determines how Microsoft Visio decides if a document master is already present when an instance of a master is dropped on the drawing page. It allows changes made to a document master to apply to new instances of the master, even if the instances are dragged from a stand-alone stencil file.
     *
     * @param value the new MatchByName attribute determines how Microsoft Visio decides if a document master is already present when an instance of a master is dropped on the drawing page. It allows changes made to a document master to apply to new instances of the master, even if the instances are dragged from a stand-alone stencil file.
     */
    public void setMatchByName(int value) {
        m_MatchByName = value;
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
     * The PatternFlags attribute determines whether a master behaves as a custom pattern.
     *
     * @return the PatternFlags attribute determines whether a master behaves as a custom pattern.
     */
    public int getPatternFlags() {
        return m_PatternFlags;
    }

    /**
     * Sets the PatternFlags attribute determines whether a master behaves as a custom pattern.
     *
     * @param value the new PatternFlags attribute determines whether a master behaves as a custom pattern.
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
     * Specifies whether the master is hidden in the user interface.
     *
     * @return the master is hidden in the user interface.
     */
    public int getHidden() {
        return m_Hidden;
    }

    /**
     * Sets whether the master is hidden in the user interface.
     *
     * @param value the new master is hidden in the user interface.
     */
    public void setHidden(int value) {
        m_Hidden = value;
    }

    /**
     * Specifies whether the icon is automatically generated from the master itself.
     *
     * @return the icon is automatically generated from the master itself.
     */
    public int getIconUpdate() {
        return m_IconUpdate;
    }

    /**
     * Sets whether the icon is automatically generated from the master itself.
     *
     * @param value the new icon is automatically generated from the master itself.
     */
    public void setIconUpdate(int value) {
        m_IconUpdate = value;
    }

    /**
     * Specifies whether the master's text in the stencil window is aligned left, right, or center.
     *
     * @return the master's text in the stencil window is aligned left, right, or center.
     */
    public int getAlignName() {
        return m_AlignName;
    }

    /**
     * Sets whether the master's text in the stencil window is aligned left, right, or center.
     *
     * @param value the new master's text in the stencil window is aligned left, right, or center.
     */
    public void setAlignName(int value) {
        m_AlignName = value;
    }

    /**
     * Collection of Shape objects.
     *
     * @return collection of Shape objects.
     */
    public ShapeCollection getShapes() {
        return m_Shapes;
    }

    /**
     * Contains a Connect element for each connection between two shapes in a drawing.
     *
     * @return a Connect element for each connection between two shapes in a drawing.
     */
    public ConnectCollection getConnects() {
        return m_Connects;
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

    /**
     * Contains elements that define the page sheet for a Page or Master element.
     *
     * @return elements that define the page sheet for a Page or Master element.
     */
    public PageSheet getPageSheet() {
        return m_PageSheet;
    }

    int getMasterType() {
        return m_MasterType;
    }

    void setMasterType(int value) {
        m_MasterType = value;
    }

    ArrayList getRelList() {
        return m_relList;
    }

    void setRelList(ArrayList value) {
        m_relList = value;
    }

    String getRelId() {
        return m_relId;
    }

    void setRelId(String value) {
        m_relId = value;
    }

    int getIndex() {
        Diagram diagram = getDiagram();
        if (diagram != null && diagram.getMasters() != null) {
            for (int i = 0; i < diagram.getMasters().size(); i++) {
                Master p = (Master) diagram.getMasters().get(i);
                if (p == this) {
                    return i;
                }
            }
        }
        return -1;
    }

    // Private methods
    private void init() {
        m_PageSheet = new PageSheet(getNode());
        m_Shapes = m_PageSheet.getShapes();
        m_Connects = new ConnectCollection(getNode());
    }

    private Diagram getDiagram() {
        Node parentNode = this.getNode().getParent();
        if (parentNode != null) {
            Node grandParent = parentNode.getParent();
            if (grandParent instanceof Diagram.DiagramNode) {
                Diagram.DiagramNode diagramNode = (Diagram.DiagramNode) grandParent;
                return (Diagram) diagramNode.getObj();
            }
        }
        return null;
    }

    @Override
    public Object clone() {
        try {
            Object copy = super.clone();
            CloneHelper.createDeepCopy(copy);
            return copy;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    // Nested class
    static class MasterNode extends Node {
        private Master m_obj;

        MasterNode(Master obj, Node parent) {
            super(obj.getNodeName(), parent);
            m_obj = obj;
        }

        MasterNode(Master obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }

        Master getObj() {
            return m_obj;
        }

        @Override
        protected String getInternalPath() {
            return super.getInternalPath() + String.format(ShareConst.INDEX, m_obj.getID());
        }
    }
}
