package org.aspose.diagram;

/**
 * Provide functionality to connect 2 shapes via connector.
 */
class ConnectorsHelper {


    /**
     * Creates a straight connector.
     *
     * @param connector the shape that will act as a connector
     */
    static void createStraightConnector(Shape connector) {
        connector.getGeoms().clear();

        Geom shapeGeom = new Geom();

        shapeGeom.setIX(connector.getGeoms().add(shapeGeom));

        MoveTo moveTo = new MoveTo();

        moveTo.getX().setValue(0);

        moveTo.getY().setValue(0);

        moveTo.setIX(connector.getGeoms().get(0).getCoordinateCol().add(moveTo) + 1);

        LineTo lineTo = new LineTo();

        lineTo.getX().setValue(
                connector.getXForm1D().getEndX().getValue() - connector.getXForm1D().getBeginX().getValue());

        lineTo.getY().setValue(
                connector.getXForm1D().getEndY().getValue() - connector.getXForm1D().getBeginY().getValue());

        lineTo.setIX(connector.getGeoms().get(0).getCoordinateCol().add(lineTo) + 1);


        connector.getXForm().getWidth().setValue(lineTo.getX().getValue());

        connector.getXForm().getHeight().setValue(lineTo.getY().getValue());

        connector.getXForm().getLocPinX().setValue(lineTo.getX().getValue() / 2);

        if (connector.getMasterShape() != null && connector.getMasterShape().getGeoms() != null) {
            for (int i = 2; i < connector.getMasterShape().getGeoms().get(0).getCoordinateCol().getCount(); i++) {
                LineTo lt = new LineTo();

                lt.setDel(BOOL.TRUE);

                lt.setIX(connector.getGeoms().get(0).getCoordinateCol().add(lt) + 1);
            }
        }
    }

    /**
     * Creates a right‑angle connector.
     *
     * @param connector the shape that will act as a connector
     */
    static void createRightAngleConnector(Shape connector) {
        connector.getGeoms().clear();

        Geom shapeGeom = new Geom();
        shapeGeom.setIX(connector.getGeoms().add(shapeGeom));

        MoveTo moveTo = new MoveTo();
        moveTo.getX().setValue(0);
        moveTo.getY().setValue(0);
        moveTo.setIX(connector.getGeoms().get(0).getCoordinateCol().add(moveTo) + 1);

        LineTo lineTo1 = new LineTo();

        lineTo1.getX().setValue(connector.getTextXForm().getTxtPinX().getValue());

        lineTo1.getY().setValue(-connector.getXForm().getLocPinX().getValue() / 10);
        lineTo1.setIX(connector.getGeoms().get(0).getCoordinateCol().add(lineTo1) + 1);

        LineTo lineTo2 = new LineTo();

        lineTo2.getX().setValue(connector.getTextXForm().getTxtPinX().getValue());

        lineTo2.getY().setValue(connector.getXForm().getHeight().getValue());
        lineTo2.setIX(connector.getGeoms().get(0).getCoordinateCol().add(lineTo2) + 1);

        LineTo lineTo3 = new LineTo();

        lineTo3.getX().setValue(connector.getXForm().getWidth().getValue());

        lineTo3.getY().setValue(connector.getXForm().getHeight().getValue());
        lineTo3.setIX(connector.getGeoms().get(0).getCoordinateCol().add(lineTo3) + 1);
    }

    /**
     * Creates a curved lines connector.
     *
     * @param connector the shape that will act as a connector
     */
    static void createCurvedLinesConnector(Shape connector) {
        connector.getGeoms().clear();

        Geom shapeGeom = new Geom();
        shapeGeom.setIX(connector.getGeoms().add(shapeGeom));

        MoveTo moveTo = new MoveTo();
        moveTo.getX().setValue(0);
        moveTo.getY().setValue(0);
        moveTo.setIX(connector.getGeoms().get(0).getCoordinateCol().add(moveTo) + 1);

        NURBSTo nurbsTo = new NURBSTo();

        nurbsTo.getX().setValue(connector.getXForm().getWidth().getValue());

        nurbsTo.getY().setValue(connector.getXForm().getHeight().getValue());

        nurbsTo.getA().setValue(0);

        nurbsTo.getB().setValue(1);

        nurbsTo.getC().setValue(0);

        nurbsTo.getD().setValue(1);
        double lastknot = nurbsTo.getX().getValue() * 0.65;

        nurbsTo.getE().setValue(
                "NURBS(" + MiscUtils.doubleToString(lastknot) + ",3,0,1," + "0.5,0,0,1," + "0.5," + MiscUtils.doubleToString(nurbsTo.getY().getValue())
                        + ",0,1)");

        nurbsTo.getE().getUfe().setUnit(MeasureConst.NURBS);

        nurbsTo.getE().getUfe().setF(nurbsTo.getE().getValue());

        nurbsTo.setIX(connector.getGeoms().get(0).getCoordinateCol().add(nurbsTo) + 1);

        if (connector.getMasterShape() != null && connector.getMasterShape().getGeoms().getCount() > 0) {
            for (int i = 2; i < connector.getMasterShape().getGeoms().get(0).getCoordinateCol().getCount(); i++) {
                Coordinate co = (Coordinate) connector.getMasterShape().getGeoms().get(0).getCoordinateCol().get(i).clone();
                co.setDel(BOOL.TRUE);
                connector.getGeoms().get(0).getCoordinateCol().add(co);
            }
        }
    }

    /**
     * Determines whether two double values are equal within a small tolerance.
     *
     * @param d1 first double
     * @param d2 second double
     * @return true if the absolute difference is less than 0.000001
     */
    static boolean doubleEqule(double d1, double d2) {
        return Math.abs(d1 - d2) < 0.000001;
    }

}
