package org.aspose.diagram;

class ExpControl {
    private Control m_control;
    private XmlTextWriter m_writer;

    ExpControl(Control cn, XmlTextWriter writer) {
        this.m_control = cn;
        this.m_writer = writer;
    }

    void write() {
        m_writer.writeStartElement(VsdxConst.ROW);
        m_writer.writeAttributeString(VsdxConst.N, m_control.getName());

        writeX();
        writeY();
        writeXDyn();
        writeYDyn();
        writeXCon();
        writeYCon();
        writeCanGlue();
        writePrompt();

        m_writer.writeEndElement();
    }

    void writeX() {
        m_writer.saveValue(DGConst.ControlConst.X, m_control.getX());
    }

    void writeY() {
        m_writer.saveValue(DGConst.ControlConst.Y, m_control.getY());
    }

    void writeXDyn() {
        m_writer.saveValue(DGConst.ControlConst.X_DYN, m_control.getXDyn());
    }

    void writeYDyn() {
        m_writer.saveValue(DGConst.ControlConst.Y_DYN, m_control.getYDyn());
    }

    void writeXCon() {
        // XCon is assumed to be an object with fields/properties Ufe and Value.
        // Value is cast to int as in the original code.
        m_writer.saveValue(DGConst.ControlConst.X_CON,
                m_control.getXCon().getUfe(),
                (int) m_control.getXCon().getValue());
    }

    void writeYCon() {
        // YCon is assumed to be an object with fields/properties Ufe and Value.
        // Value is cast to int as in the original code.
        m_writer.saveValue(DGConst.ControlConst.Y_CON,
                m_control.getYCon().getUfe(),
                (int) m_control.getYCon().getValue());
    }

    void writeCanGlue() {
        // CanGlue is a boolean property; getter becomes isCanGlue().
        m_writer.saveValue(DGConst.ControlConst.CAN_GLUE, m_control.getCanGlue());
    }

    void writePrompt() {
        m_writer.saveValue(DGConst.ControlConst.PROMPT, m_control.getPrompt());
    }
}
