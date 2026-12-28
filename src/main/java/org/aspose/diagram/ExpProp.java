package org.aspose.diagram;

/**
 */
class ExpProp {
    private Prop m_prop;
    private Prop m_mastreProp;
    private XmlTextWriter m_writer;
    private VSDXWriterHelper m_helper;

    ExpProp(Prop prop, XmlTextWriter writer, Prop mastreProp) {
        this.m_prop = prop;
        this.m_mastreProp = mastreProp;
        this.m_writer = writer;
        this.m_helper = new VSDXWriterHelper(writer);
    }

    void write() {
        m_writer.writeStartElement(VsdxConst.ROW);
        if (m_prop.getName().length() > 0) {
            m_writer.writeAttributeString(VsdxConst.N, m_prop.getName());
        } else if (m_prop.getNameU().length() > 0) {
            m_writer.writeAttributeString(VsdxConst.N, m_prop.getNameU());
        }
        m_writer.writeBoolAttribute(DGConst.DEL, m_prop.getDel());

        if (m_mastreProp == null || !m_prop.getValue().equals(m_mastreProp.getValue())) {
            writeValue();
        }
        if (m_mastreProp == null || !m_prop.getPrompt().equals(m_mastreProp.getPrompt())) {
            writePrompt();
        }
        if (m_mastreProp == null || !m_prop.getLabel().equals(m_mastreProp.getLabel())) {
            writeLabel();
        }
        if (m_mastreProp == null || !m_prop.getFormat().equals(m_mastreProp.getFormat())) {
            writeFormat();
        }
        if (m_mastreProp == null || !m_prop.getType().equals(m_mastreProp.getType())) {
            writeType();
        }
        if (m_mastreProp == null || !m_prop.getSortKey().equals(m_mastreProp.getSortKey())) {
            writeSortKey();
        }
        if (m_mastreProp == null || !m_prop.getInvisible().equals(m_mastreProp.getInvisible())) {
            writeInvisible();
        }
        if (m_mastreProp == null || !m_prop.getVerify().equals(m_mastreProp.getVerify())) {
            writeVerify();
        }
        if (m_mastreProp == null || !m_prop.getLangID().equals(m_mastreProp.getLangID())) {
            writeLangID();
        }
        if (m_mastreProp == null || !m_prop.getCalendar().equals(m_mastreProp.getCalendar())) {
            writeCalendar();
        }
        m_writer.writeEndElement();
    }

    void writeValue() {
        if (m_prop.getType().getValue() == TypePropValue.STRING && m_prop.getValue().getUfev() != null) {
            m_prop.getValue().getUfev().setUnit(MeasureConst.STR);
        }
        m_writer.saveValue(DGConst.PropConst.VALUE, m_prop.getValue());
    }

    void writePrompt() {
        m_writer.saveValue(DGConst.PropConst.PROMPT, m_prop.getPrompt());
    }

    void writeLabel() {
        m_writer.saveValue(DGConst.PropConst.LABEL, m_prop.getLabel());
    }

    void writeFormat() {
        m_writer.saveValue(DGConst.PropConst.FORMAT, m_prop.getFormat());
    }

    void writeType() {
        m_writer.saveValue(DGConst.PropConst.TYPE, m_prop.getType().getUfe(), (int) m_prop.getType().getValue());
    }

    void writeSortKey() {
        m_writer.saveValue(DGConst.PropConst.SORT_KEY, m_prop.getSortKey());
    }

    void writeInvisible() {
        m_writer.saveValue(DGConst.PropConst.INVISIBLE, m_prop.getInvisible());
    }

    void writeVerify() {
        m_writer.saveValue(DGConst.PropConst.VERIFY, m_prop.getVerify());
    }

    void writeLangID() {
        m_writer.saveValue(DGConst.PropConst.LANG_ID, m_prop.getLangID());
    }

    void writeCalendar() {
        m_writer.saveValue(DGConst.PropConst.CALENDAR, m_prop.getCalendar().getUfe(), (int) m_prop.getCalendar().getValue());
    }
}
