package org.aspose.diagram;

/**
 * Mapper for LineStyleCollection class (Vsdx).
 */
class LineStyleCollectionMapperVsdx extends VsdxMapper {
    // Private fields
    private LineStyleCollection m_LineStyleCollection;

    // Public Constructors
    LineStyleCollectionMapperVsdx(LineStyleCollection lineStyleCollection, VsdxXmlHelper xmlHelper) {
        super(lineStyleCollection.getNode(), xmlHelper);
        this.m_LineStyleCollection = lineStyleCollection;
    }

    // Protected methods
    @Override
    protected void readChildElements() throws Exception {
        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readElement(element, getNode().getNodeName())) {
            if (element.getValue().equals(VsdxConst.Themes.LINE_STYLE)) {
                newLineStyle();
            }
        }
    }

    // Load
    void newLineStyle() throws Exception {
        LineStyle style = new LineStyle(getNode());
        new LineStyleMapperVsdx(style, getXmlHelperR()).load();
        style.setIX(m_LineStyleCollection.add(style));
    }
}
