package org.aspose.diagram;

import java.util.ArrayList;
import org.aspose.diagram.PointF;

/**
 * Provide settings position and geoms for newly created shape.
 */
class GeomsHelper {

    static void addEllipse(Shape shape, double pinx, double piny, double width, double height) {
        Geom shapeGeom = new Geom();
        Ellipse coord = new Ellipse();
        coord.getX().setValue(width / 2);
        coord.getX().getUfe().setF("Width*0.5");

        coord.getY().getUfe().setF("Height*0.5");
        coord.getY().setValue(height / 2);

        coord.getA().setValue(width);
        coord.getA().getUfe().setF("Width*1");

        coord.getB().setValue(height / 2);
        coord.getB().getUfe().setF("Height*0.5");

        coord.getC().setValue(width / 2);
        coord.getC().getUfe().setF("Width*0.5");

        coord.getD().setValue(height);
        coord.getD().getUfe().setF("Height*1");
        coord.setIX(shapeGeom.getCoordinateCol().add(coord) + 1);

        // need to add geom in collection before working with coordinates
        // because in process working with coordinates in list of variables
        // new values are added permanently
        shapeGeom.setIX(shape.getGeoms().add(shapeGeom));
    }

    static void addLineTo(Shape shape, PointF[] points) {
        Geom shapeGeom = new Geom();
        MoveTo movetoCoord = new MoveTo();
        movetoCoord.getX().setValue(points[0].getX());
        if (shape.getXForm().getWidth().getValue() != 0) {
            movetoCoord.getX().getUfe().setF("Width*" + MiscUtils.doubleToString(movetoCoord.getX().getValue() / shape.getXForm().getWidth().getValue()));
        }
        movetoCoord.getY().setValue(points[0].getY());
        if (shape.getXForm().getHeight().getValue() != 0) {
            movetoCoord.getY().getUfe().setF("Height*" + MiscUtils.doubleToString(movetoCoord.getY().getValue() / shape.getXForm().getHeight().getValue()));
        }
        movetoCoord.setIX(shapeGeom.getCoordinateCol().add(movetoCoord) + 1);

        for (int i = 1; i < points.length; i++) {
            LineTo transformedCoord = new LineTo();
            transformedCoord.getX().setValue(points[i].getX());
            if (shape.getXForm().getWidth().getValue() != 0) {
                transformedCoord.getX().getUfe().setF("Width*" + MiscUtils.doubleToString(transformedCoord.getX().getValue() / shape.getXForm().getWidth().getValue()));
            }
            transformedCoord.getY().setValue(points[i].getY());
            if (shape.getXForm().getHeight().getValue() != 0) {
                transformedCoord.getY().getUfe().setF("Height*" + MiscUtils.doubleToString(transformedCoord.getY().getValue() / shape.getXForm().getHeight().getValue()));
            }
            transformedCoord.setIX(shapeGeom.getCoordinateCol().add(transformedCoord) + 1);
        }

        // need to add geom in collection before working with coordinates
        // because in process working with coordinates in list of variables
        // new values are added permanently
        shapeGeom.setIX(shape.getGeoms().add(shapeGeom));
    }

    static void addRectangle(Shape shape) {
        Geom shapeGeom = new Geom();
        RelMoveTo movetoCoord = new RelMoveTo();
        movetoCoord.getX().setValue(0);
        movetoCoord.getY().setValue(0);
        movetoCoord.setIX(shapeGeom.getCoordinateCol().add(movetoCoord) + 1);

        RelLineTo linetoCoord = new RelLineTo();
        linetoCoord.getX().setValue(1);
        linetoCoord.getY().setValue(0);
        linetoCoord.setIX(shapeGeom.getCoordinateCol().add(linetoCoord) + 1);

        linetoCoord = new RelLineTo();
        linetoCoord.getX().setValue(1);
        linetoCoord.getY().setValue(1);
        linetoCoord.setIX(shapeGeom.getCoordinateCol().add(linetoCoord) + 1);

        linetoCoord = new RelLineTo();
        linetoCoord.getX().setValue(0);
        linetoCoord.getY().setValue(1);
        linetoCoord.setIX(shapeGeom.getCoordinateCol().add(linetoCoord) + 1);

        linetoCoord = new RelLineTo();
        linetoCoord.getX().setValue(0);
        linetoCoord.getY().setValue(0);
        linetoCoord.setIX(shapeGeom.getCoordinateCol().add(linetoCoord) + 1);
        // need to add geom in collection before working with coordinates
        // because in process working with coordinates in list of variables
        // new values are added permanently
        shapeGeom.setIX(shape.getGeoms().add(shapeGeom));
    }

    static void addPolyLineTo(Shape shape, PointF[] points) {
        if (points == null || points.length == 0)
            return;
        Geom shapeGeom = new Geom();
        MoveTo movetoCoord = new MoveTo();
        movetoCoord.getX().setValue(points[0].getX());
        movetoCoord.getX().getUfe().setF("Width*" + MiscUtils.doubleToString(movetoCoord.getX().getValue() / shape.getXForm().getWidth().getValue()));
        movetoCoord.getY().setValue(points[0].getY());
        movetoCoord.getY().getUfe().setF("Height*" + MiscUtils.doubleToString(movetoCoord.getY().getValue() / shape.getXForm().getHeight().getValue()));
        movetoCoord.setIX(shapeGeom.getCoordinateCol().add(movetoCoord) + 1);

        PolylineTo transformedCoord = new PolylineTo();
        transformedCoord.getX().setValue(points[points.length - 1].getX());
        transformedCoord.getX().getUfe().setF("Width*" + MiscUtils.doubleToString(transformedCoord.getX().getValue() / shape.getXForm().getWidth().getValue()));
        transformedCoord.getY().setValue(points[points.length - 1].getY());
        transformedCoord.getY().getUfe().setF("Height*" + MiscUtils.doubleToString(transformedCoord.getY().getValue() / shape.getXForm().getHeight().getValue()));
        transformedCoord.getA().setValue("POLYLINE(1,1,");
        for (int i = 0; i < points.length; i++) {
            transformedCoord.getA().setValue(transformedCoord.getA().getValue() + MiscUtils.doubleToString(points[i].getX()));
            transformedCoord.getA().setValue(transformedCoord.getA().getValue() + ",");
            transformedCoord.getA().setValue(transformedCoord.getA().getValue() + MiscUtils.doubleToString(points[i].getY()));
            if (i != points.length - 1) {
                transformedCoord.getA().setValue(transformedCoord.getA().getValue() + ",");
            }
        }
        transformedCoord.getA().setValue(transformedCoord.getA().getValue() + ")");
        transformedCoord.getA().getUfe().setF(transformedCoord.getA().getValue());
        transformedCoord.getA().getUfe().setUnit(MeasureConst.POLYLINE);
        transformedCoord.setIX(shapeGeom.getCoordinateCol().add(transformedCoord) + 1);

        // need to add geom in collection before working with coordinates
        // because in process working with coordinates in list of variables
        // new values are added permanently
        shapeGeom.setIX(shape.getGeoms().add(shapeGeom));
    }

