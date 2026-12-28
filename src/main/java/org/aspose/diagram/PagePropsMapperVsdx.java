package org.aspose.diagram;

/**
 * Mapper for PageProps class (Vsdx).
 */
class PagePropsMapperVsdx extends VsdxMapper {

    // Private fields
    private PageProps m_PageProps;

    // Public Constructors
    PagePropsMapperVsdx(PageProps pageprops, VsdxXmlHelper xmlHelper) {
        super(pageprops.getNode(), xmlHelper);
        this.m_PageProps = pageprops;
    }

    // Public methods
    void loadChildElements(String value) {
        switch (value) {
            case DGConst.PagePropsConst.PAGE_WIDTH:
                loadPageWidth();
                break;
            case DGConst.PagePropsConst.PAGE_HEIGHT:
                loadPageHeight();
                break;
            case DGConst.PagePropsConst.SHDW_OFFSET_X:
                loadShdwOffsetX();
                break;
            case DGConst.PagePropsConst.SHDW_OFFSET_Y:
                loadShdwOffsetY();
                break;
            case DGConst.PagePropsConst.PAGE_SCALE:
                loadPageScale();
                break;
            case DGConst.PagePropsConst.DRAWING_SCALE:
                loadDrawingScale();
                break;
            case DGConst.PagePropsConst.DRAWING_SIZE_TYPE:
                loadDrawingSizeType();
                break;
            case DGConst.PagePropsConst.DRAWING_SCALE_TYPE:
                loadDrawingScaleType();
                break;
            case DGConst.PagePropsConst.INHIBIT_SNAP:
                loadInhibitSnap();
                break;
            case DGConst.PagePropsConst.UI_VISIBILITY:
                loadUIVisibility();
                break;
            case DGConst.PagePropsConst.SHDW_TYPE:
                loadShdwType();
                break;
            case DGConst.PagePropsConst.SHDW_OBLIQUE_ANGLE:
                loadShdwObliqueAngle();
                break;
            case DGConst.PagePropsConst.SHDW_SCALE_FACTOR:
                loadShdwScaleFactor();
                break;
            case DGConst.PagePropsConst.DRAWING_RESIZE_TYPE:
                loadDrawingResizeType();
                break;
            default:
                // No action for unknown elements
                break;
        }
    }

    // Load methods
    void loadPageWidth() {
        loadValue(m_PageProps.getPageWidth());
    }

    void loadPageHeight() {
        loadValue(m_PageProps.getPageHeight());
    }

    void loadShdwOffsetX() {
        loadValue(m_PageProps.getShdwOffsetX());
    }

    void loadShdwOffsetY() {
        loadValue(m_PageProps.getShdwOffsetY());
    }

    void loadPageScale() {
        loadValue(m_PageProps.getPageScale());
    }

    void loadDrawingScale() {
        loadValue(m_PageProps.getDrawingScale());
    }

    void loadDrawingSizeType() {
        loadValue(m_PageProps.getDrawingSizeType().getUfe());
        m_PageProps.getDrawingSizeType().setValue(getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }

    void loadDrawingScaleType() {
        loadValue(m_PageProps.getDrawingScaleType().getUfe());
        m_PageProps.getDrawingScaleType().setValue(getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }

    void loadInhibitSnap() {
        loadValue(m_PageProps.getInhibitSnap());
    }

    void loadUIVisibility() {
        loadValue(m_PageProps.getUIVisibility().getUfe());
        m_PageProps.getUIVisibility().setValue(getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }

    void loadShdwType() {
        loadValue(m_PageProps.getShdwType().getUfe());
        m_PageProps.getShdwType().setValue(getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }

    void loadShdwObliqueAngle() {
        loadValue(m_PageProps.getShdwObliqueAngle());
    }

    void loadShdwScaleFactor() {
        loadValue(m_PageProps.getShdwScaleFactor());
    }

    void loadDrawingResizeType() {
        loadValue(m_PageProps.getDrawingResizeType().getUfe());
        m_PageProps.getDrawingResizeType().setValue(getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }
}
