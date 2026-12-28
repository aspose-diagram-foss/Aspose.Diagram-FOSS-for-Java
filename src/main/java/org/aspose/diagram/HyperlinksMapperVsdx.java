package org.aspose.diagram;

/**
 * Mapper for Hyperlink class (Vsdx).
 */
class HyperlinksMapperVsdx extends VsdxMapperSection {

    // Private fields
    private HyperlinkCollection m_Hyperlinks;
    private Hyperlink m_Hyperlink;

    /**
     * Constructor.
     *
     * @param parentNode the parent node
     * @param hyperlinks the hyperlink collection
     * @param xmlHelper  the XML helper
     */
    HyperlinksMapperVsdx(Node parentNode, HyperlinkCollection hyperlinks, VsdxXmlHelper xmlHelper) {
        super(parentNode, xmlHelper);
        this.m_Hyperlinks = hyperlinks;
    }

    /**
     * Reads child elements from the VSDX XML.
     */
    @Override
    protected void readChildElements() {
        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readSectionElement(element, VsdxConst.SECTION)) {
            switch (element.getValue()) {
                case VsdxConst.ROW:
                    newHyperlink();
                    break;
                case DGConst.HyperlinkConst.DESCRIPTION:
                    loadDescription();
                    break;
                case DGConst.HyperlinkConst.ADDRESS:
                    loadAddress();
                    break;
                case DGConst.HyperlinkConst.SUB_ADDRESS:
                    loadSubAddress();
                    break;
                case DGConst.HyperlinkConst.EXTRA_INFO:
                    loadExtraInfo();
                    break;
                case DGConst.HyperlinkConst.FRAME:
                    loadFrame();
                    break;
                case DGConst.HyperlinkConst.NEW_WINDOW:
                    loadNewWindow();
                    break;
                case DGConst.HyperlinkConst.DEFAULT:
                    loadDefault();
                    break;
                case DGConst.HyperlinkConst.INVISIBLE:
                    loadInvisible();
                    break;
                case DGConst.HyperlinkConst.SORT_KEY:
                    loadSortKey();
                    break;
                default:
                    // No action for other elements
                    break;
            }
        }
    }

    // -------------------------------------------------------------------------
    // Loading helpers
    // -------------------------------------------------------------------------

    void newHyperlink() {
        this.m_Hyperlink = new Hyperlink(this.getNode());
        this.m_Hyperlink.setName(getXmlHelperR().readAttribute(VsdxConst.N, this.m_Hyperlink.getName()));
        this.m_Hyperlink.setDel(getXmlHelperR().readAttributeBool(DGConst.DEL, this.m_Hyperlink.getDel()));
        this.m_Hyperlinks.add(this.m_Hyperlink);
    }

    void loadDescription() {
        loadValue(this.m_Hyperlink.getDescription());
    }

    void loadAddress() {
        loadValue(this.m_Hyperlink.getAddress());
    }

    void loadSubAddress() {
        loadValue(this.m_Hyperlink.getSubAddress());
    }

    void loadExtraInfo() {
        loadValue(this.m_Hyperlink.getExtraInfo());
    }

    void loadFrame() {
        loadValue(this.m_Hyperlink.getFrame());
    }

    void loadNewWindow() {
        loadValue(this.m_Hyperlink.getNewWindow());
    }

    void loadDefault() {
        loadValue(this.m_Hyperlink.getDefault());
    }

    void loadInvisible() {
        loadValue(this.m_Hyperlink.getInvisible());
    }

    void loadSortKey() {
        loadValue(this.m_Hyperlink.getSortKey());
    }
}