    static void addSpline(Shape shape, PointF[] points) {
        Geom shapeGeom = new Geom();
        shapeGeom.getNoFill().setValue(BOOL.TRUE);
        MoveTo movetoCoord = new MoveTo();
        movetoCoord.getX().setValue(points[0].getX());
        movetoCoord.getY().setValue(points[0].getY());
        movetoCoord.setIX(shapeGeom.getCoordinateCol().add(movetoCoord) + 1);

        SplineStart transformedCoord = new SplineStart();
        transformedCoord.getX().setValue(points[1].getX());
        transformedCoord.getY().setValue(points[1].getY());
        transformedCoord.getA().setValue(0);
        transformedCoord.getB().setValue(0);
        transformedCoord.getC().setValue(3);
        transformedCoord.getD().setValue(3);
        transformedCoord.setIX(shapeGeom.getCoordinateCol().add(transformedCoord) + 1);
        for (int i = 2; i < points.length; i++) {
            SplineKnot knot = new SplineKnot();
            knot.getX().setValue(points[i].getX());
            knot.getY().setValue(points[i].getY());
            knot.getA().setValue(0);
            knot.setIX(shapeGeom.getCoordinateCol().add(knot) + 1);
        }

        // need to add geom in collection before working with coordinates
        // because in process working with coordinates in list of variables
        // new values are added permanently
        shapeGeom.setIX(shape.getGeoms().add(shapeGeom));
    }

    static void addBezier(Shape shape, PointF[] points) {
        Geom shapeGeom = new Geom();
        MoveTo movetoCoord = new MoveTo();
        movetoCoord.getX().setValue(points[0].getX());
        movetoCoord.getY().setValue(points[0].getY());
        movetoCoord.setIX(shapeGeom.getCoordinateCol().add(movetoCoord) + 1);

        RelCubBezTo transformedCoord = new RelCubBezTo();
        transformedCoord.getX().setValue(points[0].getX());
        transformedCoord.getY().setValue(points[0].getY());
        transformedCoord.getA().setValue(points[1].getX());
        transformedCoord.getB().setValue(points[1].getY());
        transformedCoord.getC().setValue(points[2].getX());
        transformedCoord.getD().setValue(points[2].getY());

        transformedCoord.setIX(shapeGeom.getCoordinateCol().add(transformedCoord) + 1);
        // need to add geom in collection before working with coordinates
        // because in process working with coordinates in list of variables
        // new values are added permanently
        shapeGeom.setIX(shape.getGeoms().add(shapeGeom));
    }

    /**
     * Create shape's Geoms by parsing formulas of mastershape.
     */
    static void createShapeControlsF(Shape shape, VariablesKeeper variables) {
        if ((shape.getMasterShape() == null) || shape.getMasterShape().getControls() == null || (shape.getMasterShape().getControls().getCount() == 0)) {
            return;
        }
        if (shape.getControls() != null)
            shape.getControls().clear();
        for (Control masterControl : shape.getMasterShape().getControls()) {
            Control newControl = createShapeControl(masterControl, variables);
            newControl.setID(shape.getControls().add(newControl) + 1);
        }
    }

    private static Control createShapeControl(Control masterControl, VariablesKeeper variables) {
        Control newControl = new Control();
        FormulasParser parser = new FormulasParser(variables);
        newControl.setName(masterControl.getName());
        newControl.getX().setValue(parser.parse(masterControl.getX().getUfe(), masterControl.getX().getValue()));
        newControl.getY().setValue(parser.parse(masterControl.getY().getUfe(), masterControl.getY().getValue()));
        newControl.getXDyn().setValue(parser.parse(masterControl.getXDyn().getUfe(), masterControl.getXDyn().getValue()));
        newControl.getYDyn().setValue(parser.parse(masterControl.getYDyn().getUfe(), masterControl.getYDyn().getValue()));

        newControl.getXCon().setValue(masterControl.getXCon().getValue());
        newControl.getYCon().setValue(masterControl.getYCon().getValue());
        return newControl;
    }

    /**
     * Set shape's position by parsing formulas of mastershape.
     */
    static void setShapePositionF(Shape shape, VariablesKeeper variables) {
        FormulasParser parser = new FormulasParser(variables);
        Shape master = shape.getMasterShape() != null ? shape.getMasterShape() : shape;

        shape.getXForm().getLocPinX().setValue(parser.parse(master.getXForm().getLocPinX().getUfe(),
                master.getXForm().getLocPinX().getValue()));
        shape.getXForm().getLocPinY().setValue(parser.parse(master.getXForm().getLocPinY().getUfe(),
                master.getXForm().getLocPinY().getValue()));
    }

