package org.aspose.diagram;

/**
 * Mapper for SmartTagDefs class (Vsdx).
 */
class SmartTagDefsMapperVsdx extends VsdxMapperSection {

    // Private fields
    private SmartTagDef m_Def;
    private SmartTagDefCollection m_Defs;

    // Public constructor
    SmartTagDefsMapperVsdx(Node parentNode, SmartTagDefCollection defs, VsdxXmlHelper xmlHelper) {
        super(parentNode, xmlHelper);
        this.m_Defs = defs;
    }

    // Protected overridden methods
    @Override
    protected void readChildElements() {
        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readSectionElement(element, VsdxConst.SECTION)) {
            String val = element.getValue();
            if (VsdxConst.ROW.equals(val)) {
                newSmartTagDef();
            } else if (DGConst.SmartTagDefConst.X.equals(val)) {
                loadX();
            } else if (DGConst.SmartTagDefConst.Y.equals(val)) {
                loadY();
            } else if (DGConst.SmartTagDefConst.TAG_NAME.equals(val)) {
                loadTagName();
            } else if (DGConst.SmartTagDefConst.X_JUSTIFY.equals(val)) {
                loadXJustify();
            } else if (DGConst.SmartTagDefConst.Y_JUSTIFY.equals(val)) {
                loadYJustify();
            } else if (DGConst.SmartTagDefConst.DISPLAY_MODE.equals(val)) {
                loadDisplayMode();
            } else if (DGConst.SmartTagDefConst.BUTTON_FACE.equals(val)) {
                loadButtonFace();
            } else if (DGConst.SmartTagDefConst.DISABLED.equals(val)) {
                loadDisabled();
            } else if (DGConst.SmartTagDefConst.DESCRIPTION.equals(val)) {
                loadDescription();
            }
        }
    }

    @Override
    protected void readAttributes() {
        // No attributes to read
    }

    // Public methods
    void newSmartTagDef() {
        m_Def = new SmartTagDef(this.getNode());
        m_Def.setName(getXmlHelperR().readAttribute(VsdxConst.LOCAL_NAME, m_Def.getName()));
        m_Def.setDel(getXmlHelperR().readAttributeBool(DGConst.DEL, m_Def.getDel()));
        m_Def.setNameU(getXmlHelperR().readAttribute(VsdxConst.N, m_Def.getNameU()));
        m_Def.setID(m_Defs.add(m_Def) + 1);
    }

    void loadDisabled() {
        loadValue(m_Def.getDisabled());
    }

    void loadX() {
        loadValue(m_Def.getX());
    }

    void loadY() {
        loadValue(m_Def.getY());
    }

    void loadTagName() {
        loadValue(m_Def.getTagName());
    }

    void loadXJustify() {
        loadValue(m_Def.getXJustify().getUfe());
        m_Def.getXJustify().setValue(getXmlHelperR().readIntValue());
    }

    void loadYJustify() {
        loadValue(m_Def.getYJustify().getUfe());
        m_Def.getYJustify().setValue(getXmlHelperR().readIntValue());
    }

    void loadDisplayMode() {
        loadValue(m_Def.getDisplayMode().getUfe());
        m_Def.getDisplayMode().setValue(getXmlHelperR().readIntValue());
    }

    void loadButtonFace() {
        loadValue(m_Def.getButtonFace());
    }

    void loadDescription() {
        loadValue(m_Def.getDescription());
    }
}
