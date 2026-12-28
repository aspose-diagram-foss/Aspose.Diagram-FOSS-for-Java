package org.aspose.diagram;

/**
 * Contains elements that specify document settings.
 */
public class DocumentSettings {

    // Private fields
    private int m_TopPage = ShareConst.INT_DEFAULT;
    private int m_DefaultTextStyle = ShareConst.INT_DEFAULT;
    private int m_DefaultLineStyle = ShareConst.INT_DEFAULT;
    private int m_DefaultFillStyle = ShareConst.INT_DEFAULT;
    private int m_DefaultGuideStyle = ShareConst.INT_DEFAULT;
    private int m_GlueSettings = GlueSettings.UNDEFINED; 
    private int m_SnapSettings = SnapSettings.UNDEFINED;
    private int m_SnapExtensions = SnapExtensions.UNDEFINED;
    private FloatPointNumCollection m_SnapAngles = new FloatPointNumCollection();
    private int m_DynamicGridEnabled = ShareConst.BOOL_DEFAULT;
    private int m_ProtectStyles = ShareConst.BOOL_DEFAULT;
    private int m_ProtectShapes = ShareConst.BOOL_DEFAULT;
    private int m_ProtectMasters = ShareConst.BOOL_DEFAULT;
    private int m_ProtectBkgnds = ShareConst.BOOL_DEFAULT;
    private String m_CustomMenusFile = ShareConst.EMPTY;
    private String m_CustomToolbarsFile = ShareConst.EMPTY;
    private byte[] m_AttachedToolbars = null;
    private Node m_Node;

    DocumentSettings(Node parent) {
        m_Node = new DocumentSettingsNode(this, parent);
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return DocSetConst.DOCUMENT_SETTINGS;
    }

    boolean isDefault() {
        return m_TopPage == ShareConst.INT_DEFAULT &&
               m_DefaultTextStyle == ShareConst.INT_DEFAULT &&
               m_DefaultLineStyle == ShareConst.INT_DEFAULT &&
               m_DefaultFillStyle == ShareConst.INT_DEFAULT &&
               m_DefaultGuideStyle == ShareConst.INT_DEFAULT &&
               m_GlueSettings == GlueSettings.UNDEFINED &&
               m_SnapSettings == SnapSettings.UNDEFINED &&
               m_SnapExtensions == SnapExtensions.UNDEFINED &&
               m_SnapAngles.getCount() == 0 &&
               m_DynamicGridEnabled == ShareConst.BOOL_DEFAULT &&
               m_ProtectStyles == ShareConst.BOOL_DEFAULT &&
               m_ProtectShapes == ShareConst.BOOL_DEFAULT &&
               m_ProtectMasters == ShareConst.BOOL_DEFAULT &&
               m_ProtectBkgnds == ShareConst.BOOL_DEFAULT &&
               m_CustomMenusFile.equals(ShareConst.EMPTY) &&
               m_CustomToolbarsFile.equals(ShareConst.EMPTY) &&
               m_AttachedToolbars == null;
    }

    private Diagram getDiagram() {
        Diagram.DiagramNode diagramNode = (Diagram.DiagramNode) this.getNode().getParent();
        return (Diagram) diagramNode.getObj();
    }

    /**
     * Specifies the ID of the page that should be displayed when the document is opened by Microsoft Visio.
     *
     * @return the ID of the page that should be displayed when the document is opened by Microsoft Visio.
     */
    public int getTopPage() {
        return m_TopPage;
    }

    /**
     * Sets the ID of the page that should be displayed when the document is opened by Microsoft Visio.
     *
     * @param value the new ID of the page that should be displayed when the document is opened by Microsoft Visio.
     */
    public void setTopPage(int value) {
        m_TopPage = value;
        Diagram diagram = getDiagram();
        if (diagram != null && diagram.getWindows().size() >= 1) {
            diagram.getWindows().get(0).setPage(diagram.getPages().getPage(m_TopPage));
        }
    }

    /**
     * Specifies the ID of a StyleSheet element. The next time the user creates a shape using a drawing tool, the shape inherits its text style from the specified StyleSheet element.
     *
     * @return the ID of a StyleSheet element. The next time the user creates a shape using a drawing tool, the shape inherits its text style from the specified StyleSheet element.
     */
    public int getDefaultTextStyle() {
        return m_DefaultTextStyle;
    }

    /**
     * Sets the ID of a StyleSheet element. The next time the user creates a shape using a drawing tool, the shape inherits its text style from the specified StyleSheet element.
     *
     * @param value the new ID of a StyleSheet element. The next time the user creates a shape using a drawing tool, the shape inherits its text style from the specified StyleSheet element.
     */
    public void setDefaultTextStyle(int value) {
        m_DefaultTextStyle = value;
    }

