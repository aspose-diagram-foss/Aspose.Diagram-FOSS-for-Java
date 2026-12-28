package org.aspose.diagram;

/**
 */
class ExpField {
    private Field m_field;
    private XmlTextWriter m_writer;

    ExpField(Field field, XmlTextWriter writer) {
        this.m_field = field;
        this.m_writer = writer;
    }

    void write() {
        m_writer.writeStartElement(VsdxConst.ROW);
        m_writer.writeAttribute(DGConst.IX, m_field.getIX());

        writeValue();

        writeFormat();
        writeType();
        writeUICat();
        writeUICod();
        writeUIFmt();
        writeCalendar();
        writeObjectKind();

        m_writer.writeEndElement();
    }

    void writeValue() {
        m_writer.saveValue(DGConst.FieldConst.VALUE, m_field.getValue());
    }

    void writeEditMode() {
        m_writer.saveValue(DGConst.FieldConst.EDIT_MODE, m_field.getEditMode());
    }

    void writeFormat() {
        m_writer.saveValue(DGConst.FieldConst.FORMAT, m_field.getFormat());
    }

    void writeType() {
        m_writer.saveValue(DGConst.FieldConst.TYPE,
                m_field.getType().getUfe(),
                m_field.getType().getValue());
    }

    void writeUICat() {
        m_writer.saveValue(DGConst.FieldConst.UI_CAT, m_field.getUICat());
    }

    void writeUICod() {
        m_writer.saveValue(DGConst.FieldConst.UI_COD, m_field.getUICod());
    }

    void writeUIFmt() {
        m_writer.saveValue(DGConst.FieldConst.UI_FMT, m_field.getUIFmt());
    }

    void writeCalendar() {
        m_writer.saveValue(DGConst.FieldConst.CALENDAR,
                m_field.getCalendar().getUfe(),
                m_field.getCalendar().getValue());
    }

    void writeObjectKind() {
        m_writer.saveValue(DGConst.FieldConst.OBJECT_KIND,
                m_field.getObjectKind().getUfe(),
                m_field.getObjectKind().getValue());
    }
}
