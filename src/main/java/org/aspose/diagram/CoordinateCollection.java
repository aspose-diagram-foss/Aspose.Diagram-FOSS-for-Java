package org.aspose.diagram;

import java.util.ArrayList;

/**
 * Coordinate collection.
 */
public class CoordinateCollection extends Collection<Coordinate> {

    // Private fields
    private Node m_parent;
    private MoveToCollection m_moveToCol;
    private LineToCollection m_lineToCol;
    private ArcToCollection m_arcToCol;
    private InfiniteLineCollection m_infiniteLineCol;
    private EllipseCollection m_ellipseCol;
    private EllipticalArcToCollection m_ellipticalArcToCol;
    private SplineStartCollection m_splineStartCol;
    private SplineKnotCollection m_splineKnotCol;
    private PolylineToCollection m_polylineToCol;
    private NURBSToCollection m_nurbsToCol;

    private RelMoveToCollection m_relMoveToCol;
    private RelLineToCollection m_relLineToCol;
    private RelEllipticalArcToCollection m_relEllipticalArcToCol;
    private RelCubBezToCollection m_relCubBezToCol;
    private RelQuadBezToCollection m_relQuadBezToCol;

    /**
     * Coordinate collection.
     */
    CoordinateCollection(Node parent) {
        this.m_parent = parent;
        init();
    }

    // Property getters (read‑only)

    /**
     * Contains the x- and y-coordinates of the first vertex of a shape, or contains the x- and y-coordinates of the first vertex after a break in a path.
     *
     * @return the x- and y-coordinates of the first vertex of a shape, or contains the x- and y-coordinates of the first vertex after a break in a path.
     */
    public MoveToCollection getMoveToCol() {
        return m_moveToCol;
    }

    /**
     * Contains x- and y-coordinates of the ending vertex of a straight line segment. These coordinates are contained in the X and Y elements, respectively.
     *
     * @return x- and y-coordinates of the ending vertex of a straight line segment. These coordinates are contained in the X and Y elements, respectively.
     */
    public LineToCollection getLineToCol() {
        return m_lineToCol;
    }

    /**
     * Contains the x- and y-coordinates and bow of a circular arc represented respectively by the X, Y, and A elements.
     *
     * @return the x- and y-coordinates and bow of a circular arc represented respectively by the X, Y, and A elements.
     */
    public ArcToCollection getArcToCol() {
        return m_arcToCol;
    }

    /**
     * Contains elements specifying the x- and y-coordinates of two points on an infinite line. The X and Y elements specify the x- and y-coordinates of the first point, and the A and B elements specify the x- and y-coordinates of the second point.
     *
     * @return elements specifying the x- and y-coordinates of two points on an infinite line. The X and Y elements specify the x- and y-coordinates of the first point, and the A and B elements specify the x- and y-coordinates of the second point.
     */
    public InfiniteLineCollection getInfiniteLineCol() {
        return m_infiniteLineCol;
    }

    /**
     * Contains elements specifying the x- and y-coordinates of the ellipse's center point and two points on the ellipse.
     *
     * @return elements specifying the x- and y-coordinates of the ellipse's center point and two points on the ellipse.
     */
    public EllipseCollection getEllipseCol() {
        return m_ellipseCol;
    }

    /**
     * Contains elements that specify information about an elliptical arc.
     *
     * @return elements that specify information about an elliptical arc.
     */
    public EllipticalArcToCollection getEllipticalArcToCol() {
        return m_ellipticalArcToCol;
    }

    /**
     * Contains x- and y-coordinates for a spline's second control point, its second knot, its first knot, the last knot, and the degree of the spline. This information is contained in the X, Y, A, B, C, and D elements, respectively.
     *
     * @return x- and y-coordinates for a spline's second control point, its second knot, its first knot, the last knot, and the degree of the spline. This information is contained in the X, Y, A, B, C, and D elements, respectively.
     */
    public SplineStartCollection getSplineStartCol() {
        return m_splineStartCol;
    }

    /**
     * Contains x- and y-coordinates for a spline's control point and a spline's knot, represented by the X, Y, and A elements, respectively.
     *
     * @return x- and y-coordinates for a spline's control point and a spline's knot, represented by the X, Y, and A elements, respectively.
     */
    public SplineKnotCollection getSplineKnotCol() {
        return m_splineKnotCol;
    }

    /**
     * Contains x- and y-coordinates of the last point of a polyline and a polyline formula. The coordinates are specified in the X and Y elements, and the formula is specified in the A element.
     *
     * @return x- and y-coordinates of the last point of a polyline and a polyline formula. The coordinates are specified in the X and Y elements, and the formula is specified in the A element.
     */
    public PolylineToCollection getPolylineToCol() {
        return m_polylineToCol;
    }