    /**
     * Specifies the ID of a StyleSheet element. The next time the user creates a shape using a drawing tool, the shape inherits its line style from the specified StyleSheet element.
     *
     * @return the ID of a StyleSheet element. The next time the user creates a shape using a drawing tool, the shape inherits its line style from the specified StyleSheet element.
     */
    public int getDefaultLineStyle() {
        return m_DefaultLineStyle;
    }

    /**
     * Sets the ID of a StyleSheet element. The next time the user creates a shape using a drawing tool, the shape inherits its line style from the specified StyleSheet element.
     *
     * @param value the new ID of a StyleSheet element. The next time the user creates a shape using a drawing tool, the shape inherits its line style from the specified StyleSheet element.
     */
    public void setDefaultLineStyle(int value) {
        m_DefaultLineStyle = value;
    }

    /**
     * Specifies the ID of a StyleSheet element. The next time the user creates a shape using a drawing tool, the shape inherits its fill style from the specified StyleSheet element.
     *
     * @return the ID of a StyleSheet element. The next time the user creates a shape using a drawing tool, the shape inherits its fill style from the specified StyleSheet element.
     */
    public int getDefaultFillStyle() {
        return m_DefaultFillStyle;
    }

    /**
     * Sets the ID of a StyleSheet element. The next time the user creates a shape using a drawing tool, the shape inherits its fill style from the specified StyleSheet element.
     *
     * @param value the new ID of a StyleSheet element. The next time the user creates a shape using a drawing tool, the shape inherits its fill style from the specified StyleSheet element.
     */
    public void setDefaultFillStyle(int value) {
        m_DefaultFillStyle = value;
    }

    /**
     * Specifies the ID of a StyleSheet element. The next time the user creates a guide, the guide inherits its guide style from the specified StyleSheet element.
     *
     * @return the ID of a StyleSheet element. The next time the user creates a guide, the guide inherits its guide style from the specified StyleSheet element.
     */
    public int getDefaultGuideStyle() {
        return m_DefaultGuideStyle;
    }

    /**
     * Sets the ID of a StyleSheet element. The next time the user creates a guide, the guide inherits its guide style from the specified StyleSheet element.
     *
     * @param value the new ID of a StyleSheet element. The next time the user creates a guide, the guide inherits its guide style from the specified StyleSheet element.
     */
    public void setDefaultGuideStyle(int value) {
        m_DefaultGuideStyle = value;
    }

    /**
     * Specifies the objects that shapes glue to when glue is enabled in the document.
     *
     * @return the objects that shapes glue to when glue is enabled in the document.
     */
    public int getGlueSettings() {
        return m_GlueSettings;
    }

    /**
     * Sets the objects that shapes glue to when glue is enabled in the document.
     *
     * @param value the new objects that shapes glue to when glue is enabled in the document.
     */
    public void setGlueSettings(int value) {
        m_GlueSettings = value;
    }

    /**
     * Specifies the objects that shapes snap to when snap is active in the window.
     *
     * @return the objects that shapes snap to when snap is active in the window.
     */
    public int getSnapSettings() {
        return m_SnapSettings;
    }

    /**
     * Sets the objects that shapes snap to when snap is active in the window.
     *
     * @param value the new objects that shapes snap to when snap is active in the window.
     */
    public void setSnapSettings(int value) {
        m_SnapSettings = value;
    }

    /**
     * Specifies whether a specific snap extension setting is enabled or disabled for the active window.
     *
     * @return a specific snap extension setting is enabled or disabled for the active window.
     */
    public int getSnapExtensions() {
        return m_SnapExtensions;
    }

    /**
     * Sets whether a specific snap extension setting is enabled or disabled for the active window.
     *
     * @param value the new specific snap extension setting is enabled or disabled for the active window.
     */
    public void setSnapExtensions(int value) {
        m_SnapExtensions = value;
    }

    /**
     * Contains a collection of SnapAngle elements.
     *
     * @return a collection of SnapAngle elements.
     */
    public FloatPointNumCollection getSnapAngles() {
        return m_SnapAngles;
    }

    /**
     * Sets a collection of SnapAngle elements.
     *
     * @param value the new collection of SnapAngle elements.
     */
    public void setSnapAngles(FloatPointNumCollection value) {
        m_SnapAngles = value;
    }

    /**
     * Specifies whether the dynamic grid feature is enabled for a document or window.
     *
     * @return the dynamic grid feature is enabled for a document or window.
     */
    public int getDynamicGridEnabled() {
        return m_DynamicGridEnabled;
    }

    /**
     * Sets whether the dynamic grid feature is enabled for a document or window.
     *
     * @param value the new dynamic grid feature is enabled for a document or window.
     */
    public void setDynamicGridEnabled(int value) {
        m_DynamicGridEnabled = value;
    }

