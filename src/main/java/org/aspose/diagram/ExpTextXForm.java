package org.aspose.diagram;

class ExpTextXForm {
    private TextXForm m_TextXForm;
    private XmlTextWriter m_writer;

    ExpTextXForm(TextXForm textXForm, XmlTextWriter writer) {
        this.m_TextXForm = textXForm;
        this.m_writer = writer;
    }

    void write() {
        writeTxtPinX();
        writeTxtPinY();
        writeTxtWidth();
        writeTxtHeight();
        writeTxtLocPinX();
        writeTxtLocPinY();
        writeTxtAngle();
    }

    void writeTxtPinX() {
        m_writer.saveValue(DGConst.TextXFormConst.TXT_PIN_X, m_TextXForm.getTxtPinX());
    }

    void writeTxtPinY() {
        m_writer.saveValue(DGConst.TextXFormConst.TXT_PIN_Y, m_TextXForm.getTxtPinY());
    }

    void writeTxtWidth() {
        m_writer.saveValue(DGConst.TextXFormConst.TXT_WIDTH, m_TextXForm.getTxtWidth());
    }

    void writeTxtHeight() {
        m_writer.saveValue(DGConst.TextXFormConst.TXT_HEIGHT, m_TextXForm.getTxtHeight());
    }

    void writeTxtLocPinX() {
        m_writer.saveValue(DGConst.TextXFormConst.TXT_LOC_PIN_X, m_TextXForm.getTxtLocPinX());
    }

    void writeTxtLocPinY() {
        m_writer.saveValue(DGConst.TextXFormConst.TXT_LOC_PIN_Y, m_TextXForm.getTxtLocPinY());
    }

    void writeTxtAngle() {
        m_writer.saveValue(DGConst.TextXFormConst.TXT_ANGLE, m_TextXForm.getTxtAngle());
    }
}