    /**
     * Create shape's XForm by parsing formulas of mastershape.
     */
    static void createShapeXFormF(Shape shape, VariablesKeeper variables) {
        FormulasParser parser = new FormulasParser(variables);
        Shape master = shape.getMasterShape() != null ? shape.getMasterShape() : shape;
        shape.getXForm().getWidth().setValue(parser.parse(master.getXForm().getWidth().getUfe(),
                master.getXForm().getWidth().getValue()));
        shape.getXForm().getPinX().setValue(parser.parse(master.getXForm().getPinX().getUfe(),
                master.getXForm().getPinX().getValue()));
        shape.getXForm().getPinY().setValue(parser.parse(master.getXForm().getPinY().getUfe(),
                master.getXForm().getPinY().getValue()));
        shape.getXForm().getHeight().setValue(parser.parse(master.getXForm().getHeight().getUfe(),
                master.getXForm().getHeight().getValue()));
        variables.addShapeRecords(shape);
        shape.getXForm().getLocPinX().setValue(parser.parse(master.getXForm().getLocPinX().getUfe(),
                master.getXForm().getLocPinX().getValue()));
        shape.getXForm().getLocPinY().setValue(parser.parse(master.getXForm().getLocPinY().getUfe(),
                master.getXForm().getLocPinY().getValue()));
        variables.addShapeRecords(shape);
        shape.getXForm().getAngle().setValue(parser.parse(master.getXForm().getAngle().getUfe(),
                master.getXForm().getAngle().getValue()));

    }

    /**
     * Create shape's XForm by parsing formulas of mastershape.
     */
    static void createShapeTextXFormF(Shape shape, VariablesKeeper variables) {
        FormulasParser parser = new FormulasParser(variables);
        Shape master = shape.getMasterShape() != null ? shape.getMasterShape() : shape;
        if (master.getTextXForm() == null)
            return;
        if (shape.getTextXForm().getTxtPinX().isDefault()) {
            shape.getTextXForm().getTxtPinX().setValue(parser.parse(master.getTextXForm().getTxtPinX().getUfe(), master.getTextXForm().getTxtPinX().getValue()));
        }
        if (shape.getTextXForm().getTxtPinY().isDefault()) {
            shape.getTextXForm().getTxtPinY().setValue(parser.parse(master.getTextXForm().getTxtPinY().getUfe(),
                    master.getTextXForm().getTxtPinY().getValue()));
        }

        FormulasHelper.setInheritedFormulas(shape.getTextXForm());
        if (shape.getTextXForm().getTxtWidth().isDefault()) {
            shape.getTextXForm().getTxtWidth().setValue(parser.parse(master.getTextXForm().getTxtWidth().getUfe(),
                    master.getTextXForm().getTxtWidth().getValue()));
        }
        if (!master.getTextXForm().getTxtHeight().getUfe().getF().equals("TEXTHEIGHT(TheText,TxtWidth)")) {
            shape.getTextXForm().getTxtHeight().setValue(parser.parse(master.getTextXForm().getTxtHeight().getUfe(),
                    master.getTextXForm().getTxtHeight().getValue()));
        }
        variables.addShapeRecords(shape);

        shape.getTextXForm().getTxtLocPinX().setValue(shape.getTextXForm().getTxtWidth().getValue() / 2);
        if (!shape.getTextXForm().getTxtHeight().isDefault()) {
            shape.getTextXForm().getTxtLocPinY().setValue(shape.getTextXForm().getTxtHeight().getValue() / 2);
        }

        variables.addShapeRecords(shape);
        shape.getTextXForm().getTxtAngle().setValue(parser.parse(master.getTextXForm().getTxtAngle().getUfe(),
                master.getTextXForm().getTxtAngle().getValue()));

        FormulasHelper.setEmptyFormulas(shape.getTextXForm().getTxtWidth());
        FormulasHelper.setEmptyFormulas(shape.getTextXForm().getTxtHeight());
    }

    /**
     * Create shape's Connections by parsing formulas of mastershape.
     */
    static void createShapeConnectionsF(Shape shape, VariablesKeeper variables) {
        if (shape.getMasterShape() == null || shape.getMasterShape().getConnections() == null || shape.getMasterShape().getConnections().getCount() == 0) {
            return;
        }
        for (Connection masterConnection : shape.getMasterShape().getConnections()) {
            Connection shapeConnection = createConnection(masterConnection, variables);
            shapeConnection.setIX(shape.getConnections().add(shapeConnection));
        }
    }

    private static Connection createConnection(Connection masterConnection, VariablesKeeper variables) {
        Connection shapeConnection = new Connection();
        FormulasParser parser = new FormulasParser(variables);
        shapeConnection.getDirX().setValue(masterConnection.getDirX().getValue());
        shapeConnection.getDirY().setValue(masterConnection.getDirY().getValue());
        shapeConnection.setID(masterConnection.getID());
        shapeConnection.setName(masterConnection.getName());
        shapeConnection.setNameU(masterConnection.getNameU());
        shapeConnection.getX().setValue(parser.parse(
                masterConnection.getX().getUfe(),
                masterConnection.getX().getValue()));
        shapeConnection.getY().setValue(parser.parse(
                masterConnection.getY().getUfe(),
                masterConnection.getY().getValue()));

        FormulasHelper.setInheritedFormulas(shapeConnection);
        return shapeConnection;
    }

    /**
     * Create shape's Geoms by parsing formulas of mastershape.
     */
    static void createShapeGeomsF(Shape shape, VariablesKeeper variables, boolean isRecalculate) {
        if (shape.getMasterShape() == null || shape.getMasterShape().getGeoms() == null || shape.getMasterShape().getGeoms().getCount() == 0
                || (shape.getGeoms() != null && shape.getGeoms().getCount() == shape.getMasterShape().getGeoms().getCount())) {
            return;
        }
        for (Geom masterGeom : shape.getMasterShape().getGeoms()) {
            if (masterGeom.hasFormula()) {
                Geom shapeGeom = createGeom(shape, masterGeom, variables, isRecalculate);
            } else {
                Geom shapeGeom = createGeom(shape, masterGeom, variables, false);
            }
        }
    }

