package org.aspose.diagram;

/**
 * Mapper for LineStyle class (Vsdx).
 */
class LineStyleMapperVsdx extends VsdxMapper {
    // Private field
    private LineStyle m_LineStyle;

    // Constructor
    LineStyleMapperVsdx(LineStyle lineStyle, VsdxXmlHelper xmlHelper) {
        super(lineStyle.getNode(), xmlHelper);
        this.m_LineStyle = lineStyle;
    }

    @Override
    protected void readChildElements() throws Exception {
        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readElement(element, getNode().getNodeName())) {
            if (element.getValue().equals(VsdxConst.Themes.LINE_EX)) {
                loadLineEx();
            }
        }
    }

    void loadLineEx() throws Exception {
        new LineExMapperVsdx(m_LineStyle.getLineEx(), getXmlHelperR()).load();
    }
}
