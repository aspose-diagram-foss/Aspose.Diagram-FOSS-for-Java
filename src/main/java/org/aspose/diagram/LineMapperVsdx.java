package org.aspose.diagram;

/**
 * Mapper for LineMapperXML class (Vsdx).
 */
class LineMapperVsdx extends VsdxMapper {

    // Private fields
    private Line m_Line;

    // Public Constructors
    LineMapperVsdx(Line line, VsdxXmlHelper xmlHelper) {
        super(line.getNode(), xmlHelper);
        this.m_Line = line;
    }

    // Public methods
    void loadChildElements(String value) {
        switch (value) {
            case DGConst.LineConst.LINE_WEIGHT:
                loadLineWeight();
                break;
            case DGConst.LineConst.LINE_COLOR:
                loadLineColor();
                break;
            case DGConst.LineConst.LINE_PATTERN:
                loadLinePattern();
                break;
            case DGConst.LineConst.ROUNDING:
                loadRounding();
                break;
            case DGConst.LineConst.END_ARROW_SIZE:
                loadEndArrowSize();
                break;
            case DGConst.LineConst.BEGIN_ARROW:
                loadBeginArrow();
                break;
            case DGConst.LineConst.END_ARROW:
                loadEndArrow();
                break;
            case DGConst.LineConst.LINE_CAP:
                loadLineCap();
                break;
            case DGConst.LineConst.BEGIN_ARROW_SIZE:
                loadBeginArrowSize();
                break;
            case DGConst.LineConst.LINE_COLOR_TRANS:
                loadLineColorTrans();
                break;
            case DGConst.LineConst.COMPOUND_TYPE:
                loadCompoundType();
                break;
            default:
                // No action for unrecognized elements
                break;
        }
    }

    // Load methods
    void loadLineWeight() {
        loadValue(m_Line.getLineWeight());
    }

    void loadLineColor() {
        loadValue(m_Line.getLineColor());
    }

    void loadLinePattern() {
        loadValue(m_Line.getLinePattern().getUfe());
        m_Line.getLinePattern().setValue(
            getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }

    void loadRounding() {
        loadValue(m_Line.getRounding());
    }

    void loadEndArrowSize() {
        loadValue(m_Line.getEndArrowSize().getUfe());

        if (getXmlHelperR().readAttribute(VsdxConst.V, "").equals("Themed")) {
            m_Line.getEndArrowSize().setThemed(true);
        }
        m_Line.getEndArrowSize().setValue(
            getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }

    void loadBeginArrow() {
        loadValue(m_Line.getBeginArrow());
    }

    void loadEndArrow() {
        loadValue(m_Line.getEndArrow());
    }

    void loadLineCap() {
        loadValue(m_Line.getLineCap());
    }

    void loadBeginArrowSize() {
        loadValue(m_Line.getBeginArrowSize().getUfe());
        m_Line.getBeginArrowSize().setValue(
            getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }

    void loadLineColorTrans() {
        loadValue(m_Line.getLineColorTrans());
    }

    void loadCompoundType() {
        loadValue(m_Line.getCompoundType().getUfe());
        m_Line.getCompoundType().setValue(
            getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }

}