    /**
     * Contains the x- and y-coordinates, position of the second to last knot, position of the last weight, position of the first knot, position of the first weight, and the formula for a nonuniform rational B-spline (NURBS). This information is specified in the X, Y, A, B, C, D, and E elements, respectively.
     *
     * @return the x- and y-coordinates, position of the second to last knot, position of the last weight, position of the first knot, position of the first weight, and the formula for a nonuniform rational B-spline (NURBS). This information is specified in the X, Y, A, B, C, D, and E elements, respectively.
     */
    public NURBSToCollection getNURBSToCol() {
        return m_nurbsToCol;
    }

    /**
     * Contains x- and y-coordinates for a RelCubBezTo's points.Coordinates are specified as relative coordinates.
     *
     * @return x- and y-coordinates for a RelCubBezTo's points.Coordinates are specified as relative coordinates.
     */
    public RelCubBezToCollection getRelCubBezToCol() {
        return m_relCubBezToCol;
    }

    /**
     * Contains x- and y-coordinates for a RelQuadBezTo's points.Coordinates are specified as relative coordinates.
     *
     * @return x- and y-coordinates for a RelQuadBezTo's points.Coordinates are specified as relative coordinates.
     */
    public RelQuadBezToCollection getRelQuadBezToCol() {
        return m_relQuadBezToCol;
    }

    /**
     * Contains the x- and y-coordinates of the first vertex of a shape, or contains the x- and y-coordinates of the first vertex after a break in a path.Coordinates are specified as relative coordinates.
     *
     * @return the x- and y-coordinates of the first vertex of a shape, or contains the x- and y-coordinates of the first vertex after a break in a path.Coordinates are specified as relative coordinates.
     */
    public RelMoveToCollection getRelMoveToCol() {
        return m_relMoveToCol;
    }

    /**
     * Contains x- and y-coordinates of the ending vertex of a straight line segment. These coordinates are contained in the X and Y elements, respectively.Coordinates are specified as relative coordinates.
     *
     * @return x- and y-coordinates of the ending vertex of a straight line segment. These coordinates are contained in the X and Y elements, respectively.Coordinates are specified as relative coordinates.
     */
    public RelLineToCollection getRelLineToCol() {
        return m_relLineToCol;
    }

    /**
     * Contains elements that specify information about an elliptical arc.Coordinates are specified as relative coordinates.
     *
     * @return elements that specify information about an elliptical arc.Coordinates are specified as relative coordinates.
     */
    public RelEllipticalArcToCollection getRelEllipticalArcToCol() {
        return m_relEllipticalArcToCol;
    }

    // -------------------------------------------------------------------------
    // Add / Remove methods
    // -------------------------------------------------------------------------

    /**
     * Adds a generic Coordinate to the collection.
     * This method hides the base add method.
     */
    public int add(Coordinate item) {
        if (item instanceof MoveTo) {
            m_moveToCol.add((MoveTo) item);
        } else if (item instanceof LineTo) {
            m_lineToCol.add((LineTo) item);
        } else if (item instanceof ArcTo) {
            m_arcToCol.add((ArcTo) item);
        } else if (item instanceof InfiniteLine) {
            m_infiniteLineCol.add((InfiniteLine) item);
        } else if (item instanceof Ellipse) {
            m_ellipseCol.add((Ellipse) item);
        } else if (item instanceof EllipticalArcTo) {
            m_ellipticalArcToCol.add((EllipticalArcTo) item);
        } else if (item instanceof SplineStart) {
            m_splineStartCol.add((SplineStart) item);
        } else if (item instanceof SplineKnot) {
            m_splineKnotCol.add((SplineKnot) item);
        } else if (item instanceof PolylineTo) {
            m_polylineToCol.add((PolylineTo) item);
        } else if (item instanceof NURBSTo) {
            m_nurbsToCol.add((NURBSTo) item);
        } else if (item instanceof RelCubBezTo) {
            m_relCubBezToCol.add((RelCubBezTo) item);
        } else if (item instanceof RelQuadBezTo) {
            m_relQuadBezToCol.add((RelQuadBezTo) item);
        } else if (item instanceof RelMoveTo) {
            m_relMoveToCol.add((RelMoveTo) item);
        } else if (item instanceof RelLineTo) {
            m_relLineToCol.add((RelLineTo) item);
        } else if (item instanceof RelEllipticalArcTo) {
            m_relEllipticalArcToCol.add((RelEllipticalArcTo) item);
        }
        // set parent relationship
        if (item.getNode() != null) {
            item.getNode().setParent(m_parent);
        }
        getInnerList().add(item);
        return getInnerList().size() - 1;
    }