    static boolean hasMasterFormula(Shape shape) {
        for (Geom masterGeom : shape.getMasterShape().getGeoms()) {
            if (masterGeom.hasFormula()) {
                return true;
            }
        }
        return false;
    }

    private static Geom createGeom(Shape shape, Geom masterGeom, VariablesKeeper variables, boolean isRecalculate) {
        Geom shapeGeom = new Geom();
        FormulasParser parser = new FormulasParser(variables);
        shapeGeom.getNoFill().setValue(masterGeom.getNoFill().getValue());
        shapeGeom.getNoLine().setValue(masterGeom.getNoLine().getValue());
        shapeGeom.getNoShow().setValue(masterGeom.getNoShow().getValue());
        shapeGeom.getNoSnap().setValue(masterGeom.getNoSnap().getValue());
        if (isRecalculate) {
            if (masterGeom.getNoFill().getUfe().getF().length() > 0 && !masterGeom.getNoFill().getUfe().getF().equals(BinConst.INH) && !masterGeom.getNoFill().getUfe().getF().equals(FormulaConst.NO_FORMULA)) {
                double noFill = parser.parse(masterGeom.getNoFill().getUfe(), masterGeom.getNoFill().getValue() == BOOL.TRUE ? 1 : 0);
                shapeGeom.getNoFill().setValue(noFill == 1 ? BOOL.TRUE : BOOL.FALSE);
                if (shapeGeom.getNoFill().getValue() != masterGeom.getNoFill().getValue()) {
                    FormulasHelper.setInheritedFormulas(shapeGeom.getNoFill());
                }
            }

            if (masterGeom.getNoLine().getUfe().getF().length() > 0 && !masterGeom.getNoLine().getUfe().getF().equals(BinConst.INH) && !masterGeom.getNoLine().getUfe().getF().equals(FormulaConst.NO_FORMULA)) {
                double noLine = parser.parse(masterGeom.getNoLine().getUfe(), masterGeom.getNoLine().getValue() == BOOL.TRUE ? 1 : 0);
                shapeGeom.getNoLine().setValue(noLine == 1 ? BOOL.TRUE : BOOL.FALSE);
                if (shapeGeom.getNoLine().getValue() != masterGeom.getNoLine().getValue()) {
                    FormulasHelper.setInheritedFormulas(shapeGeom.getNoLine());
                }
            }

            if (masterGeom.getNoShow().getUfe().getF().length() > 0 && !masterGeom.getNoShow().getUfe().getF().equals(BinConst.INH) && !masterGeom.getNoShow().getUfe().getF().equals(FormulaConst.NO_FORMULA)) {
                double noShow = parser.parse(masterGeom.getNoShow().getUfe(), masterGeom.getNoShow().getValue() == BOOL.TRUE ? 1 : 0);
                shapeGeom.getNoShow().setValue(noShow == 1 ? BOOL.TRUE : BOOL.FALSE);
                if (shapeGeom.getNoShow().getValue() != masterGeom.getNoShow().getValue()) {
                    FormulasHelper.setInheritedFormulas(shapeGeom.getNoShow());
                }
            }

            if (masterGeom.getNoSnap().getUfe().getF().length() > 0 && !masterGeom.getNoSnap().getUfe().getF().equals(BinConst.INH) && !masterGeom.getNoSnap().getUfe().getF().equals(FormulaConst.NO_FORMULA)) {
                double noSnap = parser.parse(masterGeom.getNoSnap().getUfe(), masterGeom.getNoSnap().getValue() == BOOL.TRUE ? 1 : 0);
                shapeGeom.getNoSnap().setValue(noSnap == 1 ? BOOL.TRUE : BOOL.FALSE);
                if (shapeGeom.getNoSnap().getValue() != masterGeom.getNoSnap().getValue()) {
                    FormulasHelper.setInheritedFormulas(shapeGeom.getNoSnap());
                }
            }
        }

        // need to add geom in collection before working with coordinates
        // because in process working with coordinates in list of variables
        // new values are added permanently
        shapeGeom.setIX(shape.getGeoms().add(shapeGeom));

        for (Coordinate masterCoord : masterGeom.getCoordinateCol()) {
            Coordinate newCoord = null;
            variables.addShapeRecords(shape);
            if (masterCoord instanceof MoveTo) {
                newCoord = new MoveTo();
                calculateCoordinateValues(parser, (MoveTo) newCoord, (MoveTo) masterCoord);

                ((MoveTo) newCoord).getX().getUfe().setF(((MoveTo) masterCoord).getX().getUfe().getF());
                ((MoveTo) newCoord).getY().getUfe().setF(((MoveTo) masterCoord).getY().getUfe().getF());
                newCoord.setIX(shapeGeom.getCoordinateCol().add((MoveTo) newCoord) + 1);

            } else if (masterCoord instanceof LineTo) {
                newCoord = new LineTo();
                calculateCoordinateValues(parser, (LineTo) newCoord, (LineTo) masterCoord);
                newCoord.setIX(shapeGeom.getCoordinateCol().add((LineTo) newCoord) + 1);
                ((LineTo) newCoord).getX().getUfe().setF(((LineTo) masterCoord).getX().getUfe().getF());
                ((LineTo) newCoord).getY().getUfe().setF(((LineTo) masterCoord).getY().getUfe().getF());
                if (((LineTo) masterCoord).getX().getUfe().isDefault() || ((LineTo) masterCoord).getX().getUfe().getF().length() == 0) // java 50579
                {
                    if (shape.getMasterShape() != null) {
                        if (shape.getMasterShape().getXForm().getWidth().getUfe().getF().length() > 0) {
                            int index = shape.getMasterShape().getXForm().getWidth().getUfe().getF().indexOf("GUARD");
                            if (index != -1 && MiscUtils.isNumber(shape.getMasterShape().getXForm().getWidth().getUfe().getF().substring(6, shape.getMasterShape().getXForm().getWidth().getUfe().getF().length() - 7))) {
                                ((LineTo) newCoord).getY().setValue(shape.getXForm().getHeight().getValue());
                            }
                        }
                        if (shape.getMasterShape().getXForm().getHeight().getUfe().getF().length() > 0) {
                            int index = shape.getMasterShape().getXForm().getHeight().getUfe().getF().indexOf("GUARD");
                            if (index != -1 && MiscUtils.isNumber(shape.getMasterShape().getXForm().getHeight().getUfe().getF().substring(6, shape.getMasterShape().getXForm().getHeight().getUfe().getF().length() - 7))) {
                                ((LineTo) newCoord).getX().setValue(shape.getXForm().getWidth().getValue());
                            }
                        }
                    }
                }
            } else if (masterCoord instanceof EllipticalArcTo) {
                newCoord = new EllipticalArcTo();
                calculateCoordinateValues(parser, (EllipticalArcTo) newCoord, (EllipticalArcTo) masterCoord);
                newCoord.setIX(shapeGeom.getCoordinateCol().add((EllipticalArcTo) newCoord) + 1);

                ((EllipticalArcTo) newCoord).getX().getUfe().setF(((EllipticalArcTo) masterCoord).getX().getUfe().getF());
                ((EllipticalArcTo) newCoord).getY().getUfe().setF(((EllipticalArcTo) masterCoord).getY().getUfe().getF());
            } else if (masterCoord instanceof ArcTo) {
                newCoord = new ArcTo();
                calculateCoordinateValues(parser, (ArcTo) newCoord, (ArcTo) masterCoord);
                newCoord.setIX(shapeGeom.getCoordinateCol().add((ArcTo) newCoord) + 1);

                ((ArcTo) newCoord).getX().getUfe().setF(((ArcTo) masterCoord).getX().getUfe().getF());
                ((ArcTo) newCoord).getY().getUfe().setF(((ArcTo) masterCoord).getY().getUfe().getF());
            } else if (masterCoord instanceof SplineStart) {
                newCoord = new SplineStart();
                calculateCoordinateValues(parser, (SplineStart) newCoord, (SplineStart) masterCoord);
                newCoord.setIX(shapeGeom.getCoordinateCol().add((SplineStart) newCoord) + 1);

                ((SplineStart) newCoord).getX().getUfe().setF(((SplineStart) masterCoord).getX().getUfe().getF());
                ((SplineStart) newCoord).getY().getUfe().setF(((SplineStart) masterCoord).getY().getUfe().getF());
            } else if (masterCoord instanceof SplineKnot) {
                newCoord = new SplineKnot();
                calculateCoordinateValues(parser, (SplineKnot) newCoord, (SplineKnot) masterCoord);
                newCoord.setIX(shapeGeom.getCoordinateCol().add((SplineKnot) newCoord) + 1);

                ((SplineKnot) newCoord).getX().getUfe().setF(((SplineKnot) masterCoord).getX().getUfe().getF());
                ((SplineKnot) newCoord).getY().getUfe().setF(((SplineKnot) masterCoord).getY().getUfe().getF());
            } else if (masterCoord instanceof Ellipse) {
                newCoord = new Ellipse();
                calculateCoordinateValues(parser, (Ellipse) newCoord, (Ellipse) masterCoord);
                newCoord.setIX(shapeGeom.getCoordinateCol().add((Ellipse) newCoord) + 1);

                ((Ellipse) newCoord).getX().getUfe().setF(((Ellipse) masterCoord).getX().getUfe().getF());
                ((Ellipse) newCoord).getY().getUfe().setF(((Ellipse) masterCoord).getY().getUfe().getF());
            } else if (masterCoord instanceof PolylineTo) {
                newCoord = new PolylineTo();
                calculateCoordinateValues(parser, (PolylineTo) newCoord, (PolylineTo) masterCoord);
                newCoord.setIX(shapeGeom.getCoordinateCol().add((PolylineTo) newCoord) + 1);

                ((PolylineTo) newCoord).getX().getUfe().setF(((PolylineTo) masterCoord).getX().getUfe().getF());
                ((PolylineTo) newCoord).getY().getUfe().setF(((PolylineTo) masterCoord).getY().getUfe().getF());
            } else if (masterCoord instanceof RelMoveTo) {
                newCoord = new RelMoveTo();
                calculateCoordinateValues(parser, (RelMoveTo) newCoord, (RelMoveTo) masterCoord);
                newCoord.setIX(shapeGeom.getCoordinateCol().add((RelMoveTo) newCoord) + 1);

                ((RelMoveTo) newCoord).getX().getUfe().setF(((RelMoveTo) masterCoord).getX().getUfe().getF());
                ((RelMoveTo) newCoord).getY().getUfe().setF(((RelMoveTo) masterCoord).getY().getUfe().getF());
            } else if (masterCoord instanceof RelLineTo) {
                newCoord = new RelLineTo();
                calculateCoordinateValues(parser, (RelLineTo) newCoord, (RelLineTo) masterCoord);
                newCoord.setIX(shapeGeom.getCoordinateCol().add((RelLineTo) newCoord) + 1);

                ((RelLineTo) newCoord).getX().getUfe().setF(((RelLineTo) masterCoord).getX().getUfe().getF());
                ((RelLineTo) newCoord).getY().getUfe().setF(((RelLineTo) masterCoord).getY().getUfe().getF());
            } else if (masterCoord instanceof RelEllipticalArcTo) {
                newCoord = new RelEllipticalArcTo();
                calculateCoordinateValues(parser, (RelEllipticalArcTo) newCoord, (RelEllipticalArcTo) masterCoord);
                newCoord.setIX(shapeGeom.getCoordinateCol().add((RelEllipticalArcTo) newCoord) + 1);

                ((RelEllipticalArcTo) newCoord).getX().getUfe().setF(((RelEllipticalArcTo) masterCoord).getX().getUfe().getF());
                ((RelEllipticalArcTo) newCoord).getY().getUfe().setF(((RelEllipticalArcTo) masterCoord).getY().getUfe().getF());
            } else if (masterCoord instanceof RelCubBezTo) {
                newCoord = new RelCubBezTo();
                calculateCoordinateValues(parser, (RelCubBezTo) newCoord, (RelCubBezTo) masterCoord);
                newCoord.setIX(shapeGeom.getCoordinateCol().add((RelCubBezTo) newCoord) + 1);

                ((RelCubBezTo) newCoord).getX().getUfe().setF(((RelCubBezTo) masterCoord).getX().getUfe().getF());
                ((RelCubBezTo) newCoord).getY().getUfe().setF(((RelCubBezTo) masterCoord).getY().getUfe().getF());
            } else if (masterCoord instanceof RelQuadBezTo) {
                newCoord = new RelQuadBezTo();
                calculateCoordinateValues(parser, (RelQuadBezTo) newCoord, (RelQuadBezTo) masterCoord);
                newCoord.setIX(shapeGeom.getCoordinateCol().add((RelQuadBezTo) newCoord) + 1);

                ((RelQuadBezTo) newCoord).getX().getUfe().setF(((RelQuadBezTo) masterCoord).getX().getUfe().getF());
                ((RelQuadBezTo) newCoord).getY().getUfe().setF(((RelQuadBezTo) masterCoord).getY().getUfe().getF());
            } else if (masterCoord instanceof NURBSTo) {
                newCoord = new NURBSTo();
                calculateCoordinateValues(parser, (NURBSTo) newCoord, (NURBSTo) masterCoord);
                newCoord.setIX(shapeGeom.getCoordinateCol().add((NURBSTo) newCoord) + 1);

                ((NURBSTo) newCoord).getX().getUfe().setF(((NURBSTo) masterCoord).getX().getUfe().getF());
                ((NURBSTo) newCoord).getY().getUfe().setF(((NURBSTo) masterCoord).getY().getUfe().getF());

                ((NURBSTo) newCoord).getE().setUfe(new UnitFormulaErr(MeasureConst.NURBS, ((NURBSTo) masterCoord).getE().getUfe().getF(), ShareConst.Empty));
                ((NURBSTo) newCoord).getE().getUfe().setF(((NURBSTo) masterCoord).getE().getValue());
                ((NURBSTo) newCoord).getE().setValue(((NURBSTo) masterCoord).getE().getValue());
            }

            if (newCoord == null) {
                newCoord = (Coordinate) masterCoord.clone();
                newCoord.setIX(InheriteHelper.addCoordinateByType(shapeGeom, newCoord) + 1);
            }
        }

        variables.addShapeRecords(shape);
        recalculateGeomCoordinatesValues(shape, shapeGeom, variables);

        for (Coordinate coord : shapeGeom.getCoordinateCol()) {
            if (coord instanceof NURBSTo) {
                continue;
            }
            FormulasHelper.setInheritedFormulas(coord);
        }
        return shapeGeom;
    }

