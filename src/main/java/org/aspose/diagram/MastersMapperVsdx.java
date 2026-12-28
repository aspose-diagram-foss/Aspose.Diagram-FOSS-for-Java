package org.aspose.diagram;

/**
 * Mapper for Masters Collection class (Vsdx).
 */
class MastersMapperVsdx extends VsdxMapper {
    // Private fields
    private Diagram m_diagram;

    // Public constructor
    MastersMapperVsdx(Diagram diagram, VsdxXmlHelper xmlHelper) {
        super(diagram.getMasters().getNode(), xmlHelper);
        this.m_diagram = diagram;
    }

    // Protected overridden method
    @Override
    protected void readChildElements() throws Exception {
        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readElement(element, getNode().getNodeName())) {
            if (element.getValue().equals(MasterConst.MASTER)) {
                newMaster();
            }
        }
    }

    // Public method
    void newMaster() throws Exception {
        Master newMaster = new Master(getNode());
        new MasterMapperVsdx(this.m_diagram, newMaster, getXmlHelperR()).load();
        this.m_diagram.getMasters().add(newMaster);
    }
}
