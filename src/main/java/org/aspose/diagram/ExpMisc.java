package org.aspose.diagram;

class ExpMisc {
    private Misc m_misc;
    private XmlTextWriter m_writer;

    ExpMisc(Misc misc, XmlTextWriter writer) {
        this.m_misc = misc;
        this.m_writer = writer;
    }

    void write() {
        writeNoObjHandles();
        writeNonPrinting();
        writeNoCtlHandles();
        writeNoAlignBox();
        writeUpdateAlignBox();
        writeHideText();
        writeDynFeedback();
        writeGlueType();
        writeWalkPreference();
        writeBegTrigger();
        writeEndTrigger();
        writeObjType();
        writeComment();
        writeIsDropSource();
        writeIsReplaceLockShapeData();
        writeNoLiveDynamics();
        writeLocalizeMerge();
        writeCalendar();
        writeLangID();
        writeShapeKeywords();
        writeDropOnPageScale();
    }

    void writeNoObjHandles() {
        m_writer.saveValue(DGConst.MiscConst.NO_OBJ_HANDLES, m_misc.getNoObjHandles());
    }

    void writeNonPrinting() {
        m_writer.saveValue(DGConst.MiscConst.NON_PRINTING, m_misc.getNonPrinting());
    }

    void writeNoCtlHandles() {
        m_writer.saveValue(DGConst.MiscConst.NO_CTL_HANDLES, m_misc.getNoCtlHandles());
    }

    void writeNoAlignBox() {
        m_writer.saveValue(DGConst.MiscConst.NO_ALIGN_BOX, m_misc.getNoAlignBox());
    }

    void writeUpdateAlignBox() {
        m_writer.saveValue(DGConst.MiscConst.UPDATE_ALIGN_BOX, m_misc.getUpdateAlignBox());
    }

    void writeHideText() {
        m_writer.saveValue(DGConst.MiscConst.HIDE_TEXT, m_misc.getHideText());
    }

    void writeDynFeedback() {
        m_writer.saveValue(DGConst.MiscConst.DYN_FEEDBACK,
                m_misc.getDynFeedback().getUfe(),
                (int) m_misc.getDynFeedback().getValue());
    }

    void writeGlueType() {
        m_writer.saveValue(DGConst.MiscConst.GLUE_TYPE,
                m_misc.getGlueType().getUfe(),
                (int) m_misc.getGlueType().getValue());
    }

    void writeWalkPreference() {
        m_writer.saveValue(DGConst.MiscConst.WALK_PREFERENCE,
                m_misc.getWalkPreference().getUfe(),
                (int) m_misc.getWalkPreference().getValue());
    }

    void writeBegTrigger() {
        m_writer.saveValue(DGConst.MiscConst.BEG_TRIGGER, m_misc.getBegTrigger());
    }

    void writeEndTrigger() {
        m_writer.saveValue(DGConst.MiscConst.END_TRIGGER, m_misc.getEndTrigger());
    }

    void writeObjType() {
        m_writer.saveValue(DGConst.MiscConst.OBJ_TYPE,
                m_misc.getObjType().getUfe(),
                (int) m_misc.getObjType().getValue());
    }

    void writeComment() {
        m_writer.saveValue(DGConst.MiscConst.COMMENT, m_misc.getComment());
    }

    void writeIsReplaceLockShapeData() {
        m_writer.saveValue(DGConst.MiscConst.IS_REPLACE_LOCK_SHAPE_DATA, m_misc.getIsReplaceLockShapeData());
    }

    void writeIsDropSource() {
        m_writer.saveValue(DGConst.MiscConst.IS_DROP_SOURCE, m_misc.getIsDropSource());
    }

    void writeNoLiveDynamics() {
        m_writer.saveValue(DGConst.MiscConst.NO_LIVE_DYNAMICS, m_misc.getNoLiveDynamics());
    }

    void writeLocalizeMerge() {
        m_writer.saveValue(DGConst.MiscConst.LOCALIZE_MERGE, m_misc.getLocalizeMerge());
    }

    void writeCalendar() {
        m_writer.saveValue(DGConst.MiscConst.CALENDAR,
                m_misc.getCalendar().getUfe(),
                (int) m_misc.getCalendar().getValue());
    }

    void writeLangID() {
        m_writer.saveValue(DGConst.MiscConst.LANG_ID, m_misc.getLangID());
    }

    void writeShapeKeywords() {
        m_writer.saveValue(DGConst.MiscConst.SHAPE_KEYWORDS, m_misc.getShapeKeywords());
    }

    void writeDropOnPageScale() {
        m_writer.saveValue(DGConst.MiscConst.DROP_ON_PAGE_SCALE, m_misc.getDropOnPageScale());
    }
}
