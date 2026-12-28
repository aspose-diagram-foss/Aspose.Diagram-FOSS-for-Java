package org.aspose.diagram;

/**
 * Mapper for Char class (XML).
 */
class ScratchMapperVsdx extends VsdxMapperSection {

    private ScratchCollection m_Scratchs;
    private Scratch m_Scratch;

    ScratchMapperVsdx(Node parentNode, ScratchCollection scratchs, VsdxXmlHelper xmlHelper) {
        super(parentNode, xmlHelper);
        this.m_Scratchs = scratchs;
    }

    @Override
    protected void readChildElements() {
        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readSectionElement(element, VsdxConst.SECTION)) {
            String value = element.getValue();
            switch (value) {
                case VsdxConst.ROW:
                    newScratch();
                    break;
                case DGConst.GeomConst.X:
                    loadX();
                    break;
                case DGConst.GeomConst.Y:
                    loadY();
                    break;
                case DGConst.GeomConst.A:
                    loadA();
                    break;
                case DGConst.GeomConst.B:
                    loadB();
                    break;
                case DGConst.GeomConst.C:
                    loadC();
                    break;
                case DGConst.GeomConst.D:
                    loadD();
                    break;
                default:
                    // No action
                    break;
            }
        }
    }

    void newScratch() {
        int ix = getXmlHelperR().readAttributeInt(DGConst.IX, ShareConst.INT_DEFAULT);
        if (m_Scratchs.isExist(ix)) {
            m_Scratch = m_Scratchs.get(ix);
        } else {
            m_Scratch = new Scratch(this.getNode());
            m_Scratch.setIX(ix);
            m_Scratchs.add(m_Scratch);
        }
    }

    void loadX() {
        loadValue(m_Scratch.getX());
    }

    void loadY() {
        loadValue(m_Scratch.getY());
    }

    void loadA() {
        loadValue(m_Scratch.getA().getUfev());
        m_Scratch.getA().setVal(getXmlHelperR().readAttribute(DGConst.V, m_Scratch.getA().getVal()));
    }

    void loadB() {
        loadValue(m_Scratch.getB().getUfev());
        m_Scratch.getB().setVal(getXmlHelperR().readAttribute(DGConst.V, m_Scratch.getB().getVal()));
    }

    void loadC() {
        loadValue(m_Scratch.getC().getUfev());
        m_Scratch.getC().setVal(getXmlHelperR().readAttribute(DGConst.V, m_Scratch.getC().getVal()));
    }

    void loadD() {
        loadValue(m_Scratch.getD().getUfev());
        m_Scratch.getD().setVal(getXmlHelperR().readAttribute(DGConst.V, m_Scratch.getD().getVal()));
    }
}