    static void recalculateGeomConnector(Shape shape, Geom geom) {
        MoveTo m = null;
        LineTo l = null;
        for (Coordinate coordinate : geom.getCoordinateCol()) {
            if (coordinate instanceof MoveTo) {
                m = (MoveTo) coordinate;
            } else if (coordinate instanceof LineTo) {
                l = (LineTo) coordinate;
                if (m != null && l != null) {
                    if (m.getX().getValue() == 0 && m.getY().getValue() == l.getY().getValue()) {
                        l.getX().setValue(shape.getXForm().getWidth().getValue());
                    } else if (m.getY().getValue() == 0 && m.getX().getValue() == l.getX().getValue()) {
                        l.getY().setValue(shape.getXForm().getHeight().getValue());
                    }
                }
            }
        }
    }

    static void recalculateGeomCoordinatesValues(Shape shape, Geom geom, VariablesKeeper variables) {
        FormulasParser parser = new FormulasParser(variables);
        calculateGeomCell(parser, geom);

        for (Coordinate coordinate : geom.getCoordinateCol()) {
            variables.addShapeRecords(shape);
            if (coordinate instanceof MoveTo)
                calculateCoordinateValues(parser, (MoveTo) coordinate, (MoveTo) coordinate);
            else if (coordinate instanceof LineTo)
                calculateCoordinateValues(parser, (LineTo) coordinate, (LineTo) coordinate);
            else if (coordinate instanceof EllipticalArcTo)
                calculateCoordinateValues(parser, (EllipticalArcTo) coordinate, (EllipticalArcTo) coordinate);
            else if (coordinate instanceof ArcTo)
                calculateCoordinateValues(parser, (ArcTo) coordinate, (ArcTo) coordinate);
            else if (coordinate instanceof SplineStart)
                calculateCoordinateValues(parser, (SplineStart) coordinate, (SplineStart) coordinate);
            else if (coordinate instanceof SplineKnot)
                calculateCoordinateValues(parser, (SplineKnot) coordinate, (SplineKnot) coordinate);
            else if (coordinate instanceof Ellipse)
                calculateCoordinateValues(parser, (Ellipse) coordinate, (Ellipse) coordinate);
            else if (coordinate instanceof PolylineTo)
                calculateCoordinateValues(parser, (PolylineTo) coordinate, (PolylineTo) coordinate);
            else if (coordinate instanceof RelMoveTo)
                calculateCoordinateValues(parser, (RelMoveTo) coordinate, (RelMoveTo) coordinate);
            else if (coordinate instanceof RelLineTo)
                calculateCoordinateValues(parser, (RelLineTo) coordinate, (RelLineTo) coordinate);
            else if (coordinate instanceof RelEllipticalArcTo)
                calculateCoordinateValues(parser, (RelEllipticalArcTo) coordinate, (RelEllipticalArcTo) coordinate);
            else if (coordinate instanceof RelCubBezTo)
                calculateCoordinateValues(parser, (RelCubBezTo) coordinate, (RelCubBezTo) coordinate);
            else if (coordinate instanceof RelQuadBezTo)
                calculateCoordinateValues(parser, (RelQuadBezTo) coordinate, (RelQuadBezTo) coordinate);
            variables.update();
        }
    }

