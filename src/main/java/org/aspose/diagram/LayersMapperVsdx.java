package org.aspose.diagram;

/**
 * Mapper for Layer class (Vsdx).
 */
class LayersMapperVsdx extends VsdxMapperSection {

    // Private fields
    private Layer m_Layer;
    private LayerCollection m_Layers;

    /**
     * Constructor.
     *
     * @param parentNode the parent node
     * @param layers     the layer collection
     * @param xmlHelper  the XML helper
     */
    LayersMapperVsdx(Node parentNode, LayerCollection layers, VsdxXmlHelper xmlHelper) {
        super(parentNode, xmlHelper);
        this.m_Layers = layers;
    }

    /**
     * Reads child elements of the Layers section.
     * Overrides VsdxMapperSection.readChildElements().
     */
    @Override
    protected void readChildElements() {
        NullableString element = new NullableString();
        element.setValue("");
        while (this.m_vsdxXmlHelperR.readSectionElement(element, VsdxConst.SECTION)) {
            String val = element.getValue();
            if (val.equals(VsdxConst.ROW)) {
                newLayer();
            } else if (val.equals(DGConst.LayerConst.NAME)) {
                loadName();
            } else if (val.equals(DGConst.LayerConst.COLOR)) {
                loadColor();
            } else if (val.equals(DGConst.LayerConst.STATUS)) {
                loadStatus();
            } else if (val.equals(DGConst.LayerConst.VISIBLE)) {
                loadVisible();
            } else if (val.equals(DGConst.LayerConst.PRINT)) {
                loadPrint();
            } else if (val.equals(DGConst.LayerConst.ACTIVE)) {
                loadActive();
            } else if (val.equals(DGConst.LayerConst.LOCK)) {
                loadLock();
            } else if (val.equals(DGConst.LayerConst.SNAP)) {
                loadSnap();
            } else if (val.equals(DGConst.LayerConst.GLUE)) {
                loadGlue();
            } else if (val.equals(DGConst.LayerConst.NAME_UNIV)) {
                loadNameUniv();
            } else if (val.equals(DGConst.LayerConst.COLOR_TRANS)) {
                loadColorTrans();
            }
        }
    }

    /**
     * Creates a new Layer and adds it to the collection.
     */
    void newLayer() {
        this.m_Layer = new Layer(this.getNode());
        this.m_Layer.setIX(this.getXmlHelperR().readAttributeInt(DGConst.IX, ShareConst.INT_DEFAULT));
        this.m_Layers.add(this.m_Layer);
    }

    void loadName() {
        loadValue(this.m_Layer.getName());
    }

    void loadColor() {
        loadValue(this.m_Layer.getColor());
    }

    void loadStatus() {
        loadValue(this.m_Layer.getStatus());
    }

    void loadVisible() {
        loadValue(this.m_Layer.getVisible());
    }

    void loadPrint() {
        loadValue(this.m_Layer.getPrint());
    }

    void loadActive() {
        loadValue(this.m_Layer.getActive());
    }

    void loadLock() {
        loadValue(this.m_Layer.getLock());
    }

    void loadSnap() {
        loadValue(this.m_Layer.getSnap());
    }

    void loadGlue() {
        loadValue(this.m_Layer.getGlue());
    }

    void loadNameUniv() {
        loadValue(this.m_Layer.getNameUniv());
    }

    void loadColorTrans() {
        loadValue(this.m_Layer.getColorTrans());
    }

}
