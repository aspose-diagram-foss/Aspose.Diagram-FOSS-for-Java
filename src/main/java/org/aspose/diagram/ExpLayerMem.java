package org.aspose.diagram;

/**
 */
class ExpLayerMem {
    private LayerMem m_LayerMem;
    private XmlTextWriter m_writer;

    ExpLayerMem(LayerMem layerMem, XmlTextWriter writer) {
        this.m_LayerMem = layerMem;
        this.m_writer = writer;
    }

    void write() {
        writeLayerMember();
    }

    void writeLayerMember() {
        m_writer.saveValue(DGConst.LayerMemConst.LAYER_MEMBER, m_LayerMem.getLayerMember());
    }
}
