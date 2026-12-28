package org.aspose.diagram;

/**
 * Contains elements that control the document's preview quality, scope, and output format.
 */
public class DocProps implements Cloneable {

    // Private fields
    private int m_Del = ShareConst.BOOL_DEFAULT;
    private Node m_Node;
    private OutputFormat m_OutputFormat = new OutputFormat(OutputFormatValue.UNDEFINED);
    private BoolValue m_LockPreview = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_AddMarkup = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_ViewMarkup = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_PreviewQuality = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private PreviewScope m_PreviewScope = new PreviewScope(PreviewScopeValue.UNDEFINED);
    private IntValue m_DocLangID = new IntValue(ShareConst.INT_DEFAULT, MeasureConst.UNDEFINED);

    /**
     */
    DocProps(Node parent) {
        m_Node = new DocPropsNode(this, parent);
    }

    /** Gets the underlying Node. */
    Node getNode() {
        return m_Node;
    }

    /** Gets the name of this node. */
    String getNodeName() {
        return DGConst.DocPropsConst.DOC_PROPS;
    }

    /** Determines whether this object is in its default state. */
    boolean isDefault() {
        return m_Del == ShareConst.BOOL_DEFAULT &&
               m_OutputFormat.isDefault() &&
               m_LockPreview.isDefault() &&
               m_AddMarkup.isDefault() &&
               m_ViewMarkup.isDefault() &&
               m_PreviewQuality.isDefault() &&
               m_PreviewScope.isDefault() &&
               m_DocLangID.isDefault();
    }


    /**
     * Gets or sets the deletion flag.
     *
     * @return the deletion flag.
     */
    public int getDel() {
        return m_Del;
    }

    /**
     * Sets the deletion flag.
     *
     * @param value the new deletion flag.
     */
    public void setDel(int value) {
        m_Del = value;
    }

    /**
     * Gets the output format.
     *
     * @return the output format.
     */
    public OutputFormat getOutputFormat() {
        return m_OutputFormat;
    }

    /**
     * Gets the lock preview flag.
     *
     * @return the lock preview flag.
     */
    public BoolValue getLockPreview() {
        return m_LockPreview;
    }

    /**
     * Gets the add markup flag.
     *
     * @return the add markup flag.
     */
    public BoolValue getAddMarkup() {
        return m_AddMarkup;
    }

    /**
     * Gets the view markup flag.
     *
     * @return the view markup flag.
     */
    public BoolValue getViewMarkup() {
        return m_ViewMarkup;
    }

    /**
     * Gets the preview quality flag.
     *
     * @return the preview quality flag.
     */
    public BoolValue getPreviewQuality() {
        return m_PreviewQuality;
    }

    /**
     * Gets the preview scope.
     *
     * @return the preview scope.
     */
    public PreviewScope getPreviewScope() {
        return m_PreviewScope;
    }

    /**
     * Gets the document language ID.
     *
     * @return the document language ID.
     */
    public IntValue getDocLangID() {
        return m_DocLangID;
    }

    /** Creates a deep copy of this instance. */
    @Override
    public Object clone() {
        DocProps copy = new DocProps(getNode());
        copy.m_Del = this.m_Del;
        copy.m_OutputFormat = (OutputFormat) this.m_OutputFormat.clone();
        copy.m_LockPreview = (BoolValue) this.m_LockPreview.clone();
        copy.m_AddMarkup = (BoolValue) this.m_AddMarkup.clone();
        copy.m_ViewMarkup = (BoolValue) this.m_ViewMarkup.clone();
        copy.m_PreviewQuality = (BoolValue) this.m_PreviewQuality.clone();
        copy.m_PreviewScope = (PreviewScope) this.m_PreviewScope.clone();
        copy.m_DocLangID = (IntValue) this.m_DocLangID.clone();
        return copy;
    }

   

    /**
     */
    static class DocPropsNode extends Node {
        private DocProps m_obj;

        /** Constructor with parent node. */
        DocPropsNode(DocProps obj, Node parent) {
            super(obj.getNodeName(), parent);
            m_obj = obj;
        }

        /** Constructor without parent node. */
        DocPropsNode(DocProps obj) {
            this(obj, null);
        }

        /** Determines whether this node is in its default state. */
        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }
    }
}
