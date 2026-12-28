package org.aspose.diagram;

/**
 * Helps to inherit properties of different types.
 */
class InheriteHelper {

    static int addCoordinateByType(Geom geom, Coordinate coord) {
        if (coord instanceof MoveTo) {
            return geom.getCoordinateCol().add((MoveTo) coord);
        }
        if (coord instanceof LineTo) {
            return geom.getCoordinateCol().add((LineTo) coord);
        }
        if (coord instanceof RelMoveTo) {
            return geom.getCoordinateCol().add((RelMoveTo) coord);
        }
        if (coord instanceof RelLineTo) {
            return geom.getCoordinateCol().add((RelLineTo) coord);
        }
        if (coord instanceof RelEllipticalArcTo) {
            return geom.getCoordinateCol().add((RelEllipticalArcTo) coord);
        }
        if (coord instanceof ArcTo) {
            return geom.getCoordinateCol().add((ArcTo) coord);
        }
        if (coord instanceof InfiniteLine) {
            return geom.getCoordinateCol().add((InfiniteLine) coord);
        }
        if (coord instanceof Ellipse) {
            return geom.getCoordinateCol().add((Ellipse) coord);
        }
        if (coord instanceof EllipticalArcTo) {
            return geom.getCoordinateCol().add((EllipticalArcTo) coord);
        }
        if (coord instanceof SplineStart) {
            return geom.getCoordinateCol().add((SplineStart) coord);
        }
        if (coord instanceof SplineKnot) {
            return geom.getCoordinateCol().add((SplineKnot) coord);
        }
        if (coord instanceof PolylineTo) {
            return geom.getCoordinateCol().add((PolylineTo) coord);
        }
        if (coord instanceof NURBSTo) {
            return geom.getCoordinateCol().add((NURBSTo) coord);
        }
        if (coord instanceof RelCubBezTo) {
            return geom.getCoordinateCol().add((RelCubBezTo) coord);
        }
        if (coord instanceof RelQuadBezTo) {
            return geom.getCoordinateCol().add((RelQuadBezTo) coord);
        }
        // workaround, not all coordinates supported
        return geom.getCoordinateCol().getCount();
    }
}
