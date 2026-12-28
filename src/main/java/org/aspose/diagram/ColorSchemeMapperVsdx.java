package org.aspose.diagram;

/**
 * Mapper for ColorScheme class (Vsdx). 
 */
class ColorSchemeMapperVsdx extends VsdxMapper {
    private ColorScheme m_ClrScheme;

    ColorSchemeMapperVsdx(ColorScheme clrScheme, VsdxXmlHelper xmlHelper) {
        super(clrScheme.getNode(), xmlHelper);
        this.m_ClrScheme = clrScheme;
    }

    @Override
    protected void readAttributes() {
        this.m_ClrScheme.setName(getXmlHelperR().readAttribute(VsdxConst.Themes.NAME, this.m_ClrScheme.getName()));
    }

    @Override
    protected void readChildElements() throws Exception {
        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readElement(element, getNode().getNodeName())) {
            String val = element.getValue();
            if (VsdxConst.Themes.SCHEME_ID.equals(val)) {
                loadSchemeId();
            } else if (VsdxConst.Themes.DK1.equals(val)) {
                loadDk1();
            } else if (VsdxConst.Themes.LT1.equals(val)) {
                loadLt1();
            } else if (VsdxConst.Themes.DK2.equals(val)) {
                loadDk2();
            } else if (VsdxConst.Themes.LT2.equals(val)) {
                loadLt2();
            } else if (VsdxConst.Themes.ACCENT1.equals(val)) {
                loadAccent1();
            } else if (VsdxConst.Themes.ACCENT2.equals(val)) {
                loadAccent2();
            } else if (VsdxConst.Themes.ACCENT3.equals(val)) {
                loadAccent3();
            } else if (VsdxConst.Themes.ACCENT4.equals(val)) {
                loadAccent4();
            } else if (VsdxConst.Themes.ACCENT5.equals(val)) {
                loadAccent5();
            } else if (VsdxConst.Themes.ACCENT6.equals(val)) {
                loadAccent6();
            } else if (VsdxConst.Themes.HLINK.equals(val)) {
                loadHlink();
            } else if (VsdxConst.Themes.FOL_HLINK.equals(val)) {
                loadFolHlink();
            } else if (VsdxConst.Themes.BKGND.equals(val)) {
                loadBkgnd();
            } else if (VsdxConst.Themes.VARIATION_CLR_SCHEME_LST.equals(val)) {
                loadVariationClrSchemeLst();
            }
        }
    }

    void loadSchemeId() {
        this.m_ClrScheme.setSchemeID(getXmlHelperR().readAttributeInt(VsdxConst.Themes.SCHEME_ENUM, ShareConst.INT_DEFAULT));
        String guid = getXmlHelperR().readAttribute(VsdxConst.Themes.SCHEME_GUID, ShareConst.EMPTY);
        this.m_ClrScheme.setSchemeGUID(new Guid(guid));
    }

    void loadVariationClrSchemeLst() throws Exception {
        new VariationClrSchemeMapperVsdx(this.m_ClrScheme.getVariationColorSchemeLst(), getXmlHelperR()).load();
    }

    void loadDk1() {
        this.m_ClrScheme.setDk1(getXmlHelperR().loadSRGBColor());
    }

    void loadLt1() {
        this.m_ClrScheme.setLt1(getXmlHelperR().loadSRGBColor());
    }

    void loadDk2() {
        this.m_ClrScheme.setDk2(getXmlHelperR().loadSRGBColor());
    }

    void loadLt2() {
        this.m_ClrScheme.setLt2(getXmlHelperR().loadSRGBColor());
    }

    void loadAccent1() {
        this.m_ClrScheme.setAccent1(getXmlHelperR().loadSRGBColor());
    }

    void loadAccent2() {
        this.m_ClrScheme.setAccent2(getXmlHelperR().loadSRGBColor());
    }

    void loadAccent3() {
        this.m_ClrScheme.setAccent3(getXmlHelperR().loadSRGBColor());
    }

    void loadAccent4() {
        this.m_ClrScheme.setAccent4(getXmlHelperR().loadSRGBColor());
    }

    void loadAccent5() {
        this.m_ClrScheme.setAccent5(getXmlHelperR().loadSRGBColor());
    }

    void loadAccent6() {
        this.m_ClrScheme.setAccent6(getXmlHelperR().loadSRGBColor());
    }

    void loadHlink() {
        this.m_ClrScheme.setHlink(getXmlHelperR().loadSRGBColor());
    }

    void loadFolHlink() {
        this.m_ClrScheme.setFolHlink(getXmlHelperR().loadSRGBColor());
    }

    void loadBkgnd() {
        this.m_ClrScheme.setBkgnd(getXmlHelperR().loadSRGBColor());
    }
}
