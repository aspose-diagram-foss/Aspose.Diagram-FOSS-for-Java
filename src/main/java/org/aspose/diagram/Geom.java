package org.aspose.diagram;

/**
 * Contains elements that specify the coordinates of the vertices for the lines and arcs that make up the shape.
 * If the shape has more than one path, there is a Geom element for each path.
 */
public class Geom implements Cloneable {

    // Private fields
    private int m_Del = ShareConst.BOOL_DEFAULT;
    private int m_IX = ShareConst.INT_DEFAULT;
    private int m_JumpCount = 0;
    private boolean m_IsInk = false;
    private boolean m_HasArrow = true;
    private Node m_Node;
    private BoolValue m_NoFill = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_NoLine = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_NoShow = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_NoSnap = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_NoQuickDrag = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private CoordinateCollection m_CoordinateCol;

    // Constructors
    public Geom() {
        this(null);
    }

    Geom(Node parent) {
        m_Node = new GeomNode(this, parent);
        init();
    }


    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return DGConst.GeomConst.GEOM;
    }

    boolean isDefault() {
        return m_Del == ShareConst.BOOL_DEFAULT &&
               m_IX == ShareConst.INT_DEFAULT &&
               m_NoFill.isDefault() &&
               m_NoLine.isDefault() &&
               m_NoShow.isDefault() &&
               m_NoSnap.isDefault() &&
               m_CoordinateCol.getCount() == 0 &&
               m_NoQuickDrag.isDefault();
    }

    /**
     * The zero-based index of the element within its parent element.
     *
     * @return the zero-based index of the element within its parent element.
     */
    public int getIX() {
        return m_IX;
    }

    /**
     * Sets the zero-based index of the element within its parent element.
     *
     * @param value the new zero-based index of the element within its parent element.
     */
    public void setIX(int value) {
        m_IX = value;
    }

    /**
     * A flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     *
     * @return a flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     */
    public int getDel() {
        return m_Del;
    }

    /**
     * Sets the flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     *
     * @param value the new flag indicating whether the element has been deleted locally. A value of 1 indicates that the element was deleted locally.
     */
    public void setDel(int value) {
        m_Del = value;
    }

    /**
     * Collection of coordinates. It shows sequence of coordinates.
     *
     * @return collection of coordinates. It shows sequence of coordinates.
     */
    public CoordinateCollection getCoordinateCol() {
        return m_CoordinateCol;
    }

    /**
     * Specifies whether a path can be filled.
     *
     * @return a path can be filled.
     */
    public BoolValue getNoFill() {
        return m_NoFill;
    }

    /**
     * Sets whether a path can be filled.
     *
     * @param value the new path can be filled.
     */
    public void setNoFill(BoolValue value) {
        m_NoFill = value;
    }

    /**
     * Specifies whether a line is drawn around the boundary of the path.
     *
     * @return a line is drawn around the boundary of the path.
     */
    public BoolValue getNoLine() {
        return m_NoLine;
    }

    /**
     * Sets whether a line is drawn around the boundary of the path.
     *
     * @param value the new line is drawn around the boundary of the path.
     */
    public void setNoLine(BoolValue value) {
        m_NoLine = value;
    }

    /**
     * Specifies whether a path is displayed on the drawing page.
     *
     * @return a path is displayed on the drawing page.
     */
    public BoolValue getNoShow() {
        return m_NoShow;
    }

    /**
     * Sets whether a path is displayed on the drawing page.
     *
     * @param value the new path is displayed on the drawing page.
     */
    public void setNoShow(BoolValue value) {
        m_NoShow = value;
    }

    /**
     * Specifies whether other shapes snap to a path.
     *
     * @return other shapes snap to a path.
     */
    public BoolValue getNoSnap() {
        return m_NoSnap;
    }

    /**
     * Sets whether other shapes snap to a path.
     *
     * @param value the new no snap.
     */
    public void setNoSnap(BoolValue value) {
        m_NoSnap = value;
    }

    /**
     * Determines whether a shape can be selected or dragged when the user clicks the filled area defined by the Geometry section.
     *
     * @return a shape can be selected or dragged when the user clicks the filled area defined by the Geometry section.
     */
    public BoolValue getNoQuickDrag() {
        return m_NoQuickDrag;
    }

    /**
     * Sets whether a shape can be selected or dragged when the user clicks the filled area defined by the Geometry section.
     *
     * @param value the new shape can be selected or dragged when the user clicks the filled area defined by the Geometry section.
     */
    public void setNoQuickDrag(BoolValue value) {
        m_NoQuickDrag = value;
    }

    /**
     * Returns IX value for next shape's coordinate collection member.
     *
     * @return IX value for next shape's coordinate collection member.
     */
    public int getNextCoordinateIX() {
        int res = 0;
        for (Coordinate coordinate : this.getCoordinateCol()) {
            if (coordinate.getIX() >= res) {
                res = coordinate.getIX() + 1;
            }
        }
        return res;
    }

    // internal bool HasFormula() => hasFormula()
    boolean hasFormula() {
        if (getCoordinateCol().getCount() == 0) {
            return false;
        }
        for (Coordinate item : this.getCoordinateCol()) {
            if (item instanceof MoveTo) {
                if (((MoveTo) item).isHaveFormula()) {
                    return true;
                }
            } else if (item instanceof LineTo) {
                if (((LineTo) item).isHaveFormula()) {
                    return true;
                }
            } else if (item instanceof ArcTo) {
                if (((ArcTo) item).isHaveFormula()) {
                    return true;
                }
            } else if (item instanceof InfiniteLine) {
                if (((InfiniteLine) item).isHaveFormula()) {
                    return true;
                }
            } else if (item instanceof Ellipse) {
                if (((Ellipse) item).isHaveFormula()) {
                    return true;
                }
            } else if (item instanceof EllipticalArcTo) {
                if (((EllipticalArcTo) item).isHaveFormula()) {
                    return true;
                }
            } else if (item instanceof SplineStart) {
                if (((SplineStart) item).isHaveFormula()) {
                    return true;
                }
            } else if (item instanceof SplineKnot) {
                if (((SplineKnot) item).isHaveFormula()) {
                    return true;
                }
            } else if (item instanceof PolylineTo) {
                if (((PolylineTo) item).isHaveFormula()) {
                    return true;
                }
            } else if (item instanceof NURBSTo) {
                if (((NURBSTo) item).isHaveFormula()) {
                    return true;
                }
            } else if (item instanceof RelCubBezTo) {
                if (((RelCubBezTo) item).isHaveFormula()) {
                    return true;
                }
            } else if (item instanceof RelQuadBezTo) {
                if (((RelQuadBezTo) item).isHaveFormula()) {
                    return true;
                }
            } else if (item instanceof RelMoveTo) {
                if (((RelMoveTo) item).isHaveFormula()) {
                    return true;
                }
            } else if (item instanceof RelLineTo) {
                if (((RelLineTo) item).isHaveFormula()) {
                    return true;
                }
            } else if (item instanceof RelEllipticalArcTo) {
                if (((RelEllipticalArcTo) item).isHaveFormula()) {
                    return true;
                }
            }
        }
        return false;
    }

    int getJumpCount() {
        return m_JumpCount;
    }

    void setJumpCount(int value) {
        m_JumpCount = value;
    }

    boolean isHasArrow() {
        return m_HasArrow;
    }

    void setHasArrow(boolean value) {
        m_HasArrow = value;
    }

    boolean isInk() {
        return m_IsInk;
    }

    void setInk(boolean value) {
        m_IsInk = value;
    }

    boolean hasOnlyEllipse() {
        if (getCoordinateCol().getCount() == 0) {
            return false;
        }
        for (Coordinate coordinate : this.getCoordinateCol()) {
            if (coordinate instanceof Ellipse) {
                continue;
            } else {
                return false;
            }
        }
        return true;
    }

    private void init() {
        m_CoordinateCol = new CoordinateCollection(getNode());
    }

    // Nested class
    static class GeomNode extends Node {
        private Geom m_obj;

        GeomNode(Geom obj, Node parent) {
            super(obj.getNodeName(), parent);
            m_obj = obj;
        }

        GeomNode(Geom obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }

        @Override
        protected String getInternalPath() {
            return super.getInternalPath() + String.format(ShareConst.INDEX, m_obj.getIX());
        }
    }

    @Override
    public Object clone() {
        try {
            Object copy = super.clone();
            CloneHelper.createDeepCopy(copy);
            return copy;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }
}