    public void remove(Coordinate item) {
        if (item instanceof MoveTo) {
            m_moveToCol.remove((MoveTo) item);
        } else if (item instanceof LineTo) {
            m_lineToCol.remove((LineTo) item);
        } else if (item instanceof ArcTo) {
            m_arcToCol.remove((ArcTo) item);
        } else if (item instanceof InfiniteLine) {
            m_infiniteLineCol.remove((InfiniteLine) item);
        } else if (item instanceof Ellipse) {
            m_ellipseCol.remove((Ellipse) item);
        } else if (item instanceof EllipticalArcTo) {
            m_ellipticalArcToCol.remove((EllipticalArcTo) item);
        } else if (item instanceof SplineStart) {
            m_splineStartCol.remove((SplineStart) item);
        } else if (item instanceof SplineKnot) {
            m_splineKnotCol.remove((SplineKnot) item);
        } else if (item instanceof PolylineTo) {
            m_polylineToCol.remove((PolylineTo) item);
        } else if (item instanceof NURBSTo) {
            m_nurbsToCol.remove((NURBSTo) item);
        } else if (item instanceof RelCubBezTo) {
            m_relCubBezToCol.remove((RelCubBezTo) item);
        } else if (item instanceof RelQuadBezTo) {
            m_relQuadBezToCol.remove((RelQuadBezTo) item);
        } else if (item instanceof RelMoveTo) {
            m_relMoveToCol.remove((RelMoveTo) item);
        } else if (item instanceof RelLineTo) {
            m_relLineToCol.remove((RelLineTo) item);
        } else if (item instanceof RelEllipticalArcTo) {
            m_relEllipticalArcToCol.remove((RelEllipticalArcTo) item);
        }
        getInnerList().remove(item);
    }

    // Specific type add / remove overloads

    public int add(MoveTo item) {
        m_moveToCol.add(item);
        if (item.getNode() != null) {
            item.getNode().setParent(m_parent);
        }
        getInnerList().add(item);
        return getInnerList().size() - 1;
    }

    public void remove(MoveTo item) {
        m_moveToCol.remove(item);
        getInnerList().remove(item);
    }

    public int add(LineTo item) {
        m_lineToCol.add(item);
        if (item.getNode() != null) {
            item.getNode().setParent(m_parent);
        }
        getInnerList().add(item);
        return getInnerList().size() - 1;
    }

    void insert(int index, LineTo item) {
        m_lineToCol.add(item);
        if (item.getNode() != null) {
            item.getNode().setParent(m_parent);
        }
        getInnerList().add(index, item);
    }

    public void remove(LineTo item) {
        m_lineToCol.remove(item);
        getInnerList().remove(item);
    }

    public int add(ArcTo item) {
        m_arcToCol.add(item);
        if (item.getNode() != null) {
            item.getNode().setParent(m_parent);
        }
        getInnerList().add(item);
        return getInnerList().size() - 1;
    }

    public void remove(ArcTo item) {
        m_arcToCol.remove(item);
        getInnerList().remove(item);
    }

    public int add(InfiniteLine item) {
        m_infiniteLineCol.add(item);
        if (item.getNode() != null) {
            item.getNode().setParent(m_parent);
        }
        getInnerList().add(item);
        return getInnerList().size() - 1;
    }

    public void remove(InfiniteLine item) {
        m_infiniteLineCol.remove(item);
        getInnerList().remove(item);
    }

    public int add(Ellipse item) {
        m_ellipseCol.add(item);
        if (item.getNode() != null) {
            item.getNode().setParent(m_parent);
        }
        getInnerList().add(item);
        return getInnerList().size() - 1;
    }

    public void remove(Ellipse item) {
        m_ellipseCol.remove(item);
        getInnerList().remove(item);
    }

    public int add(EllipticalArcTo item) {
        m_ellipticalArcToCol.add(item);
        if (item.getNode() != null) {
            item.getNode().setParent(m_parent);
        }
        getInnerList().add(item);
        return getInnerList().size() - 1;
    }

    public void remove(EllipticalArcTo item) {
        m_ellipticalArcToCol.remove(item);
        getInnerList().remove(item);
    }

    public int add(SplineStart item) {
        m_splineStartCol.add(item);
        if (item.getNode() != null) {
            item.getNode().setParent(m_parent);
        }
        getInnerList().add(item);
        return getInnerList().size() - 1;
    }

