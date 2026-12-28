package org.aspose.diagram;

import java.io.ByteArrayInputStream;
import java.io.IOException;

/**
 * Mapper for ForeignData class (Vsdx).
 */
class ForeignDataMapperVsdx extends VsdxMapper {

    // Private fields
    private ForeignData m_ForeignData;

    // Public Constructors
    ForeignDataMapperVsdx(ForeignData foreignData, VsdxXmlHelper xmlHelper) {
        super(foreignData.getNode(), xmlHelper);
        this.m_ForeignData = foreignData;
    }

    // Protected methods

    @Override
    protected void readChildElements() throws IOException {
        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readElement(element, getNode().getNodeName())) {
            if (element.getValue().equals(VsdxConst.REL)) {
                loadImage();
            }
        }
    }

    @Override
    protected void readAttributes() {
        m_ForeignData.setForeignType(
                MiscUtils.foreignTypeFromString(
                        getXmlHelperR().readAttribute(
                                DGConst.ForeignDataConst.FOREIGN_TYPE,
                                MiscUtils.foreignTypeToString(m_ForeignData.getForeignType()))));

        m_ForeignData.setObjectType(
                getXmlHelperR().readAttributeInt(
                        DGConst.ForeignDataConst.OBJECT_TYPE,
                        m_ForeignData.getObjectType()));

        m_ForeignData.setShowAsIcon(
                getXmlHelperR().readAttributeBool(
                        DGConst.ForeignDataConst.SHOW_AS_ICON,
                        m_ForeignData.getShowAsIcon()));

        m_ForeignData.setObjectWidth(
                getXmlHelperR().readAttributeDouble(
                        DGConst.ForeignDataConst.OBJECT_WIDTH,
                        m_ForeignData.getObjectWidth()));

        m_ForeignData.setObjectHeight(
                getXmlHelperR().readAttributeDouble(
                        DGConst.ForeignDataConst.OBJECT_HEIGHT,
                        m_ForeignData.getObjectHeight()));

        m_ForeignData.setMappingMode(
                getXmlHelperR().readAttributeInt(
                        DGConst.ForeignDataConst.MAPPING_MODE,
                        m_ForeignData.getMappingMode()));

        m_ForeignData.setExtentX(
                getXmlHelperR().readAttributeDouble(
                        DGConst.ForeignDataConst.EXTENT_X,
                        m_ForeignData.getExtentX()));

        m_ForeignData.setExtentY(
                getXmlHelperR().readAttributeDouble(
                        DGConst.ForeignDataConst.EXTENT_Y,
                        m_ForeignData.getExtentY()));

        m_ForeignData.setCompressionType(
                MiscUtils.compressionTypeFromString(
                        getXmlHelperR().readAttribute(
                                DGConst.ForeignDataConst.COMPRESSION_TYPE,
                                MiscUtils.compressionTypeToString(m_ForeignData.getCompressionType()))));

        m_ForeignData.setCompressionLevel(
                getXmlHelperR().readAttributeDouble(
                        DGConst.ForeignDataConst.COMPRESSION_LEVEL,
                        m_ForeignData.getCompressionLevel()));
    }

    // Public methods

    void loadImage() throws IOException {
        String imgRelId = getXmlHelperR().readAttribute(VsdxConst.REL_ID, "");
        m_ForeignData.setRelID(imgRelId);
        ForeignData data = getXmlHelperR().getImage(imgRelId);
        if (data == null) {
            return;
        }
        m_ForeignData.setImageData(data.getImageData());
        m_ForeignData.setInnerFileFormatType(data.getInnerFileFormatType());
        m_ForeignData.setInternalObjectData(data.getObjectData());
        m_ForeignData.setObjectSourceFullName(data.getObjectSourceFullName());
        m_ForeignData.setValue(data.getImageData());
        m_ForeignData.setRelMap(data.getRelMap());

        if (data.getObjectData() != null) {
            m_ForeignData.setInternalVsdxValue(data.getObjectData());

            if (data.getObjectSourceFullName() != null &&
                data.getObjectSourceFullName().indexOf(".doc") != -1 &&
                data.getObjectData().length > 0x1000) {
                setDocData(data.getObjectData());
            }
            m_ForeignData.setInternalValue(data.getObjectData());
        }

        if (m_ForeignData.getForeignType() == ForeignType.INK) {
            try {
                ISFParser parser = new ISFParser(new ByteArrayInputStream(m_ForeignData.getObjectData()));
                InkObject inkObject = parser.parse();
                m_ForeignData.setInkObjectData(inkObject);
            } catch (Exception e) {
                // ignored
            }
        }

    }

    // Private methods

    private void setDocData(byte[] data) {
        data[0x451] = 9;
        data[0x452] = 2;
        data[0x458] = (byte) 0xc0;
        data[0x45f] = 0x46;
    }
}
