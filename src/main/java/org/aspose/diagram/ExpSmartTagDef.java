package org.aspose.diagram;

/**
 */
class ExpSmartTagDef {
    private SmartTagDef m_SmartTagDef;
    private XmlTextWriter m_writer;

    ExpSmartTagDef(SmartTagDef smartTagDef, XmlTextWriter writer) {
        this.m_SmartTagDef = smartTagDef;
        this.m_writer = writer;
    }

    void write() {
        m_writer.writeStartElement(VsdxConst.ROW);
        m_writer.writeAttribute(DGConst.IX, m_SmartTagDef.getID());
        m_writer.writeAttributeString(VsdxConst.N, m_SmartTagDef.getNameU());
        writeX();
        writeY();
        writeTagName();
        writeXJustify();
        writeYJustify();
        writeDisplayMode();
        writeButtonFace();
        writeDisabled();
        writeDescription();
        m_writer.writeEndElement();
    }

    void writeX() {
        m_writer.saveValue(DGConst.SmartTagDefConst.X, m_SmartTagDef.getX());
    }

    void writeY() {
        m_writer.saveValue(DGConst.SmartTagDefConst.Y, m_SmartTagDef.getY());
    }

    void writeTagName() {
        m_writer.saveValue(DGConst.SmartTagDefConst.TAG_NAME, m_SmartTagDef.getTagName());
    }

    void writeXJustify() {
        m_writer.saveValue(DGConst.SmartTagDefConst.X_JUSTIFY,
                m_SmartTagDef.getXJustify().getUfe(),
                (int) m_SmartTagDef.getXJustify().getValue());
    }

    void writeYJustify() {
        m_writer.saveValue(DGConst.SmartTagDefConst.Y_JUSTIFY,
                m_SmartTagDef.getYJustify().getUfe(),
                (int) m_SmartTagDef.getYJustify().getValue());
    }

    void writeDisplayMode() {
        m_writer.saveValue(DGConst.SmartTagDefConst.DISPLAY_MODE,
                m_SmartTagDef.getDisplayMode().getUfe(),
                (int) m_SmartTagDef.getDisplayMode().getValue());
    }

    void writeButtonFace() {
        m_writer.saveValue(DGConst.SmartTagDefConst.BUTTON_FACE, m_SmartTagDef.getButtonFace());
    }

    void writeDisabled() {
        m_writer.saveValue(DGConst.SmartTagDefConst.DISABLED, m_SmartTagDef.getDisabled());
    }

    void writeDescription() {
        m_writer.saveValue(DGConst.SmartTagDefConst.DESCRIPTION, m_SmartTagDef.getDescription());
    }
}