    static float[] calculateMinMaxXY(Geom geom) {
        float[] result = new float[4];
        if (geom.getCoordinateCol().getLineToCol().size() > 1) {
            for (LineTo lt : geom.getCoordinateCol().getLineToCol()) {
                if (lt.getX().getValue() > result[0])
                    result[0] = (float) lt.getX().getValue();
                if (lt.getX().getValue() < result[1])
                    result[1] = (float) lt.getX().getValue();

                if (lt.getY().getValue() > result[2])
                    result[2] = (float) lt.getY().getValue();
                if (lt.getY().getValue() < result[3])
                    result[3] = (float) lt.getY().getValue();
            }
        }
        return result;
    }

    static PointF[] calculateMaxCell(Geom geom) {
        PointF[] result = new PointF[2];
        if (geom.getCoordinateCol().getLineToCol().size() > 1) {
            for (LineTo lt : geom.getCoordinateCol().getLineToCol()) {
                if (lt.getX().getValue() < 0) {
                    if (Math.abs(lt.getX().getValue()) > Math.abs(result[0].getX()))
                        result[0].setX((float) lt.getX().getValue());
                } else {
                    if (Math.abs(lt.getX().getValue()) > Math.abs(result[1].getX()))
                        result[1].setX((float) lt.getX().getValue());
                }
                if (lt.getY().getValue() < 0) {
                    if (Math.abs(lt.getY().getValue()) > Math.abs(result[0].getY()))
                        result[0].setY((float) lt.getY().getValue());
                } else {
                    if (Math.abs(lt.getY().getValue()) > Math.abs(result[1].getY()))
                        result[1].setY((float) lt.getY().getValue());
                }
            }
        }
        return result;
    }

