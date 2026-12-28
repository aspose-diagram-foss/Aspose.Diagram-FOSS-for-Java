package org.aspose.diagram;

/**
 * Mapper for Misc class (Vsdx).
 */
class MiscMapperVsdx extends VsdxMapper {
    private Misc m_Misc;

    MiscMapperVsdx(Misc misc, VsdxXmlHelper xmlHelper) {
        super(misc.getNode(), xmlHelper);
        this.m_Misc = misc;
    }

    void loadChildElements(String value) {
        switch (value) {
            case DGConst.MiscConst.NO_OBJ_HANDLES:
                loadNoObjHandles();
                break;
            case DGConst.MiscConst.NON_PRINTING:
                loadNonPrinting();
                break;
            case DGConst.MiscConst.NO_CTL_HANDLES:
                loadNoCtlHandles();
                break;
            case DGConst.MiscConst.NO_ALIGN_BOX:
                loadNoAlignBox();
                break;
            case DGConst.MiscConst.UPDATE_ALIGN_BOX:
                loadUpdateAlignBox();
                break;
            case DGConst.MiscConst.HIDE_TEXT:
                loadHideText();
                break;
            case DGConst.MiscConst.DYN_FEEDBACK:
                loadDynFeedback();
                break;
            case DGConst.MiscConst.GLUE_TYPE:
                loadGlueType();
                break;
            case DGConst.MiscConst.WALK_PREFERENCE:
                loadWalkPreference();
                break;
            case DGConst.MiscConst.BEG_TRIGGER:
                loadBegTrigger();
                break;
            case DGConst.MiscConst.END_TRIGGER:
                loadEndTrigger();
                break;
            case DGConst.MiscConst.OBJ_TYPE:
                loadObjType();
                break;
            case DGConst.MiscConst.COMMENT:
                loadComment();
                break;
            case DGConst.MiscConst.IS_DROP_SOURCE:
                loadIsDropSource();
                break;
            case DGConst.MiscConst.NO_LIVE_DYNAMICS:
                loadNoLiveDynamics();
                break;
            case DGConst.MiscConst.LOCALIZE_MERGE:
                loadLocalizeMerge();
                break;
            case DGConst.MiscConst.CALENDAR:
                loadCalendar();
                break;
            case DGConst.MiscConst.LANG_ID:
                loadLangID();
                break;
            case DGConst.MiscConst.SHAPE_KEYWORDS:
                loadShapeKeywords();
                break;
            case DGConst.MiscConst.DROP_ON_PAGE_SCALE:
                loadDropOnPageScale();
                break;
            case DGConst.MiscConst.IS_REPLACE_LOCK_SHAPE_DATA:
                loadIsReplaceLockShapeData();
                break;
            default:
                // No action for unknown elements
                break;
        }
    }

    void loadNoObjHandles() {
        loadValue(m_Misc.getNoObjHandles());
    }

    void loadNonPrinting() {
        loadValue(m_Misc.getNonPrinting());
    }

    void loadNoCtlHandles() {
        loadValue(m_Misc.getNoCtlHandles());
    }

    void loadNoAlignBox() {
        loadValue(m_Misc.getNoAlignBox());
    }

    void loadUpdateAlignBox() {
        loadValue(m_Misc.getUpdateAlignBox());
    }

    void loadHideText() {
        loadValue(m_Misc.getHideText());
    }

    void loadDynFeedback() {
        loadValue(m_Misc.getDynFeedback().getUfe());
        m_Misc.getDynFeedback().setValue(
                (int) getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }

    void loadGlueType() {
        loadValue(m_Misc.getGlueType().getUfe());
        m_Misc.getGlueType().setValue(
                (int) getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }

    void loadWalkPreference() {
        loadValue(m_Misc.getWalkPreference().getUfe());
        m_Misc.getWalkPreference().setValue(
                (int) getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }

    void loadBegTrigger() {
        loadValue(m_Misc.getBegTrigger());
    }

    void loadEndTrigger() {
        loadValue(m_Misc.getEndTrigger());
    }

    void loadIsReplaceLockShapeData() {
        loadValue(m_Misc.getIsReplaceLockShapeData());
    }

    void loadObjType() {
        loadValue(m_Misc.getObjType().getUfe());
        m_Misc.getObjType().setValue(
                (int) getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }

    void loadComment() {
        loadValue(m_Misc.getComment());
    }

    void loadIsDropSource() {
        loadValue(m_Misc.getIsDropSource());
    }

    void loadNoLiveDynamics() {
        loadValue(m_Misc.getNoLiveDynamics());
    }

    void loadLocalizeMerge() {
        loadValue(m_Misc.getLocalizeMerge());
    }

    void loadCalendar() {
        loadValue(m_Misc.getCalendar().getUfe());
        m_Misc.getCalendar().setValue(
                (int) getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }

    void loadLangID() {
        loadValue(m_Misc.getLangID().getUfe());
        String cultureName = getXmlHelperR().readAttribute(VsdxConst.V, "");
        m_Misc.getLangID().setValue(VsdxUtils.cultureNameToLangID(cultureName));
    }

    void loadShapeKeywords() {
        loadValue(m_Misc.getShapeKeywords());
    }

    void loadDropOnPageScale() {
        loadValue(m_Misc.getDropOnPageScale());
    }

}