    /**
     * Specifies whether the user is prevented from creating or editing styles. However, regardless of this setting, the user can still apply styles.
     *
     * @return the user is prevented from creating or editing styles. However, regardless of this setting, the user can still apply styles.
     */
    public int getProtectStyles() {
        return m_ProtectStyles;
    }

    /**
     * Sets whether the user is prevented from creating or editing styles. However, regardless of this setting, the user can still apply styles.
     *
     * @param value the new user is prevented from creating or editing styles. However, regardless of this setting, the user can still apply styles.
     */
    public void setProtectStyles(int value) {
        m_ProtectStyles = value;
    }

    /**
     * Specifies whether the user is prevented from selecting shapes that have their LockSelect element set to 1.
     *
     * @return the user is prevented from selecting shapes that have their LockSelect element set to 1.
     */
    public int getProtectShapes() {
        return m_ProtectShapes;
    }

    /**
     * Sets whether the user is prevented from selecting shapes that have their LockSelect element set to 1.
     *
     * @param value the new user is prevented from selecting shapes that have their LockSelect element set to 1.
     */
    public void setProtectShapes(int value) {
        m_ProtectShapes = value;
    }

    /**
     * Specifies whether the user is prevented from creating, editing, or deleting masters. Regardless of this setting, the user can still create instances of masters.
     *
     * @return the user is prevented from creating, editing, or deleting masters. Regardless of this setting, the user can still create instances of masters.
     */
    public int getProtectMasters() {
        return m_ProtectMasters;
    }

    /**
     * Sets whether the user is prevented from creating, editing, or deleting masters. Regardless of this setting, the user can still create instances of masters.
     *
     * @param value the new user is prevented from creating, editing, or deleting masters. Regardless of this setting, the user can still create instances of masters.
     */
    public void setProtectMasters(int value) {
        m_ProtectMasters = value;
    }

    /**
     * Specifies whether the user is prevented from deleting or editing background pages.
     *
     * @return the user is prevented from deleting or editing background pages.
     */
    public int getProtectBkgnds() {
        return m_ProtectBkgnds;
    }

    /**
     * Sets whether the user is prevented from deleting or editing background pages.
     *
     * @param value the new user is prevented from deleting or editing background pages.
     */
    public void setProtectBkgnds(int value) {
        m_ProtectBkgnds = value;
    }

    /**
     * Contains the name of the Microsoft Visio user interface (.vsu) file that defines custom menus and accelerators for a document.
     *
     * @return the name of the Microsoft Visio user interface (.vsu) file that defines custom menus and accelerators for a document.
     */
    public String getCustomMenusFile() {
        return m_CustomMenusFile;
    }

    /**
     * Sets the name of the Microsoft Visio user interface (.vsu) file that defines custom menus and accelerators for a document.
     *
     * @param value the new name of the Microsoft Visio user interface (.vsu) file that defines custom menus and accelerators for a document.
     */
    public void setCustomMenusFile(String value) {
        m_CustomMenusFile = value;
    }

    /**
     * Contains the name of the Microsoft Visio user interface (.vsu) file that defines custom toolbars and status bars for a document.
     *
     * @return the name of the Microsoft Visio user interface (.vsu) file that defines custom toolbars and status bars for a document.
     */
    public String getCustomToolbarsFile() {
        return m_CustomToolbarsFile;
    }

    /**
     * Sets the name of the Microsoft Visio user interface (.vsu) file that defines custom toolbars and status bars for a document.
     *
     * @param value the new name of the Microsoft Visio user interface (.vsu) file that defines custom toolbars and status bars for a document.
     */
    public void setCustomToolbarsFile(String value) {
        m_CustomToolbarsFile = value;
    }

    /**
     * A MIME (Multipurpose Internet Mail Extensions) encoded Microsoft Visio user interface (VSU) file representing custom toolbars.
     *
     * @return a MIME (Multipurpose Internet Mail Extensions) encoded Microsoft Visio user interface (VSU) file representing custom toolbars.
     */
    public byte[] getAttachedToolbars() {
        return m_AttachedToolbars;
    }

    /**
     * Sets the MIME (Multipurpose Internet Mail Extensions) encoded Microsoft Visio user interface (VSU) file representing custom toolbars.
     *
     * @param value the new MIME (Multipurpose Internet Mail Extensions) encoded Microsoft Visio user interface (VSU) file representing custom toolbars.
     */
    public void setAttachedToolbars(byte[] value) {
        m_AttachedToolbars = value;
    }

    /**
     * Internal class DocumentSettingsNode.
     */
    static class DocumentSettingsNode extends Node {
        private DocumentSettings m_obj;

        DocumentSettingsNode(DocumentSettings obj, Node parent) {
            super(obj.getNodeName(), parent);
            m_obj = obj;
        }

        DocumentSettingsNode(DocumentSettings obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }
    }
}
