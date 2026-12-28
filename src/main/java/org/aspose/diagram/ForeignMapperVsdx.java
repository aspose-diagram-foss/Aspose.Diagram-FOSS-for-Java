package org.aspose.diagram;

/**
 * Mapper for ForeignMapperVsdx class (Vsdx).
 */
class ForeignMapperVsdx extends VsdxMapper {

    // Private fields
    private Foreign m_Foreign;

    /**
     * Constructor.
     */
    ForeignMapperVsdx(Foreign foreign, VsdxXmlHelper xmlHelper) {
        super(foreign.getNode(), xmlHelper);
        this.m_Foreign = foreign;
    }

    void loadChildElements(String value) {
        switch (value) {
            case DGConst.ForeignConst.IMG_OFFSET_X:
                loadImgOffsetX();
                break;
            case DGConst.ForeignConst.IMG_OFFSET_Y:
                loadImgOffsetY();
                break;
            case DGConst.ForeignConst.IMG_WIDTH:
                loadImgWidth();
                break;
            case DGConst.ForeignConst.IMG_HEIGHT:
                loadImgHeight();
                break;
        }
    }

    @Override
    protected void readAttributes() {
        m_Foreign.setDel(getXmlHelperR().readAttributeBool(DGConst.DEL, m_Foreign.getDel()));
    }

    void loadImgOffsetX() {
        loadValue(m_Foreign.getImgOffsetX());
    }

    void loadImgOffsetY() {
        loadValue(m_Foreign.getImgOffsetY());
    }

    void loadImgWidth() {
        loadValue(m_Foreign.getImgWidth());
    }

    void loadImgHeight() {
        loadValue(m_Foreign.getImgHeight());
    }

    
}
