package org.aspose.diagram;

/**
 * Mapper for RulerGrid class (Vsdx).
 */
class RulerGridMapperVsdx extends VsdxMapper {

    // Private fields
    private RulerGrid m_RulerGrid;

    // Public Constructors
    RulerGridMapperVsdx(RulerGrid rulerGrid, VsdxXmlHelper xmlHelper) {
        super(rulerGrid.getNode(), xmlHelper);
        this.m_RulerGrid = rulerGrid;
    }

    // Protected methods
    void loadChildElements(String value) {
        switch (value) {
            case DGConst.RulerGridConst.X_RULER_DENSITY:
                loadXRulerDensity();
                break;
            case DGConst.RulerGridConst.Y_RULER_DENSITY:
                loadYRulerDensity();
                break;
            case DGConst.RulerGridConst.X_RULER_ORIGIN:
                loadXRulerOrigin();
                break;
            case DGConst.RulerGridConst.Y_RULER_ORIGIN:
                loadYRulerOrigin();
                break;
            case DGConst.RulerGridConst.X_GRID_DENSITY:
                loadXGridDensity();
                break;
            case DGConst.RulerGridConst.Y_GRID_DENSITY:
                loadYGridDensity();
                break;
            case DGConst.RulerGridConst.X_GRID_SPACING:
                loadXGridSpacing();
                break;
            case DGConst.RulerGridConst.Y_GRID_SPACING:
                loadYGridSpacing();
                break;
            case DGConst.RulerGridConst.X_GRID_ORIGIN:
                loadXGridOrigin();
                break;
            case DGConst.RulerGridConst.Y_GRID_ORIGIN:
                loadYGridOrigin();
                break;
        }
    }

    void loadXRulerDensity() {
        loadValue(m_RulerGrid.getXRulerDensity().getUfe());
        m_RulerGrid.getXRulerDensity().setValue(
                getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }

    void loadYRulerDensity() {
        loadValue(m_RulerGrid.getYRulerDensity().getUfe());
        m_RulerGrid.getYRulerDensity().setValue(
                getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }

    void loadXRulerOrigin() {
        loadValue(m_RulerGrid.getXRulerOrigin());
    }

    void loadYRulerOrigin() {
        loadValue(m_RulerGrid.getYRulerOrigin());
    }

    void loadXGridDensity() {
        loadValue(m_RulerGrid.getXGridDensity().getUfe());
        m_RulerGrid.getXGridDensity().setValue(
                getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }

    void loadYGridDensity() {
        loadValue(m_RulerGrid.getYGridDensity().getUfe());
        m_RulerGrid.getYGridDensity().setValue(
                getXmlHelperR().readAttributeInt(VsdxConst.V, ShareConst.INT_DEFAULT));
    }

    void loadXGridSpacing() {
        loadValue(m_RulerGrid.getXGridSpacing());
    }

    void loadYGridSpacing() {
        loadValue(m_RulerGrid.getYGridSpacing());
    }

    void loadXGridOrigin() {
        loadValue(m_RulerGrid.getXGridOrigin());
    }

    void loadYGridOrigin() {
        loadValue(m_RulerGrid.getYGridOrigin());
    }


}
