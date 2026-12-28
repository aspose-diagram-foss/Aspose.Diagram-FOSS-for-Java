package org.aspose.diagram;

/**
 * Mapper for Connect class (Vsdx).
 */
class ConnectMapperVsdx extends VsdxMapper {

    // Private fields
    private Connect m_Connect;

    // Public Constructors
    ConnectMapperVsdx(Connect connect, VsdxXmlHelper xmlHelper) {
        super(connect.getNode(), xmlHelper);
        this.m_Connect = connect;
    }

    // Protected methods

    @Override
    protected void readAttributes() {
        this.m_Connect.setFromSheet(
                getXmlHelperR().readAttributeLong(ConnectConst.FROM_SHEET, this.m_Connect.getFromSheet()));

        this.m_Connect.setFromCell(
                getXmlHelperR().readAttribute(ConnectConst.FROM_CELL, this.m_Connect.getFromCell()));

        this.m_Connect.setFromPart(
                getXmlHelperR().readAttributeInt(ConnectConst.FROM_PART, this.m_Connect.getFromPart()));

        this.m_Connect.setToSheet(
                getXmlHelperR().readAttributeLong(ConnectConst.TO_SHEET, this.m_Connect.getToSheet()));

        this.m_Connect.setToCell(
                getXmlHelperR().readAttribute(ConnectConst.TO_CELL, this.m_Connect.getToCell()));

        this.m_Connect.setToPart(
                getXmlHelperR().readAttributeInt(ConnectConst.TO_PART, this.m_Connect.getToPart()));
    }

    @Override
    protected void readChildElements() {
        // no child elements
    }

}