    // region Calculating coordinate values

    private static void calculateGeomCell(FormulasParser parser, Geom geom) {
        geom.getNoFill().setValue(parser.parse(geom.getNoFill().getUfe(), geom.getNoFill().getValue() == BOOL.TRUE ? 1 : 0) == 1 ? BOOL.TRUE : BOOL.FALSE);
        geom.getNoLine().setValue(parser.parse(geom.getNoLine().getUfe(), geom.getNoLine().getValue() == BOOL.TRUE ? 1 : 0) == 1 ? BOOL.TRUE : BOOL.FALSE);
        geom.getNoShow().setValue(parser.parse(geom.getNoShow().getUfe(), geom.getNoShow().getValue() == BOOL.TRUE ? 1 : 0) == 1 ? BOOL.TRUE : BOOL.FALSE);
    }

    private static void calculateCoordinateValues(FormulasParser parser,
                                                   MoveTo coord, MoveTo masterCoord) {
        if (masterCoord == null) {
            masterCoord = coord;
        }
        coord.getX().setValue(parser.parse(masterCoord.getX().getUfe(), masterCoord.getX().getValue()));
        coord.getY().setValue(parser.parse(masterCoord.getY().getUfe(), masterCoord.getY().getValue()));
    }


    static void calculateCoordinateValues(FormulasParser parser,
                                                 LineTo coord, LineTo masterCoord) {
        if (masterCoord == null) {
            masterCoord = coord;
        }
        coord.getX().setValue(parser.parse(masterCoord.getX().getUfe(), masterCoord.getX().getValue()));
        coord.getY().setValue(parser.parse(masterCoord.getY().getUfe(), masterCoord.getY().getValue()));
    }


    private static void calculateCoordinateValues(FormulasParser parser,
                                                   EllipticalArcTo coord, EllipticalArcTo masterCoord) {
        if (masterCoord == null) {
            masterCoord = coord;
        }
        coord.getX().setValue(parser.parse(masterCoord.getX().getUfe(), masterCoord.getX().getValue()));
        coord.getY().setValue(parser.parse(masterCoord.getY().getUfe(), masterCoord.getY().getValue()));
        coord.getA().setValue(parser.parse(masterCoord.getA().getUfe(), masterCoord.getA().getValue()));
        coord.getB().setValue(parser.parse(masterCoord.getB().getUfe(), masterCoord.getB().getValue()));
        coord.getC().setValue(parser.parse(masterCoord.getC().getUfe(), masterCoord.getC().getValue()));
        coord.getD().setValue(parser.parse(masterCoord.getD().getUfe(), masterCoord.getD().getValue()));
    }

    private static void calculateCoordinateValues(FormulasParser parser,
                                                   ArcTo coord, ArcTo masterCoord) {
        if (masterCoord == null) {
            masterCoord = coord;
        }
        coord.getX().setValue(parser.parse(masterCoord.getX().getUfe(), masterCoord.getX().getValue()));
        coord.getY().setValue(parser.parse(masterCoord.getY().getUfe(), masterCoord.getY().getValue()));
        coord.getA().setValue(parser.parse(masterCoord.getA().getUfe(), masterCoord.getA().getValue()));
    }

    private static void calculateCoordinateValues(FormulasParser parser,
                                                   SplineStart coord, SplineStart masterCoord) {
        if (masterCoord == null) {
            masterCoord = coord;
        }
        coord.getX().setValue(parser.parse(masterCoord.getX().getUfe(), masterCoord.getX().getValue()));
        coord.getY().setValue(parser.parse(masterCoord.getY().getUfe(), masterCoord.getY().getValue()));
        coord.getA().setValue(parser.parse(masterCoord.getA().getUfe(), masterCoord.getA().getValue()));
        coord.getB().setValue(parser.parse(masterCoord.getB().getUfe(), masterCoord.getB().getValue()));
        coord.getC().setValue(parser.parse(masterCoord.getC().getUfe(), masterCoord.getC().getValue()));
        coord.getD().setValue(masterCoord.getD().getValue());
    }

    private static void calculateCoordinateValues(FormulasParser parser,
                                                   SplineKnot coord, SplineKnot masterCoord) {
        if (masterCoord == null) {
            masterCoord = coord;
        }
        coord.getX().setValue(parser.parse(masterCoord.getX().getUfe(), masterCoord.getX().getValue()));
        coord.getY().setValue(parser.parse(masterCoord.getY().getUfe(), masterCoord.getY().getValue()));
        coord.getA().setValue(parser.parse(masterCoord.getA().getUfe(), masterCoord.getA().getValue()));
    }

