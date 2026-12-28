package org.aspose.diagram;

class ExpXForm {
    private XForm m_xform;
    private XmlTextWriter m_writer;

    ExpXForm(XForm xform, XmlTextWriter writer) {
        this.m_xform = xform;
        this.m_writer = writer;
    }

    void write() {
        writePinX();
        writePinY();
        writeWidth();
        writeHeight();
        writeLocPinX();
        writeLocPinY();
        writeAngle();
        writeFlipX();
        writeFlipY();
        writeResizeMode();
    }

    void writePinX() {
        if (!m_xform.isSetMasterValue() || m_xform.isHasPinX()) {
            m_writer.saveValue(DGConst.XFormConst.PIN_X, m_xform.getPinX());
        }
    }

    void writePinY() {
        if (!m_xform.isSetMasterValue() || m_xform.isHasPinY()) {
            m_writer.saveValue(DGConst.XFormConst.PIN_Y, m_xform.getPinY());
        }
    }

    void writeWidth() {
        if (!m_xform.isSetMasterValue() || m_xform.isHasWidth()) {
            m_writer.saveValue(DGConst.XFormConst.WIDTH, m_xform.getWidth());
        }
    }

    void writeHeight() {
        if (!m_xform.isSetMasterValue() || m_xform.isHasHeight()) {
            m_writer.saveValue(DGConst.XFormConst.HEIGHT, m_xform.getHeight());
        }
    }

    void writeLocPinX() {
        if (!m_xform.isSetMasterValue() || m_xform.isHasLocPinX()) {
            m_writer.saveValue(DGConst.XFormConst.LOC_PIN_X, m_xform.getLocPinX());
        }
    }

    void writeLocPinY() {
        if (!m_xform.isSetMasterValue() || m_xform.isHasLocPinY()) {
            m_writer.saveValue(DGConst.XFormConst.LOC_PIN_Y, m_xform.getLocPinY());
        }
    }

    void writeAngle() {
        if (!m_xform.isSetMasterValue() || m_xform.isHasAngle()) {
            m_writer.saveValue(DGConst.XFormConst.ANGLE, m_xform.getAngle());
        }
    }

    void writeFlipX() {
        if (!m_xform.isSetMasterValue() || m_xform.isHasFlipX()) {
            m_writer.saveValue(DGConst.XFormConst.FLIP_X, m_xform.getFlipX());
        }
    }

    void writeFlipY() {
        if (!m_xform.isSetMasterValue() || m_xform.isHasFlipY()) {
            m_writer.saveValue(DGConst.XFormConst.FLIP_Y, m_xform.getFlipY());
        }
    }

    void writeResizeMode() {
        if (!m_xform.isSetMasterValue() || m_xform.isHasResizeMode()) {
            m_writer.saveValue(
                DGConst.XFormConst.RESIZE_MODE,
                m_xform.getResizeMode().getUfe(),
                (int) m_xform.getResizeMode().getValue()
            );
        }
    }
}
