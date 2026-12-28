package org.aspose.diagram;

/**
 * Mapper for Protection class (Vscd).
 */
class ProtectionMapperVsdx extends VsdxMapper {

    // Private fields
    private Protection m_Protection;

    /**
     * Constructor.
     *
     * @param protection the Protection instance
     * @param xmlHelper  the VsdxXmlHelper instance
     */
    ProtectionMapperVsdx(Protection protection, VsdxXmlHelper xmlHelper) {
        super(protection.getNode(), xmlHelper);
        this.m_Protection = protection;
    }

    /**
     * Loads child elements based on the provided value.
     *
     * @param value the element name
     */
    void loadChildElements(String value) {
        switch (value) {
            case DGConst.ProtectionConst.LOCK_WIDTH:
                loadLockWidth();
                break;
            case DGConst.ProtectionConst.LOCK_HEIGHT:
                loadLockHeight();
                break;
            case DGConst.ProtectionConst.LOCK_MOVE_X:
                loadLockMoveX();
                break;
            case DGConst.ProtectionConst.LOCK_MOVE_Y:
                loadLockMoveY();
                break;
            case DGConst.ProtectionConst.LOCK_ASPECT:
                loadLockAspect();
                break;
            case DGConst.ProtectionConst.LOCK_DELETE:
                loadLockDelete();
                break;
            case DGConst.ProtectionConst.LOCK_BEGIN:
                loadLockBegin();
                break;
            case DGConst.ProtectionConst.LOCK_END:
                loadLockEnd();
                break;
            case DGConst.ProtectionConst.LOCK_ROTATE:
                loadLockRotate();
                break;
            case DGConst.ProtectionConst.LOCK_CROP:
                loadLockCrop();
                break;
            case DGConst.ProtectionConst.LOCK_VTX_EDIT:
                loadLockVtxEdit();
                break;
            case DGConst.ProtectionConst.LOCK_TEXT_EDIT:
                loadLockTextEdit();
                break;
            case DGConst.ProtectionConst.LOCK_FORMAT:
                loadLockFormat();
                break;
            case DGConst.ProtectionConst.LOCK_GROUP:
                loadLockGroup();
                break;
            case DGConst.ProtectionConst.LOCK_CALC_WH:
                loadLockCalcWH();
                break;
            case DGConst.ProtectionConst.LOCK_SELECT:
                loadLockSelect();
                break;
            case DGConst.ProtectionConst.LOCK_CUST_PROP:
                loadLockCustProp();
                break;
            case DGConst.ProtectionConst.LOCK_FROM_GROUP_FORMAT:
                loadLockFromGroupFormat();
                break;
            case DGConst.ProtectionConst.LOCK_THEME_COLORS:
                loadLockThemeColors();
                break;
            case DGConst.ProtectionConst.LOCK_THEME_EFFECTS:
                loadLockThemeEffects();
                break;
            default:
                // No action for unrecognized values
                break;
        }
    }

    // -------------------------------------------------------------------------
    // Load methods for each protection flag
    // -------------------------------------------------------------------------

    void loadLockWidth() {
        loadValue(m_Protection.getLockWidth());
    }

    void loadLockHeight() {
        loadValue(m_Protection.getLockHeight());
    }

    void loadLockMoveX() {
        loadValue(m_Protection.getLockMoveX());
    }

    void loadLockMoveY() {
        loadValue(m_Protection.getLockMoveY());
    }

    void loadLockAspect() {
        loadValue(m_Protection.getLockAspect());
    }

    void loadLockDelete() {
        loadValue(m_Protection.getLockDelete());
    }

    void loadLockBegin() {
        loadValue(m_Protection.getLockBegin());
    }

    void loadLockEnd() {
        loadValue(m_Protection.getLockEnd());
    }

    void loadLockRotate() {
        loadValue(m_Protection.getLockRotate());
    }

    void loadLockCrop() {
        loadValue(m_Protection.getLockCrop());
    }

    void loadLockVtxEdit() {
        loadValue(m_Protection.getLockVtxEdit());
    }

    void loadLockTextEdit() {
        loadValue(m_Protection.getLockTextEdit());
    }

    void loadLockFormat() {
        loadValue(m_Protection.getLockFormat());
    }

    void loadLockGroup() {
        loadValue(m_Protection.getLockGroup());
    }

    void loadLockCalcWH() {
        loadValue(m_Protection.getLockCalcWH());
    }

    void loadLockSelect() {
        loadValue(m_Protection.getLockSelect());
    }

    void loadLockCustProp() {
        loadValue(m_Protection.getLockCustProp());
    }

    void loadLockFromGroupFormat() {
        loadValue(m_Protection.getLockFromGroupFormat());
    }

    void loadLockThemeColors() {
        loadValue(m_Protection.getLockThemeColors());
    }

    void loadLockThemeEffects() {
        loadValue(m_Protection.getLockThemeEffects());
    }

    
}