    private static void calculateCoordinateValues(FormulasParser parser,
                                                   Ellipse coord, Ellipse masterCoord) {
        if (masterCoord == null) {
            masterCoord = coord;
        }
        coord.getX().setValue(parser.parse(masterCoord.getX().getUfe(), masterCoord.getX().getValue()));
        coord.getY().setValue(parser.parse(masterCoord.getY().getUfe(), masterCoord.getY().getValue()));
        coord.getA().setValue(parser.parse(masterCoord.getA().getUfe(), masterCoord.getA().getValue()));
        coord.getB().setValue(parser.parse(masterCoord.getB().getUfe(), masterCoord.getB().getValue()));
        coord.getC().setValue(parser.parse(masterCoord.getC().getUfe(), masterCoord.getC().getValue()));
        coord.getD().setValue(parser.parse(masterCoord.getD().getUfe(), masterCoord.getD().getValue()));
    }

    private static void calculateCoordinateValues(FormulasParser parser,
                                                   PolylineTo coord, PolylineTo masterCoord) {
        if (masterCoord == null) {
            masterCoord = coord;
        }
        coord.getX().setValue(parser.parse(masterCoord.getX().getUfe(), masterCoord.getX().getValue()));
        coord.getY().setValue(parser.parse(masterCoord.getY().getUfe(), masterCoord.getY().getValue()));
        coord.getA().setValue(masterCoord.getA().getValue());
    }

    private static void calculateCoordinateValues(FormulasParser parser,
                                                   RelMoveTo coord, RelMoveTo masterCoord) {
        if (masterCoord == null) {
            masterCoord = coord;
        }
        coord.getX().setValue(parser.parse(masterCoord.getX().getUfe(), masterCoord.getX().getValue()));
        coord.getY().setValue(parser.parse(masterCoord.getY().getUfe(), masterCoord.getY().getValue()));
    }

    private static void calculateCoordinateValues(FormulasParser parser,
                                                   RelLineTo coord, RelLineTo masterCoord) {
        if (masterCoord == null) {
            masterCoord = coord;
        }
        coord.getX().setValue(parser.parse(masterCoord.getX().getUfe(), masterCoord.getX().getValue()));
        coord.getY().setValue(parser.parse(masterCoord.getY().getUfe(), masterCoord.getY().getValue()));
    }

    private static void calculateCoordinateValues(FormulasParser parser,
                                                   RelEllipticalArcTo coord, RelEllipticalArcTo masterCoord) {
        if (masterCoord == null) {
            masterCoord = coord;
        }
        coord.getX().setValue(parser.parse(masterCoord.getX().getUfe(), masterCoord.getX().getValue()));
        coord.getY().setValue(parser.parse(masterCoord.getY().getUfe(), masterCoord.getY().getValue()));
        coord.getA().setValue(parser.parse(masterCoord.getA().getUfe(), masterCoord.getA().getValue()));
        coord.getB().setValue(parser.parse(masterCoord.getB().getUfe(), masterCoord.getB().getValue()));
        coord.getC().setValue(parser.parse(masterCoord.getC().getUfe(), masterCoord.getC().getValue()));
        coord.getD().setValue(parser.parse(masterCoord.getD().getUfe(), masterCoord.getD().getValue()));
    }

    private static void calculateCoordinateValues(FormulasParser parser,
                                                   RelCubBezTo coord, RelCubBezTo masterCoord) {
        if (masterCoord == null) {
            masterCoord = coord;
        }
        coord.getX().setValue(parser.parse(masterCoord.getX().getUfe(), masterCoord.getX().getValue()));
        coord.getY().setValue(parser.parse(masterCoord.getY().getUfe(), masterCoord.getY().getValue()));
        coord.getA().setValue(parser.parse(masterCoord.getA().getUfe(), masterCoord.getA().getValue()));
        coord.getB().setValue(parser.parse(masterCoord.getB().getUfe(), masterCoord.getB().getValue()));
        coord.getC().setValue(parser.parse(masterCoord.getC().getUfe(), masterCoord.getC().getValue()));
        coord.getD().setValue(parser.parse(masterCoord.getD().getUfe(), masterCoord.getD().getValue()));
    }

    private static void calculateCoordinateValues(FormulasParser parser,
                                                   RelQuadBezTo coord, RelQuadBezTo masterCoord) {
        if (masterCoord == null) {
            masterCoord = coord;
        }
        coord.getX().setValue(parser.parse(masterCoord.getX().getUfe(), masterCoord.getX().getValue()));
        coord.getY().setValue(parser.parse(masterCoord.getY().getUfe(), masterCoord.getY().getValue()));
        coord.getA().setValue(parser.parse(masterCoord.getA().getUfe(), masterCoord.getA().getValue()));
        coord.getB().setValue(parser.parse(masterCoord.getB().getUfe(), masterCoord.getB().getValue()));
    }

    private static void calculateCoordinateValues(FormulasParser parser,
                                                   NURBSTo coord, NURBSTo masterCoord) {
        if (masterCoord == null) {
            masterCoord = coord;
        }
        coord.getX().setValue(parser.parse(masterCoord.getX().getUfe(), masterCoord.getX().getValue()));
        coord.getY().setValue(parser.parse(masterCoord.getY().getUfe(), masterCoord.getY().getValue()));
        coord.getA().setValue(parser.parse(masterCoord.getA().getUfe(), masterCoord.getA().getValue()));
        coord.getB().setValue(parser.parse(masterCoord.getB().getUfe(), masterCoord.getB().getValue()));
        coord.getC().setValue(parser.parse(masterCoord.getC().getUfe(), masterCoord.getC().getValue()));
        coord.getD().setValue(parser.parse(masterCoord.getD().getUfe(), masterCoord.getD().getValue()));
    }

    // endregion Calculating coordinate values

}
