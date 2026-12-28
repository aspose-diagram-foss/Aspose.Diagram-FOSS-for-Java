package org.aspose.diagram;

class ExpRulerGrid {
    private RulerGrid m_grid;
    private XmlTextWriter m_writer;

    ExpRulerGrid(RulerGrid grid, XmlTextWriter writer) {
        this.m_grid = grid;
        this.m_writer = writer;
    }

    void write() {
        writeXRulerDensity();
        writeYRulerDensity();
        writeXRulerOrigin();
        writeYRulerOrigin();
        writeXGridDensity();
        writeYGridDensity();
        writeXGridSpacing();
        writeYGridSpacing();
        writeXGridOrigin();
        writeYGridOrigin();
    }

    private void saveAttributes() {
        m_writer.writeBoolAttribute(DGConst.DEL, m_grid.getDel());
    }

    void writeXRulerDensity() {
        m_writer.saveValue(DGConst.RulerGridConst.X_RULER_DENSITY,
                m_grid.getXRulerDensity().getUfe(),
                (int) m_grid.getXRulerDensity().getValue());
    }

    void writeYRulerDensity() {
        m_writer.saveValue(DGConst.RulerGridConst.Y_RULER_DENSITY,
                m_grid.getYRulerDensity().getUfe(),
                (int) m_grid.getYRulerDensity().getValue());
    }

    void writeXRulerOrigin() {
        m_writer.saveValue(DGConst.RulerGridConst.X_RULER_ORIGIN,
                m_grid.getXRulerOrigin());
    }

    void writeYRulerOrigin() {
        m_writer.saveValue(DGConst.RulerGridConst.Y_RULER_ORIGIN,
                m_grid.getYRulerOrigin());
    }

    void writeXGridDensity() {
        m_writer.saveValue(DGConst.RulerGridConst.X_GRID_DENSITY,
                m_grid.getXGridDensity().getUfe(),
                (int) m_grid.getXGridDensity().getValue());
    }

    void writeYGridDensity() {
        m_writer.saveValue(DGConst.RulerGridConst.Y_GRID_DENSITY,
                m_grid.getYGridDensity().getUfe(),
                (int) m_grid.getYGridDensity().getValue());
    }

    void writeXGridSpacing() {
        m_writer.saveValue(DGConst.RulerGridConst.X_GRID_SPACING,
                m_grid.getXGridSpacing());
    }

    void writeYGridSpacing() {
        m_writer.saveValue(DGConst.RulerGridConst.Y_GRID_SPACING,
                m_grid.getYGridSpacing());
    }

    void writeXGridOrigin() {
        m_writer.saveValue(DGConst.RulerGridConst.X_GRID_ORIGIN,
                m_grid.getXGridOrigin());
    }

    void writeYGridOrigin() {
        m_writer.saveValue(DGConst.RulerGridConst.Y_GRID_ORIGIN,
                m_grid.getYGridOrigin());
    }
}
