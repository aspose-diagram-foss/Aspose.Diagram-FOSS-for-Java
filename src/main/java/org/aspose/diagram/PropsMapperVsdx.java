package org.aspose.diagram;

/**
 * Mapper for ForeignData class (Vsdx).
 */
class PropsMapperVsdx extends VsdxMapperSection {

    // Private fields
    private Prop m_Prop;
    private PropCollection m_Props;

    // Public constructor
    /** Mapper for ForeignData class (Vsdx). */
    PropsMapperVsdx(Node parentNode, PropCollection props, VsdxXmlHelper xmlHelper) {
        super(parentNode, xmlHelper);
        this.m_Props = props;
    }

    // Protected overridden method
    @Override
    protected void readChildElements() {
        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readSectionElement(element, VsdxConst.SECTION)) {
            switch (element.getValue()) {
                case VsdxConst.ROW:
                    newProp();
                    break;
                case DGConst.PropConst.VALUE:
                    loadValue();
                    break;
                case DGConst.PropConst.PROMPT:
                    loadPrompt();
                    break;
                case DGConst.PropConst.LABEL:
                    loadLabel();
                    break;
                case DGConst.PropConst.FORMAT:
                    loadFormat();
                    break;
                case DGConst.PropConst.SORT_KEY:
                    loadSortKey();
                    break;
                case DGConst.PropConst.TYPE:
                    loadType();
                    break;
                case DGConst.PropConst.INVISIBLE:
                    loadInvisible();
                    break;
                case DGConst.PropConst.VERIFY:
                    loadVerify();
                    break;
                case DGConst.PropConst.LANG_ID:
                    loadLangID();
                    break;
                case DGConst.PropConst.CALENDAR:
                    loadCalendar();
                    break;
                default:
                    // No action for other elements
                    break;
            }
        }
    }

    // Public methods

    void newProp() {
        m_Prop = new Prop(this.getNode());
        m_Prop.setName(getXmlHelperR().readAttribute(VsdxConst.LOCAL_NAME, m_Prop.getName()));
        int del = getXmlHelperR().readAttributeBool(DGConst.DEL, m_Prop.getDel());
        m_Prop.setNameU(getXmlHelperR().readAttribute(VsdxConst.N, m_Prop.getNameU()));
        if (m_Prop.getNameU().length() > 0 && (m_Prop.getName() == null || m_Prop.getName().length() == 0)) {
            m_Prop.setName(m_Prop.getNameU());
        }
        Prop prop = m_Props.getPropByName(m_Prop.getName());
        if (prop != null) {
            m_Prop = prop;
        } else {
            m_Prop.setID(m_Props.add(m_Prop) + 1);
        }
        m_Prop.setDel(del);
    }

    void loadValue() {
        m_Prop.getValue().getUfev().setF("");
        loadValue(m_Prop.getValue().getUfev());
        if (!(m_Prop.getValue().getUfev().getF().equals("No Formula")
                && m_Prop.getValue().getUfev().getV().equals("0")
                && !getXmlHelperR().getAreThereElements())) {
            m_Prop.getValue().setVal(getXmlHelperR().readAttribute(VsdxConst.V, m_Prop.getValue().getVal()));
        }
    }

    void loadPrompt() {
        loadValue(m_Prop.getPrompt());
    }

    void loadLabel() {
        loadValue(m_Prop.getLabel());
    }

    void loadFormat() {
        loadValue(m_Prop.getFormat());
    }

    void loadSortKey() {
        loadValue(m_Prop.getSortKey());
    }

    void loadType() {
        loadValue(m_Prop.getType().getUfe());
        String type = getXmlHelperR().readAttribute(VsdxConst.V, "");
        if (VsdxUtils.isInt(type)) {
            m_Prop.getType().setValue(Integer.parseInt(type));
        }
    }

    void loadInvisible() {
        loadValue(m_Prop.getInvisible());
    }

    void loadVerify() {
        loadValue(m_Prop.getVerify());
    }

    void loadLangID() {
        loadValue(m_Prop.getLangID().getUfe());
        String cultureName = getXmlHelperR().readAttribute(VsdxConst.V, "");
        m_Prop.getLangID().setValue(VsdxUtils.cultureNameToLangID(cultureName));
    }

    void loadCalendar() {
        loadValue(m_Prop.getCalendar().getUfe());
        String type = getXmlHelperR().readAttribute(VsdxConst.V, "");
        if (VsdxUtils.isInt(type)) {
            m_Prop.getCalendar().setValue(Integer.parseInt(type));
        }
    }
}