    public void remove(SplineStart item) {
        m_splineStartCol.remove(item);
        getInnerList().remove(item);
    }

    public int add(SplineKnot item) {
        m_splineKnotCol.add(item);
        if (item.getNode() != null) {
            item.getNode().setParent(m_parent);
        }
        getInnerList().add(item);
        return getInnerList().size() - 1;
    }

    public void remove(SplineKnot item) {
        m_splineKnotCol.remove(item);
        getInnerList().remove(item);
    }

    public int add(PolylineTo item) {
        m_polylineToCol.add(item);
        if (item.getNode() != null) {
            item.getNode().setParent(m_parent);
        }
        getInnerList().add(item);
        return getInnerList().size() - 1;
    }

    public void remove(PolylineTo item) {
        m_polylineToCol.remove(item);
        getInnerList().remove(item);
    }

    public int add(NURBSTo item) {
        m_nurbsToCol.add(item);
        if (item.getNode() != null) {
            item.getNode().setParent(m_parent);
        }
        getInnerList().add(item);
        return getInnerList().size() - 1;
    }

    public void remove(NURBSTo item) {
        m_nurbsToCol.remove(item);
        getInnerList().remove(item);
    }

    public int add(RelCubBezTo item) {
        m_relCubBezToCol.add(item);
        if (item.getNode() != null) {
            item.getNode().setParent(m_parent);
        }
        getInnerList().add(item);
        return getInnerList().size() - 1;
    }

    public void remove(RelCubBezTo item) {
        m_relCubBezToCol.remove(item);
        getInnerList().remove(item);
    }

    public int add(RelQuadBezTo item) {
        m_relQuadBezToCol.add(item);
        if (item.getNode() != null) {
            item.getNode().setParent(m_parent);
        }
        getInnerList().add(item);
        return getInnerList().size() - 1;
    }

    public void remove(RelQuadBezTo item) {
        m_relQuadBezToCol.remove(item);
        getInnerList().remove(item);
    }

    public int add(RelMoveTo item) {
        m_relMoveToCol.add(item);
        if (item.getNode() != null) {
            item.getNode().setParent(m_parent);
        }
        getInnerList().add(item);
        return getInnerList().size() - 1;
    }

    public void remove(RelMoveTo item) {
        m_relMoveToCol.remove(item);
        getInnerList().remove(item);
    }

    public int add(RelLineTo item) {
        m_relLineToCol.add(item);
        if (item.getNode() != null) {
            item.getNode().setParent(m_parent);
        }
        getInnerList().add(item);
        return getInnerList().size() - 1;
    }

    public void remove(RelLineTo item) {
        m_relLineToCol.remove(item);
        getInnerList().remove(item);
    }

    public int add(RelEllipticalArcTo item) {
        m_relEllipticalArcToCol.add(item);
        if (item.getNode() != null) {
            item.getNode().setParent(m_parent);
        }
        getInnerList().add(item);
        return getInnerList().size() - 1;
    }

    public void remove(RelEllipticalArcTo item) {
        m_relEllipticalArcToCol.remove(item);
        getInnerList().remove(item);
    }

    // -------------------------------------------------------------------------
    // Internal helper methods
    // -------------------------------------------------------------------------

    /**
     * Retrieves a Coordinate by its Visio index (IX).
     */
    Coordinate getCoordinate(int IX) {
        for (Coordinate item : getInnerList()) {
            if (item.getIX() == IX) {
                return item;
            }
        }
        return null;
    }

    // -------------------------------------------------------------------------
    // Initialization
    // -------------------------------------------------------------------------

    private void init() {
        m_moveToCol = new MoveToCollection(m_parent);
        m_lineToCol = new LineToCollection(m_parent);
        m_arcToCol = new ArcToCollection(m_parent);
        m_infiniteLineCol = new InfiniteLineCollection(m_parent);
        m_ellipseCol = new EllipseCollection(m_parent);
        m_ellipticalArcToCol = new EllipticalArcToCollection(m_parent);
        m_splineStartCol = new SplineStartCollection(m_parent);
        m_splineKnotCol = new SplineKnotCollection(m_parent);
        m_polylineToCol = new PolylineToCollection(m_parent);
        m_nurbsToCol = new NURBSToCollection(m_parent);

        m_relMoveToCol = new RelMoveToCollection(m_parent);
        m_relLineToCol = new RelLineToCollection(m_parent);
        m_relEllipticalArcToCol = new RelEllipticalArcToCollection(m_parent);
        m_relCubBezToCol = new RelCubBezToCollection(m_parent);
        m_relQuadBezToCol = new RelQuadBezToCollection(m_parent);
    }
}
