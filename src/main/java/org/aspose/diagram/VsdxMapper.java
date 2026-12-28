package org.aspose.diagram;

import java.io.IOException;

/**
 */
class VsdxMapper {
    protected Node m_node;
    protected VsdxXmlHelperR m_vsdxXmlHelperR;
    protected VsdxXmlHelperW m_vsdxXmlHelperW;

    // Public constructor
    VsdxMapper(Node node, VsdxXmlHelper vsdxXmlHelper) {
        this.m_node = node;
        init(vsdxXmlHelper);
    }

    Node getNode() {
        return m_node;
    }

    VsdxXmlHelperR getXmlHelperR() {
        return m_vsdxXmlHelperR;
    }

    VsdxXmlHelperR getVsdxXmlHelperR() {
        return m_vsdxXmlHelperR;
    }

    void load() throws Exception {
        try {
            readAttributes();
        } catch (Exception exc) {
            Except.diagramException(
                Resource.getString("elemerr2", getNode().getNodeName(), getNode().getPath())
                + ShareConst.PROB + exc.getMessage()
            );
        }
        readChildElements();
    }

    protected void readAttributes() {
    }

    protected void readChildElements() throws Exception {
    }

    private void init(VsdxXmlHelper vsdxXmlHelper) {
        if (vsdxXmlHelper instanceof VsdxXmlHelperR) {
            m_vsdxXmlHelperR = (VsdxXmlHelperR) vsdxXmlHelper;
        }
        if (vsdxXmlHelper instanceof VsdxXmlHelperW) {
            m_vsdxXmlHelperW = (VsdxXmlHelperW) vsdxXmlHelper;
        }
    }


    protected void loadValue(DoubleValue f) {
        loadValue(f.getUfe());
        f.setValue(m_vsdxXmlHelperR.readAttributeDouble(VsdxConst.V, f.getValue()));
        String str = m_vsdxXmlHelperR.readAttribute(VsdxConst.V, null);
        if (str == VsdxConst.THEMED) {
            f.setThemed(true);
        }
        if (Double.isNaN(f.getValue())) {
            // 1pt fallback
            f.setValue(1.0 / ConvertUtilCore.POINTS_PER_INCH);
        }
    }

    protected void loadValue(BoolValue b) {
        loadValue(b.getUfe());
        b.setValue(m_vsdxXmlHelperR.readAttributeBool(VsdxConst.V, b.getValue()));
        String str = m_vsdxXmlHelperR.readAttribute(VsdxConst.V, null);
        if (str == VsdxConst.THEMED) {
            b.setThemed(true);
        }
    }

    protected void loadValue(ColorValue b) {
        loadValue(b.getUfe());
        b.setValue(m_vsdxXmlHelperR.readAttributeColor(VsdxConst.V, b.getValue()));
    }

    protected void loadValue(IntValue f) {
        loadValue(f.getUfe());
        f.setValue(m_vsdxXmlHelperR.readAttributeInt(VsdxConst.V, f.getValue()));
        String str = m_vsdxXmlHelperR.readAttribute(VsdxConst.V, null);
        if (str == VsdxConst.THEMED) {
            f.setThemed(true);
        }
    }

    protected void loadValue(StrValue f) {
        loadValue(f.getUfe());
        f.setValue(m_vsdxXmlHelperR.readAttribute(VsdxConst.V, f.getValue()));
    }

    protected void loadValue(Str2Value f) {
        loadValue(f.getUfev());
        f.setValue(m_vsdxXmlHelperR.readAttribute(VsdxConst.V, f.getValue()));
    }

    protected void loadValue(DateValue f) {
        loadValue(f.getUfe());
        f.setValue(m_vsdxXmlHelperR.readAttributeDateTime(VsdxConst.V, f.getValue()));
    }

    protected void loadValue(UnitFormulaErr ufe) {
        if (m_vsdxXmlHelperR.getAreThereAttrs()) {
            String unit = m_vsdxXmlHelperR.readAttribute(VsdxConst.U, ShareConst.EMPTY);
            if (!unit.equals(ShareConst.EMPTY)) {
                ufe.setUnit(MiscUtils.measureFromString(unit));
            }
            ufe.setF(m_vsdxXmlHelperR.readAttribute(DGConst.F, ufe.getF()));
            ufe.setErr(m_vsdxXmlHelperR.readAttribute(VsdxConst.E, ufe.getErr()));
        }
    }

    protected void loadValue(UnitFormulaErrV ufev) {
        loadValue((UnitFormulaErr) ufev);
        ufev.setV(m_vsdxXmlHelperR.readAttribute(DGConst.V, ufev.getV()));
    }
}
