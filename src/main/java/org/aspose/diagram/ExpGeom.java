package org.aspose.diagram;

/**
 */
class ExpGeom {
    private Geom m_geom;
    private Geom m_mastergeom;
    private XmlTextWriter m_writer;
    private VSDXWriterHelper m_helper;

    ExpGeom(Geom geom, XmlTextWriter writer, Geom mastergeom) {
        this.m_geom = geom;
        this.m_mastergeom = mastergeom;
        this.m_writer = writer;
        this.m_helper = new VSDXWriterHelper(this.m_writer);
    }

    void write() {
        writeCoordinate();
    }

    void writeCoordinate() {
        m_writer.writeStartElement(VsdxConst.SECTION);
        m_writer.writeAttributeString(VsdxConst.N, DGConst.GeomConst.GEOM_VSDX);
        m_writer.writeAttribute(DGConst.IX, m_geom.getIX());
        m_writer.writeBoolAttribute(DGConst.DEL, m_geom.getDel());

        if (m_mastergeom == null ||
                (m_mastergeom.getNoFill().getValue() != m_geom.getNoFill().getValue())) {
            writeNoFill();
        }
        if (m_mastergeom == null ||
                (m_mastergeom.getNoLine().getValue() != m_geom.getNoLine().getValue())) {
            writeNoLine();
        }
        if (m_mastergeom == null ||
                (m_mastergeom.getNoQuickDrag().getValue() != m_geom.getNoQuickDrag().getValue())) {
            writeNoQuickDrag();
        }
        if (m_mastergeom == null ||
                (m_mastergeom.getNoShow().getValue() != m_geom.getNoShow().getValue())) {
            writeNoShow();
        }
        if (m_mastergeom == null ||
                (m_mastergeom.getNoSnap().getValue() != m_geom.getNoSnap().getValue())) {
            writeNoSnap();
        }

        for (Coordinate coordinate : m_geom.getCoordinateCol()) {
            if (coordinate instanceof MoveTo) {
                writeMoveTo(coordinate);
            } else if (coordinate instanceof RelMoveTo) {
                writeRelMoveTo(coordinate);
            } else if (coordinate instanceof LineTo) {
                writeLineTo(coordinate);
            } else if (coordinate instanceof RelLineTo) {
                writeRelLineTo(coordinate);
            } else if (coordinate instanceof ArcTo) {
                writeArcTo(coordinate);
            } else if (coordinate instanceof InfiniteLine) {
                writeInfiniteLine(coordinate);
            } else if (coordinate instanceof Ellipse) {
                writeEllipse(coordinate);
            } else if (coordinate instanceof EllipticalArcTo) {
                writeEllipticalArcTo(coordinate);
            } else if (coordinate instanceof RelEllipticalArcTo) {
                writeRelEllipticalArcTo(coordinate);
            } else if (coordinate instanceof SplineStart) {
                writeSplineStart(coordinate);
            } else if (coordinate instanceof SplineKnot) {
                writeSplineKnot(coordinate);
            } else if (coordinate instanceof PolylineTo) {
                writePolylineTo(coordinate);
            } else if (coordinate instanceof NURBSTo) {
                writeNURBSTo(coordinate);
            } else if (coordinate instanceof RelCubBezTo) {
                writeRelCubBezTo(coordinate);
            } else if (coordinate instanceof RelQuadBezTo) {
                writeRelQuadBezTo(coordinate);
            }
        }

        m_writer.writeEndElement();
    }

    void writeNoFill() {
        m_writer.saveValue(DGConst.GeomConst.NO_FILL, m_geom.getNoFill());
    }

    void writeNoQuickDrag() {
        m_writer.saveValue(DGConst.GeomConst.NO_QUICK_DRAG, m_geom.getNoQuickDrag());
    }

    void writeNoLine() {
        m_writer.saveValue(DGConst.GeomConst.NO_LINE, m_geom.getNoLine());
    }

    void writeNoShow() {
        m_writer.saveValue(DGConst.GeomConst.NO_SHOW, m_geom.getNoShow());
    }

    void writeNoSnap() {
        m_writer.saveValue(DGConst.GeomConst.NO_SNAP, m_geom.getNoSnap());
    }

    void writeMoveTo(Coordinate coordinate) {
        new ExpMoveTo((MoveTo) coordinate, m_writer).write();
    }

    void writeRelMoveTo(Coordinate coordinate) {
        new ExpRelMoveTo((RelMoveTo) coordinate, m_writer).write();
    }

    void writeLineTo(Coordinate coordinate) {
        new ExpLineTo((LineTo) coordinate, m_writer).write();
    }

    void writeRelLineTo(Coordinate coordinate) {
        new ExpRelLineTo((RelLineTo) coordinate, m_writer).write();
    }

    void writeArcTo(Coordinate coordinate) {
        new ExpArcTo((ArcTo) coordinate, m_writer).write();
    }

    void writeInfiniteLine(Coordinate coordinate) {
        new ExpInfiniteLine((InfiniteLine) coordinate, m_writer).write();
    }

    void writePolylineTo(Coordinate coordinate) {
        new ExpPolylineTo((PolylineTo) coordinate, m_writer).write();
    }

    void writeEllipse(Coordinate coordinate) {
        new ExpEllipse((Ellipse) coordinate, m_writer).write();
    }

    void writeEllipticalArcTo(Coordinate coordinate) {
        new ExpEllipticalArcTo((EllipticalArcTo) coordinate, m_writer).write();
    }

    void writeRelEllipticalArcTo(Coordinate coordinate) {
        new ExpRelEllipticalArcTo((RelEllipticalArcTo) coordinate, m_writer).write();
    }

    void writeSplineStart(Coordinate coordinate) {
        new ExpSplineStart((SplineStart) coordinate, m_writer).write();
    }

    void writeSplineKnot(Coordinate coordinate) {
        new ExpSplineKnot((SplineKnot) coordinate, m_writer).write();
    }

    void writeNURBSTo(Coordinate coordinate) {
        new ExpNURBSTo((NURBSTo) coordinate, m_writer).write();
    }

    void writeRelCubBezTo(Coordinate coordinate) {
        new ExpRelCubBezTo((RelCubBezTo) coordinate, m_writer).write();
    }

    void writeRelQuadBezTo(Coordinate coordinate) {
        new ExpRelQuadBezTo((RelQuadBezTo) coordinate, m_writer).write();
    }
}
