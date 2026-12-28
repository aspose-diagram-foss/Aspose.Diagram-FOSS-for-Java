package org.aspose.diagram;

/**
 * Mapper for DocumentProperty class (XML).
 */
class XFormMapperVsdx extends VsdxMapper {

    // Private fields
    private XForm m_xForm;

    // Public Constructors
    XFormMapperVsdx(XForm xForm, VsdxXmlHelper xmlHelper) {
        super(xForm.getNode(), xmlHelper);
        this.m_xForm = xForm;
    }

    void loadChildElements(String value) {
        switch (value) {
            case DGConst.XFormConst.PIN_X:
                loadPinX();
                break;
            case DGConst.XFormConst.PIN_Y:
                loadPinY();
                break;
            case DGConst.XFormConst.WIDTH:
                loadWidth();
                break;
            case DGConst.XFormConst.HEIGHT:
                loadHeight();
                break;
            case DGConst.XFormConst.LOC_PIN_X:
                loadLocPinX();
                break;
            case DGConst.XFormConst.LOC_PIN_Y:
                loadLocPinY();
                break;
            case DGConst.XFormConst.ANGLE:
                loadAngle();
                break;
            case DGConst.XFormConst.FLIP_X:
                loadFlipX();
                break;
            case DGConst.XFormConst.FLIP_Y:
                loadFlipY();
                break;
            case DGConst.XFormConst.RESIZE_MODE:
                loadResizeMode();
                break;
            default:
                // No action for other values
                break;
        }
    }

    void loadPinX() {
        this.m_xForm.setHasPinX(true);
        loadValue(this.m_xForm.getPinX());
    }

    void loadPinY() {
        this.m_xForm.setHasPinY(true);
        loadValue(this.m_xForm.getPinY());
    }

    void loadWidth() {
        this.m_xForm.setHasWidth(true);
        loadValue(this.m_xForm.getWidth());
    }

    void loadHeight() {
        this.m_xForm.setHasHeight(true);
        loadValue(this.m_xForm.getHeight());
    }

    void loadLocPinX() {
        this.m_xForm.setHasLocPinX(true);
        loadValue(this.m_xForm.getLocPinX());
    }

    void loadLocPinY() {
        this.m_xForm.setHasLocPinY(true);
        loadValue(this.m_xForm.getLocPinY());
    }

    void loadAngle() {
        this.m_xForm.setHasAngle(true);
        loadValue(this.m_xForm.getAngle());
    }

    void loadFlipX() {
        this.m_xForm.setHasFlipX(true);
        loadValue(this.m_xForm.getFlipX());
    }

    void loadFlipY() {
        this.m_xForm.setHasLocPinY(true);
        loadValue(this.m_xForm.getFlipY());
    }

    void loadResizeMode() {
        this.m_xForm.setHasResizeMode(true);
        loadValue(this.m_xForm.getResizeMode().getUfe());
        this.m_xForm.getResizeMode().setValue(
                getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }

}
