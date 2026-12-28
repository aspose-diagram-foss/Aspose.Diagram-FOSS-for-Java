package org.aspose.diagram;

/**
 */
class ExpProtection {
    private Protection m_Protection;
    private XmlTextWriter m_writer;

    ExpProtection(Protection protection, XmlTextWriter writer) {
        this.m_Protection = protection;
        this.m_writer = writer;
    }

    void write() {
        writeLockWidth();
        writeLockHeight();
        writeLockMoveX();
        writeLockMoveY();
        writeLockAspect();
        writeLockDelete();
        writeLockBegin();
        writeLockEnd();
        writeLockRotate();
        writeLockCrop();
        writeLockVtxEdit();
        writeLockTextEdit();
        writeLockFormat();
        writeLockGroup();
        writeLockCalcWH();
        writeLockSelect();
        writeLockCustProp();
    }

    void writeLockWidth() {
        m_writer.saveValue(DGConst.ProtectionConst.LOCK_WIDTH, m_Protection.getLockWidth());
    }

    void writeLockHeight() {
        m_writer.saveValue(DGConst.ProtectionConst.LOCK_HEIGHT, m_Protection.getLockHeight());
    }

    void writeLockMoveX() {
        m_writer.saveValue(DGConst.ProtectionConst.LOCK_MOVE_X, m_Protection.getLockMoveX());
    }

    void writeLockMoveY() {
        m_writer.saveValue(DGConst.ProtectionConst.LOCK_MOVE_Y, m_Protection.getLockMoveY());
    }

    void writeLockAspect() {
        m_writer.saveValue(DGConst.ProtectionConst.LOCK_ASPECT, m_Protection.getLockAspect());
    }

    void writeLockDelete() {
        m_writer.saveValue(DGConst.ProtectionConst.LOCK_DELETE, m_Protection.getLockDelete());
    }

    void writeLockBegin() {
        m_writer.saveValue(DGConst.ProtectionConst.LOCK_BEGIN, m_Protection.getLockBegin());
    }

    void writeLockEnd() {
        m_writer.saveValue(DGConst.ProtectionConst.LOCK_END, m_Protection.getLockEnd());
    }

    void writeLockRotate() {
        m_writer.saveValue(DGConst.ProtectionConst.LOCK_ROTATE, m_Protection.getLockRotate());
    }

    void writeLockCrop() {
        m_writer.saveValue(DGConst.ProtectionConst.LOCK_CROP, m_Protection.getLockCrop());
    }

    void writeLockVtxEdit() {
        m_writer.saveValue(DGConst.ProtectionConst.LOCK_VTX_EDIT, m_Protection.getLockVtxEdit());
    }

    void writeLockTextEdit() {
        m_writer.saveValue(DGConst.ProtectionConst.LOCK_TEXT_EDIT, m_Protection.getLockTextEdit());
    }

    void writeLockFormat() {
        m_writer.saveValue(DGConst.ProtectionConst.LOCK_FORMAT, m_Protection.getLockFormat());
    }

    void writeLockGroup() {
        m_writer.saveValue(DGConst.ProtectionConst.LOCK_GROUP, m_Protection.getLockGroup());
    }

    void writeLockCalcWH() {
        m_writer.saveValue(DGConst.ProtectionConst.LOCK_CALC_WH, m_Protection.getLockCalcWH());
    }

    void writeLockSelect() {
        m_writer.saveValue(DGConst.ProtectionConst.LOCK_SELECT, m_Protection.getLockSelect());
    }

    void writeLockCustProp() {
        m_writer.saveValue(DGConst.ProtectionConst.LOCK_CUST_PROP, m_Protection.getLockCustProp());
    }
}
