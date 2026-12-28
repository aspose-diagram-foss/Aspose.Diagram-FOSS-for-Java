package org.aspose.diagram;

/**
 * Mapper for LineStyleLst class (Vsdx).
 */
class LineStyleLstMapperVsdx extends VsdxMapper {
    private LineStyleLst m_LineStyleLst;

    LineStyleLstMapperVsdx(LineStyleLst lineStyleLst, VsdxXmlHelper xmlHelper) {
        super(lineStyleLst.getNode(), xmlHelper);
        this.m_LineStyleLst = lineStyleLst;
    }

    @Override
    protected void readChildElements() throws Exception {
        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readElement(element, getNode().getNodeName())) {
            if (element.getValue().equals(VsdxConst.Themes.LN)) {
                newLineStyle();
            }
        }
    }

    void newLineStyle() throws Exception {
        QkLn line = new QkLn(getNode());
        new LnMapperVsdx(line, getXmlHelperR()).load();
        line.setIX(m_LineStyleLst.add(line));
    }
}
