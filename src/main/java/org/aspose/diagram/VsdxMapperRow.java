package org.aspose.diagram;

/**
 */
class VsdxMapperRow extends VsdxMapper {

    VsdxMapperRow(Node node, VsdxXmlHelper vsdxXmlHelper) {
        super(node, vsdxXmlHelper);
    }

    @Override
    protected void readChildElements() {
        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readSectionElement(element, VsdxConst.ROW)) {
            try {
            }
            catch (Exception exc) { // unknown exception
                Except.diagramException(
                    Resource.getString("elemerr2", element.getValue(), getNode().getPath())
                    + ShareConst.PROB
                    + exc.getMessage()
                );
            }
        }
    }
}
