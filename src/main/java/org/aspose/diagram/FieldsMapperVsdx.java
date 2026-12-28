package org.aspose.diagram;

/**
 * Mapper for Field class (Vsdx).
 */
class FieldsMapperVsdx extends VsdxMapperSection {

    private FieldCollection m_Fields;
    private Field m_Field;

    FieldsMapperVsdx(Node parentNode, FieldCollection fields, VsdxXmlHelper xmlHelper) {
        super(parentNode, xmlHelper);
        this.m_Fields = fields;
    }

    @Override
    protected void readChildElements() {
        NullableString element = new NullableString();
        element.setValue("");
        while (getXmlHelperR().readSectionElement(element, VsdxConst.SECTION)) {
            switch (element.getValue()) {
                case VsdxConst.ROW:
                    newField();
                    break;
                case DGConst.FieldConst.VALUE:
                    loadValue();
                    break;
                case DGConst.FieldConst.EDIT_MODE:
                    loadEditMode();
                    break;
                case DGConst.FieldConst.FORMAT:
                    loadFormat();
                    break;
                case DGConst.FieldConst.TYPE:
                    loadType();
                    break;
                case DGConst.FieldConst.UI_CAT:
                    loadUICat();
                    break;
                case DGConst.FieldConst.UI_COD:
                    loadUICod();
                    break;
                case DGConst.FieldConst.UI_FMT:
                    loadUIFmt();
                    break;
                case DGConst.FieldConst.CALENDAR:
                    loadCalendar();
                    break;
                case DGConst.FieldConst.OBJECT_KIND:
                    loadObjectKind();
                    break;
                default:
                    // No action for other elements
                    break;
            }
        }
    }

    void newField() {
        int ix = getXmlHelperR().readAttributeInt(DGConst.IX, ShareConst.INT_DEFAULT);
        if (m_Fields.isExist(ix)) {
            m_Field = m_Fields.get(ix);
        } else {
            m_Field = new Field(this.getNode());
            m_Field.setIX(ix);
            m_Fields.add(m_Field);
        }
    }

    void loadValue() {
        loadValue(m_Field.getValue().getUfev());
        m_Field.getValue().setVal(getXmlHelperR().readAttribute(VsdxConst.V, m_Field.getValue().getVal()));
        if (m_Field.getValue().getVal().length() == 0) { // java50640
            boolean backup = getXmlHelperR().isReadWhitespace();
            getXmlHelperR().setReadWhitespace(true);
            m_Field.getValue().setVal(getXmlHelperR().readTextValue());
            getXmlHelperR().setReadWhitespace(backup);
        }
    }

    void loadEditMode() {
        loadValue(m_Field.getEditMode());
    }

    void loadFormat() {
        loadValue(m_Field.getFormat().getUfev());
        m_Field.getFormat().setVal(getXmlHelperR().readAttribute(VsdxConst.V, m_Field.getFormat().getVal()));
    }

    void loadType() {
        loadValue(m_Field.getType().getUfe());
        m_Field.getType().setValue(getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }

    void loadUICat() {
        loadValue(m_Field.getUICat());
    }

    void loadUICod() {
        loadValue(m_Field.getUICod());
    }

    void loadUIFmt() {
        loadValue(m_Field.getUIFmt());
    }

    void loadCalendar() {
        loadValue(m_Field.getCalendar().getUfe());
        m_Field.getCalendar().setValue(getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }

    void loadObjectKind() {
        loadValue(m_Field.getObjectKind().getUfe());
        m_Field.getObjectKind().setValue(getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }
}
