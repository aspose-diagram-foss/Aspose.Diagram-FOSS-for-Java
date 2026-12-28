package org.aspose.diagram;


class ExpForeignData {
    private ForeignData m_data;
    private XmlTextWriter m_writer;

    ExpForeignData(ForeignData foreignData, XmlTextWriter writer) {
        this.m_data = foreignData;
        this.m_writer = writer;
    }

    void write() {
        if (this.m_data == null ||
            (this.m_data.getImageData() == null && this.m_data.getObjectData() == null)) {
            return;
        }
        this.m_writer.writeStartElement(DGConst.ForeignDataConst.FOREIGN_DATA);

        saveAttributes();

        writeRel();

        this.m_writer.writeEndElement();
    }

    protected void saveAttributes() {
        this.m_writer.writeAttributeString(DGConst.ForeignDataConst.FOREIGN_TYPE,
                MiscUtils.foreignTypeToString(this.m_data.getForeignType()));
        this.m_writer.writeAttribute(DGConst.ForeignDataConst.OBJECT_TYPE,
                (int) this.m_data.getObjectType());
        this.m_writer.writeBoolAttribute(DGConst.ForeignDataConst.SHOW_AS_ICON,
                this.m_data.getShowAsIcon());
        this.m_writer.writeAttribute(DGConst.ForeignDataConst.OBJECT_WIDTH,
                this.m_data.getObjectWidth());
        this.m_writer.writeAttribute(DGConst.ForeignDataConst.OBJECT_HEIGHT,
                this.m_data.getObjectHeight());
        this.m_writer.writeAttribute(DGConst.ForeignDataConst.MAPPING_MODE,
                this.m_data.getMappingMode());
        this.m_writer.writeAttribute(DGConst.ForeignDataConst.EXTENT_X,
                this.m_data.getExtentX());
        this.m_writer.writeAttribute(DGConst.ForeignDataConst.EXTENT_Y,
                this.m_data.getExtentY());
        if (this.m_data.getCompressionType() != CompressionType.NO) {
            this.m_writer.writeAttributeString(DGConst.ForeignDataConst.COMPRESSION_TYPE,
                    MiscUtils.compressionTypeToString(this.m_data.getCompressionType()));
        }
        this.m_writer.writeAttribute(DGConst.ForeignDataConst.COMPRESSION_LEVEL,
                this.m_data.getCompressionLevel());
    }

    private void writeRel() {
        if (this.m_data.getRelID() == null) {
            return;
        }
        this.m_writer.writeStartElement(VsdxConst.REL);
        this.m_writer.writeAttributeString(VsdxConst.REL_ID, this.m_data.getRelID());

        this.m_writer.writeEndElement();
    }
}
