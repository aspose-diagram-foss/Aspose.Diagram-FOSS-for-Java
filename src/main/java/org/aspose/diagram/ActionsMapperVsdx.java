package org.aspose.diagram;

/**
 * Mapper for acts class (Vsdx).
 */
class ActionsMapperVsdx extends VsdxMapperSection {

    // Private fields
    private Act m_Act;
    private ActCollection m_acts;

    /**
     * Public constructor.
     */
    ActionsMapperVsdx(Node parentNode, ActCollection acts, VsdxXmlHelper xmlHelper) {
        super(parentNode, xmlHelper);
        this.m_acts = acts;
    }

    @Override
    protected void readChildElements() {
        NullableString element = new NullableString();
        element.setValue("");
        while (this.m_vsdxXmlHelperR.readSectionElement(element, VsdxConst.SECTION)) {
            String val = element.getValue();
            switch (val) {
                case VsdxConst.ROW:
                    newAct();
                    break;
                case DGConst.ActConst.MENU:
                    loadMenu();
                    break;
                case DGConst.ActConst.ACTION:
                    loadAction();
                    break;
                case DGConst.ActConst.CHECKED:
                    loadChecked();
                    break;
                case DGConst.ActConst.DISABLED:
                    loadDisabled();
                    break;
                case DGConst.ActConst.READ_ONLY:
                    loadReadOnly();
                    break;
                case DGConst.ActConst.INVISIBLE:
                    loadInvisible();
                    break;
                case DGConst.ActConst.BEGIN_GROUP:
                    loadBeginGroup();
                    break;
                case DGConst.ActConst.FLYOUT_CHILD:
                    loadFlyoutChild();
                    break;
                case DGConst.ActConst.TAG_NAME:
                    loadTagName();
                    break;
                case DGConst.ActConst.BUTTON_FACE:
                    loadButtonFace();
                    break;
                case DGConst.ActConst.SORT_KEY:
                    loadSortKey();
                    break;
                default:
                    // unknown element – ignore
                    break;
            }
        }
    }

 

    void newAct() {
        this.m_Act = new Act(this.getNode());
        this.m_Act.setName(getXmlHelperR().readAttribute(VsdxConst.N, this.m_Act.getName()));
        this.m_Act.setNameU(getXmlHelperR().readAttribute(VsdxConst.N, this.m_Act.getNameU()));
        this.m_Act.setDel(getXmlHelperR().readAttributeBool(ShapeConst.DEL, this.m_Act.getDel()));
        this.m_Act.setID(this.m_acts.add(this.m_Act) + 1);
    }

    void loadMenu() {
        loadValue(this.m_Act.getMenu());
    }

    void loadAction() {
        try {
            loadValue(this.m_Act.getAction());
        } catch (Exception e) {
            // do nothing
        }
    }

    void loadChecked() {
        loadValue(this.m_Act.getChecked());
    }

    void loadDisabled() {
        loadValue(this.m_Act.getDisabled());
    }

    void loadReadOnly() {
        loadValue(this.m_Act.getReadOnly());
    }

    void loadInvisible() {
        loadValue(this.m_Act.getInvisible());
    }

    void loadBeginGroup() {
        loadValue(this.m_Act.getBeginGroup());
    }

    void loadFlyoutChild() {
        loadValue(this.m_Act.getFlyoutChild());
    }

    void loadTagName() {
        loadValue(this.m_Act.getTagName());
    }

    void loadButtonFace() {
        loadValue(this.m_Act.getButtonFace());
    }

    void loadSortKey() {
        loadValue(this.m_Act.getSortKey());
    }
}
