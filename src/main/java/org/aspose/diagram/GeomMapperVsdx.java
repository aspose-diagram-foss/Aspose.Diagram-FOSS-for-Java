package org.aspose.diagram;

/**
 * Mapper for Geom class (Vsdx).
 */
class GeomMapperVsdx extends VsdxMapperSection {

    // Private fields
    private Geom m_Geom;

    // Public Constructors
    GeomMapperVsdx(Geom geom, VsdxXmlHelper xmlHelper) {
        super(geom.getNode(), xmlHelper); // base constructor call
        this.m_Geom = geom;
    }

    // Protected methods

    @Override
    protected void readChildElements() throws Exception{
        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readSectionElement(element, VsdxConst.SECTION)) {
            switch (element.getValue()) {
                case VsdxConst.ROW:
                    newCoordinate();
                    break;
                case DGConst.GeomConst.NO_FILL:
                    loadNoFill();
                    break;
                case DGConst.GeomConst.NO_LINE:
                    loadNoLine();
                    break;
                case DGConst.GeomConst.NO_SHOW:
                    loadNoShow();
                    break;
                case DGConst.GeomConst.NO_SNAP:
                    loadNoSnap();
                    break;
                case DGConst.GeomConst.NO_QUICK_DRAG:
                    loadNoQuickDrag();
                    break;
                default:
                    // Unknown element – ignore or handle as needed
                    break;
            }
        }
    }

    @Override
    protected void readAttributes() {
        m_Geom.setIX(getXmlHelperR().readAttributeInt(DGConst.IX, m_Geom.getIX()));
        m_Geom.setDel(getXmlHelperR().readAttributeBool(DGConst.DEL, m_Geom.getDel()));
    }

    // Private methods – Load helpers

    void loadNoFill() {
        loadValue(m_Geom.getNoFill());
    }

    void loadNoLine() {
        loadValue(m_Geom.getNoLine());
    }

    void loadNoShow() {
        loadValue(m_Geom.getNoShow());
    }

    void loadNoSnap() {
        loadValue(m_Geom.getNoSnap());
    }

    void loadNoQuickDrag() {
        loadValue(m_Geom.getNoQuickDrag());
    }

    void newCoordinate() throws Exception {
        String coordType = getXmlHelperR().readAttribute(VsdxConst.T, "");
        if (coordType.length() == 0) {
            Except.diagramException(Resource.getString("elemerr", m_Geom.getNode().getPath()));
        }
        this.createCoordinateByType(coordType);
    }

    private void createCoordinateByType(String coordType) throws Exception{
        switch (coordType) {
            case DGConst.GeomConst.MOVE_TO:
                loadMoveTo();
                break;
            case DGConst.GeomConst.REL_MOVE_TO:
                loadRelMoveTo();
                break;
            case DGConst.GeomConst.LINE_TO:
                loadLineTo();
                break;
            case DGConst.GeomConst.REL_LINE_TO:
                loadRelLineTo();
                break;
            case DGConst.GeomConst.ARC_TO:
                loadArcTo();
                break;
            case DGConst.GeomConst.INFINITE_LINE:
                loadInfiniteLine();
                break;
            case DGConst.GeomConst.ELLIPSE:
                loadEllipse();
                break;
            case DGConst.GeomConst.ELLIPTICAL_ARC_TO:
                loadEllipticalArcTo();
                break;
            case DGConst.GeomConst.REL_ELLIPTICAL_ARC_TO:
                loadRelEllipticalArcTo();
                break;
            case DGConst.GeomConst.SPLINE_START:
                loadSplineStart();
                break;
            case DGConst.GeomConst.SPLINE_KNOT:
                loadSplineKnot();
                break;
            case DGConst.GeomConst.POLYLINE_TO:
                loadPolylineTo();
                break;
            case DGConst.GeomConst.NURBS_TO:
                loadNURBSTo();
                break;
            case DGConst.GeomConst.REL_CUB_BEZ_TO:
                loadRelCubBezTo();
                break;
            case DGConst.GeomConst.REL_QUAD_BEZ_TO:
                loadRelQuadBezTo();
                break;
            default:
                Except.diagramException(Resource.getString("unknowncoordinatetypeerr", coordType));
                break;
        }
    }

    void loadRelQuadBezTo() throws Exception{
        RelQuadBezTo relQuadBezTo = new RelQuadBezTo(m_Geom.getNode());
        new RelQuadBezToMapperVsdx(relQuadBezTo, getXmlHelperR()).load();
        m_Geom.getCoordinateCol().add(relQuadBezTo);
    }

    void loadRelEllipticalArcTo() throws Exception{
        RelEllipticalArcTo ellipticalArcTo = new RelEllipticalArcTo(m_Geom.getNode());
        new RelEllipticalArcToMapperVsdx(ellipticalArcTo, getXmlHelperR()).load();
        m_Geom.getCoordinateCol().add(ellipticalArcTo);
    }

    void loadRelLineTo() throws Exception{
        RelLineTo lineTo = new RelLineTo(m_Geom.getNode());
        new RelLineToMapperVsdx(lineTo, getXmlHelperR()).load();
        m_Geom.getCoordinateCol().add(lineTo);
    }

    void loadRelMoveTo() throws Exception{
        RelMoveTo moveTo = new RelMoveTo(m_Geom.getNode());
        new RelMoveToMapperVsdx(moveTo, getXmlHelperR()).load();
        m_Geom.getCoordinateCol().add(moveTo);
    }

    void loadRelCubBezTo() throws Exception{
        RelCubBezTo relCubBezTo = new RelCubBezTo(m_Geom.getNode());
        new RelCubBezToMapperVsdx(relCubBezTo, getXmlHelperR()).load();
        m_Geom.getCoordinateCol().add(relCubBezTo);
    }

    void loadMoveTo() throws Exception{
        MoveTo moveTo = new MoveTo(m_Geom.getNode());
        new MoveToMapperVsdx(moveTo, getXmlHelperR()).load();
        m_Geom.getCoordinateCol().add(moveTo);
    }

    void loadLineTo() throws Exception{
        LineTo lineTo = new LineTo(m_Geom.getNode());
        new LineToMapperVsdx(lineTo, getXmlHelperR()).load();
        m_Geom.getCoordinateCol().add(lineTo);
    }

    void loadArcTo() throws Exception{
        ArcTo arcTo = new ArcTo(m_Geom.getNode());
        new ArcToMapperVsdx(arcTo, getXmlHelperR()).load();
        m_Geom.getCoordinateCol().add(arcTo);
    }

    void loadInfiniteLine() throws Exception{
        InfiniteLine infiniteLine = new InfiniteLine(m_Geom.getNode());
        new InfiniteLineMapperVsdx(infiniteLine, getXmlHelperR()).load();
        m_Geom.getCoordinateCol().add(infiniteLine);
    }

    void loadEllipse() throws Exception{
        Ellipse ellipse = new Ellipse(m_Geom.getNode());
        new EllipseMapperVsdx(ellipse, getXmlHelperR()).load();
        m_Geom.getCoordinateCol().add(ellipse);
    }

    void loadEllipticalArcTo() throws Exception{
        EllipticalArcTo ellipticalArcTo = new EllipticalArcTo(m_Geom.getNode());
        new EllipticalArcToMapperVsdx(ellipticalArcTo, getXmlHelperR()).load();
        m_Geom.getCoordinateCol().add(ellipticalArcTo);
    }

    void loadSplineStart() throws Exception{
        SplineStart splineStart = new SplineStart(m_Geom.getNode());
        new SplineStartMapperVsdx(splineStart, getXmlHelperR()).load();
        m_Geom.getCoordinateCol().add(splineStart);
    }

    void loadSplineKnot() throws Exception{
        SplineKnot splineKnot = new SplineKnot(m_Geom.getNode());
        new SplineKnotMapperVsdx(splineKnot, getXmlHelperR()).load();
        m_Geom.getCoordinateCol().add(splineKnot);
    }

    void loadPolylineTo() throws Exception{
        PolylineTo polylineTo = new PolylineTo(m_Geom.getNode());
        new PolylineToMapperVsdx(polylineTo, getXmlHelperR()).load();
        m_Geom.getCoordinateCol().add(polylineTo);
    }

    void loadNURBSTo() throws Exception {
        NURBSTo nurbsto = new NURBSTo(m_Geom.getNode());
        new NURBSToMapperVsdx(nurbsto, getXmlHelperR()).load();
        m_Geom.getCoordinateCol().add(nurbsto);
    }

}
