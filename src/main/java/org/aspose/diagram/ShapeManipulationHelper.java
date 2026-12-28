package org.aspose.diagram;

import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

class ShapeManipulationHelper {
    private Shape mShape;

    private ShapeManipulationHelper() {
    }

    ShapeManipulationHelper(Shape shape) {
        this.mShape = shape;
    }


    static void addRangeShape(double width, double height, Shape shape) {
        Geom geom = new Geom();
        MoveTo moveTo = new MoveTo(geom.getNode());
        moveTo.getX().setValue(0);
        moveTo.getY().setValue(0);

        LineTo ltTop = new LineTo(geom.getNode());
        ltTop.getX().setValue(width);
        ltTop.getY().setValue(0);

        LineTo ltRight = new LineTo(geom.getNode());
        ltRight.getX().setValue(width);
        ltRight.getY().setValue(height);

        LineTo ltBotom = new LineTo(geom.getNode());
        ltBotom.getX().setValue(0);
        ltBotom.getY().setValue(height);

        LineTo ltLeft = new LineTo(geom.getNode());
        ltLeft.getX().setValue(0);
        ltLeft.getY().setValue(0);

        geom.getCoordinateCol().add(moveTo);
        geom.getCoordinateCol().add(ltTop);
        geom.getCoordinateCol().add(ltRight);
        geom.getCoordinateCol().add(ltBotom);
        geom.getCoordinateCol().add(ltLeft);

        shape.getGeoms().add(geom);
    }

    void recalculateConnections(Shape shape, VariablesKeeper variables) {
        FormulasParser parser = new FormulasParser(variables);
        if ((shape.getConnections() == null || shape.getConnections().size() == 0)
                && shape.getMasterShape() != null && shape.getMasterShape().getConnections() != null
                && shape.getMasterShape().getConnections().size() > 0) {
            for (Connection co : shape.getMasterShape().getConnections()) {
                Connection newCo = new Connection(shape.getNode());
                if (!co.getX().getUfe().isDefault()) {
                    newCo.getX().setValue(parser.parse(co.getX().getUfe(), co.getX().getValue()));
                    if (newCo.getX().getValue() != co.getX().getValue()) {
                        FormulasHelper.setInheritedFormulas(newCo.getX());
                    }
                }
                if (!co.getY().getUfe().isDefault()) {
                    newCo.getY().setValue(parser.parse(co.getY().getUfe(), co.getY().getValue()));
                    if (newCo.getY().getValue() != co.getY().getValue()) {
                        FormulasHelper.setInheritedFormulas(newCo.getY());
                    }
                }
                shape.getConnections().add(newCo);
            }
        }
        Connection masterC = null;
        if (shape.getConnections() != null) {
            for (Connection c : shape.getConnections()) {
                if (shape.getMasterShape() != null && shape.getMasterShape().getConnections() != null) {
                    masterC = shape.getMasterShape().getConnections().getConnection(c.getIX());
                }
                if (!c.getX().getUfe().isDefault()) {
                    c.getX().setValue(parser.parse(c.getX().getUfe(), c.getX().getValue()));
                } else if (FormulaConst.INH.equals(c.getY().getUfe().getF()) && shape.getMasterShape() != null) {
                    if (masterC != null) {
                        c.getX().setValue(parser.parse(masterC.getX().getUfe(), c.getX().getValue()));
                    }
                }

                if (!c.getY().getUfe().isDefault()) {
                    c.getY().setValue(parser.parse(c.getY().getUfe(), c.getY().getValue()));
                } else if (FormulaConst.INH.equals(c.getY().getUfe().getF()) && shape.getMasterShape() != null) {
                    if (masterC != null) {
                        c.getY().setValue(parser.parse(masterC.getY().getUfe(), c.getY().getValue()));
                    }
                }
            }
        }
    }

    void recalculateUsers(Shape shape, VariablesKeeper variables) {
        FormulasParser parser = new FormulasParser(variables);
        if (shape.getMasterShape() != null && (shape.getUsers() == null || shape.getUsers().size() == 0)) {
            if (shape.getMasterShape().getUsers() != null) {
                for (User user : shape.getMasterShape().getUsers()) {
                    if (!user.getValue().getUfev().isDefault() && MiscUtils.isNumber(user.getValue().getVal())
                            && user.getValue().getUfev().getUnit() != MeasureConst.COLOR) {
                        user.getValue().setVal(
                                MiscUtils.doubleToString(parser.parse(user.getValue().getUfev(),
                                        MiscUtils.parseDouble(user.getValue().getVal()))));
                        FormulasHelper.setInheritedFormulas(user.getValue());
                    }
                }
            }
        } else {
            if (shape.getUsers() != null) {
                for (User user : shape.getUsers()) {
                    if (!user.getValue().getUfev().isDefault()) {
                        if (MiscUtils.isNumber(user.getValue().getVal())) {
                            if (user.getValue().getUfev().getF().equals("Inh") && shape.getMasterShape() != null) {
                                User mUser = shape.getMasterShape().getUsers().getUserByName(user.getName());
                                if (mUser != null) {
                                    user.getValue().setVal(MiscUtils.doubleToString(parser.parse(mUser.getValue().getUfev(),
                                            MiscUtils.parseDouble(user.getValue().getVal()))));
                                }
                            } else {
                                user.getValue().setVal(MiscUtils.doubleToString(parser.parse(user.getValue().getUfev(),
                                        MiscUtils.parseDouble(user.getValue().getVal()))));
                            }
                        } else {
                            if (user.getValue().getUfev().getF().equals("Inh")) {
                                // already updated before
                                continue;
                            }
                            String str = parser.parseString(shape, user.getValue().getUfev());
                            if (str.length() > 0) {
                                user.getValue().setVal(str);
                            } else {
                                user.getValue().setVal(MiscUtils.doubleToString(parser.parse(user.getValue().getUfev(), 0)));
                            }
                        }
                    } else {
                        if (user.getValue().getUfev().getF().equals("Inh") && shape.getMasterShape() != null) {
                            User mUser = shape.getMasterShape().getUsers().getUserByName(user.getName());
                            if (mUser != null) {
                                user.getValue().setVal(MiscUtils.doubleToString(parser.parse(mUser.getValue().getUfev(),
                                        MiscUtils.parseDouble(user.getValue().getVal()))));
                            }
                        }
                    }
                }
            }
        }
        variables.update();
    }

    void recalculateControls(Shape shape, VariablesKeeper variables) {
        FormulasParser parser = new FormulasParser(variables);

        if ((shape.getControls() == null || shape.getControls().size() == 0)
                && shape.getMasterShape() != null && shape.getMasterShape().getControls() != null
                && shape.getMasterShape().getControls().size() > 0) {
            for (Control co : shape.getMasterShape().getControls()) {
                Control newCo = new Control(shape.getNode());
                if (!co.getX().getUfe().isDefault()) {
                    newCo.getX().setValue(parser.parse(co.getX().getUfe(), co.getX().getValue()));
                    if (newCo.getX().getValue() != co.getX().getValue()) {
                        FormulasHelper.setInheritedFormulas(newCo.getX());
                    }
                }
                if (!co.getY().getUfe().isDefault()) {
                    newCo.getY().setValue(parser.parse(co.getY().getUfe(), co.getY().getValue()));
                    if (newCo.getY().getValue() != co.getY().getValue()) {
                        FormulasHelper.setInheritedFormulas(newCo.getY());
                    }
                }
                if (!co.getXDyn().getUfe().isDefault()) {
                    newCo.getXDyn().setValue(parser.parse(co.getXDyn().getUfe(), co.getXDyn().getValue()));
                    if (newCo.getXDyn().getValue() != co.getXDyn().getValue()) {
                        FormulasHelper.setInheritedFormulas(newCo.getXDyn());
                    }
                }
                if (!co.getYDyn().getUfe().isDefault()) {
                    newCo.getYDyn().setValue(parser.parse(co.getYDyn().getUfe(), co.getYDyn().getValue()));
                    if (newCo.getYDyn().getValue() != co.getYDyn().getValue()) {
                        FormulasHelper.setInheritedFormulas(newCo.getYDyn());
                    }
                }
                if (!co.getXCon().getUfe().isDefault()) {
                    newCo.getXCon().setValue((int)parser.parse(co.getXCon().getUfe(), co.getXCon().getValue()));
                    if (newCo.getXCon().getValue() != co.getXCon().getValue()) {
                        FormulasHelper.setInheritedFormulas(newCo.getXCon());
                    }
                }
                if (!co.getYCon().getUfe().isDefault()) {
                    newCo.getYCon().setValue((int) parser.parse(co.getYCon().getUfe(), co.getYCon().getValue()));
                    if (newCo.getYCon().getValue() != co.getYCon().getValue()) {
                        FormulasHelper.setInheritedFormulas(newCo.getYCon());
                    }
                }
                shape.getControls().add(newCo);
            }
        }
        if (shape.getControls() != null) {
            for (Control ctrl : shape.getControls()) {
                if (!ctrl.getX().getUfe().isDefault()) {
                    ctrl.getX().setValue(parser.parse(ctrl.getX().getUfe(), ctrl.getX().getValue()));
                }
                if (!ctrl.getY().getUfe().isDefault()) {
                    ctrl.getY().setValue(parser.parse(ctrl.getY().getUfe(), ctrl.getY().getValue()));
                }
                if (!ctrl.getXDyn().getUfe().isDefault()) {
                    ctrl.getXDyn().setValue(parser.parse(ctrl.getXDyn().getUfe(), ctrl.getXDyn().getValue()));
                }
                if (!ctrl.getYDyn().getUfe().isDefault()) {
                    ctrl.getYDyn().setValue(parser.parse(ctrl.getYDyn().getUfe(), ctrl.getYDyn().getValue()));
                }
            }
        }
        variables.update();
    }

    void recalculateGeomCoordinates(Shape shape, VariablesKeeper variables) {
        if (this.mShape.getMasterShape() != null) {
            if (GeomsHelper.hasMasterFormula(shape)
                    && !(shape.getType() == TypeValue.GROUP && shape.getMaster() != null
                    && shape.getMaster().getShapes().size() > 1)) {
                if (shape.getGeoms() != null) {
                    shape.getGeoms().clear();
                }
                GeomsHelper.createShapeGeomsF(shape, variables, true);
            } else {
                if (shape.isOneD() && shape.isConnector()) {
                    for (Geom itemGeom : shape.getGeoms()) {
                        GeomsHelper.recalculateGeomConnector(shape, itemGeom);
                    }
                }
            }
        } else {
            if (shape.getGeoms() != null) {
                for (Geom itemGeom : shape.getGeoms()) {
                    variables.addShapeRecords(shape);
                    GeomsHelper.recalculateGeomCoordinatesValues(shape, itemGeom, variables);
                }
            }
        }
        variables.addShapeRecords(this.mShape);
        if (shape.getShapes() != null) {
            for (Shape childShape : shape.getShapes()) {
                variables.addShapeRecords(childShape);
                
                variables.addShapeRecords(childShape);
                this.recalculateGeomCoordinates(childShape, variables);
            }
        }
    }

    ShapeCollection getParentCollection() {
        ShapeCollection.ShapeCollectionNode shapeCollectionNode = (ShapeCollection.ShapeCollectionNode) this.mShape.getNode()
                .getParent();
        return (ShapeCollection) shapeCollectionNode.getObj();
    }

    long[] connectedShapes(int flag, String categoryFilter) {
        if (this.mShape.isOneD()) {
            Except.diagramException(Resource.getString("1dshapeerr"));
        }
        Page parentPage = this.getParentPage();
        if (parentPage != null) {
            return this.getConnectedIds(parentPage, flag, categoryFilter);
        } else {
            return null;
        }
    }

    long[] gluedShapes(int flag, String categoryFilter, Shape otherShape) {
        Page parentPage = this.getParentPage();
        if (parentPage != null) {
            return this.getGluedIds(parentPage, flag, categoryFilter, otherShape);
        } else {
            return null;
        }
    }

    long[] dependsOnShapes(Shape shape) {
        Page parentPage = this.getParentPage();
        if (parentPage != null) {
            return this.getDependsOnIds(parentPage, shape);
        } else {
            return null;
        }
    }

    RelationShapeCollection getRelationMap(Shape shape) {
        String formula = shape.getLayout().getRelationships().getUfe().getF();
        RelationShapeCollection rss = new RelationShapeCollection();
        RelationShape rs = new RelationShape();
        int flag = RelationFlag.UNDEFINED;
        int index = formula.indexOf("DEPENDSON");
        Page parentPage = shape.getPage();
        if (parentPage == null) {
            return null;
        }

        if (index != -1) {
            String[] list = formula.split("DEPENDSON");
            for (String str : list) {
                if (str.indexOf('.') != -1) {
                    String[] numList = str.split(",");
                    for (String num : numList) {
                        String number = num.replace("(", "").trim();
                        if (MiscUtils.isNumber(number)) {
                            flag = PalFormatter.parseInt(number);
                        } else {
                            int numIndex = number.indexOf("Sheet.");
                            int markIndex = number.indexOf("!");
                            if (numIndex != -1 && markIndex != -1) {
                                String s = number.substring(numIndex + 6, numIndex + markIndex);
                                if (MiscUtils.isNumber(s)) {
                                    int id = PalFormatter.parseInt(s);
                                    rs.setShape(parentPage.getShapes().getShape(id));
                                    rs.setFlag(flag);
                                    rss.add(rs);
                                    rs = new RelationShape();
                                }
                            } else if (markIndex != -1) {
                                String name = number.substring(0, markIndex).trim();
                                Shape sh = parentPage.getShapes().getShapeIncludingChild(name);
                                if (sh != null) {
                                    rs.setShape(sh);
                                    rs.setFlag(flag);
                                    rss.add(rs);
                                    rs = new RelationShape();
                                }
                            }
                        }
                    }
                } else if (str.indexOf('!') != -1) {
                    String[] numList = str.split(",");
                    for (String num : numList) {
                        String number = num.replace("(", "").trim();
                        if (MiscUtils.isNumber(number)) {
                            flag = PalFormatter.parseInt(number);
                        } else {
                            int markIndex = number.indexOf("!");
                            if (markIndex != -1) {
                                String s = number.substring(0, markIndex);
                                rs.setShape(parentPage.getShapes().getShape(s));
                                rs.setFlag(flag);
                                rss.add(rs);
                                rs = new RelationShape();
                            }
                        }
                    }
                } else {
                    continue;
                }
            }
            return rss;
        } else {
            return null;
        }
    }

    int getRelationFlag(Shape sh, Shape shape) {
        String formula = sh.getLayout().getRelationships().getUfe().getF();
        int flag = RelationFlag.UNDEFINED;
        if (shape == null) {
            return flag;
        }
        int index = formula.indexOf("DEPENDSON");
        if (index != -1) {
            String[] list = formula.split("DEPENDSON");
            for (String str : list) {
                if (str.indexOf('.') != -1) {
                    String[] numList = str.split(",");
                    for (String num : numList) {
                        String number = num.replace("(", "").trim();
                        if (MiscUtils.isNumber(number)) {
                            flag = PalFormatter.parseInt(number);
                        } else {
                            int numIndex = number.indexOf("Sheet.");
                            int markIndex = number.indexOf("!");
                            if (numIndex != -1 && markIndex != -1) {
                                String s = number.substring(numIndex + 6, numIndex + markIndex);
                                if (MiscUtils.isNumber(s)) {
                                    int id = PalFormatter.parseInt(s);
                                    if (shape.getID() == id) {
                                        return flag;
                                    }
                                }
                            }
                        }
                    }
                } else {
                    continue;
                }
            }
            return RelationFlag.UNDEFINED;
        } else {
            return RelationFlag.UNDEFINED;
        }
    }

    void setFontNames(Diagram diagram, Char ch) {
        if (diagram.getFonts().getFont(ch.getFont().getValue()) != null) {
            ch.getFontName().setValue(diagram.getFonts().getFont(ch.getFont().getValue()).getName());
        }
        if (diagram.getFonts().getFont(ch.getAsianFont().getValue()) != null) {
            ch.getAsianFontName().setValue(diagram.getFonts().getFont(ch.getAsianFont().getValue()).getName());
        }
        if (diagram.getFonts().getFont(ch.getComplexScriptFont().getValue()) != null) {
            ch.getComplexScriptFontName().setValue(
                    diagram.getFonts().getFont(ch.getComplexScriptFont().getValue()).getName());
        }
    }

    static void combineMasterAndParentShapeName(Shape shape) {
        String shapeId = MiscUtils.longToString(shape.getID());
        if (shape.getMaster() == null) {
            if (shape.getName().length() == 0) {
                shape.setName("Sheet." + shapeId);
            }
            if (shape.getNameU().length() == 0) {
                shape.setNameU("Sheet." + shapeId);
            }
            return;
        }

        if (shape.getName().length() > 0 || shape.getNameU().length() > 0) {
            return;
        }

        String masterName = shape.getMaster().getName();
        String masterNameU = shape.getMaster().getNameU();
        String parentName = (shape.getParentShape() != null && shape.getParentShape().getMaster() != null)
                ? shape.getParentShape().getName()
                : "";
        String parentNameU = (shape.getParentShape() != null && shape.getParentShape().getMaster() != null)
                ? shape.getParentShape().getNameU()
                : "";
        int indexName = masterName.indexOf(".");
        int indexNameU = masterNameU.indexOf(".");

        int indexParentName = parentName.indexOf(".");
        int indexParentNameU = parentNameU.indexOf(".");

        if (indexName != -1) {
            masterName = masterName.substring(0, indexName);
        }
        if (indexNameU != -1) {
            masterNameU = masterNameU.substring(0, indexNameU);
        }

        if (parentName.length() > 0) {
            if (shape.getParentShape() != null && (parentName.equals("Sheet." + shape.getParentShape().getID()))
                    && shape.getMasterShape() != null) {
                shape.setName(shape.getMasterShape().getName());
            } else {
                shape.setName("Sheet." + shapeId);
            }
        } else {
            if (masterName.length() > 0) {
                shape.setName(masterName + "." + shapeId);
            } else {
                shape.setName("Sheet." + shapeId);
            }
        }

        if (parentNameU.length() > 0) {
            if (shape.getParentShape() != null && (parentNameU.equals("Sheet." + shape.getParentShape().getID()))
                    && shape.getMasterShape() != null) {
                shape.setNameU(shape.getMasterShape().getNameU());
            } else {
                shape.setNameU("Sheet." + shapeId);
            }
        } else {
            if (masterNameU.length() > 0) {
                if (indexNameU == -1) {
                    shape.setNameU(shape.getMaster().getNameU());
                } else {
                    shape.setNameU(masterNameU + "." + shapeId);
                }
            } else {
                shape.setNameU("Sheet." + shapeId);
            }
        }
    }


    private long[] getConnectedIds(Page page, int flag, String categoryFilter) {
        switch (flag) {
            case ConnectedShapesFlags.CONNECTED_SHAPES_INCOMING_NODES:
                return this.getConnectedIncomingIds(page, flag, categoryFilter);
            case ConnectedShapesFlags.CONNECTED_SHAPES_OUTGOING_NODES:
                return this.getConnectedOutgoingIds(page, flag, categoryFilter);
            default:
                return this.getConnectedAllIds(page, categoryFilter);
        }
    }

    private long[] getConnectedIncomingIds(Page page, int flag, String categoryFilter) {
        ArrayList ids = new ArrayList();
        for (int i = 0; i < page.getConnects().size(); i++) {
            Shape s = page.getShapes().getShape(page.getConnects().get(i).getFromSheet());
            if (flag == ConnectedShapesFlags.CONNECTED_SHAPES_INCOMING_NODES
                    && ((page.getConnects().get(i).getFromCell() != "BeginX"
                            && (s != null && s.getLine() != null
                                    && (s.getLine().getBeginArrow().getValue() <= 0
                                            || s.getLine().getEndArrow().getValue() > 0)))
                            || (page.getConnects().get(i).getFromCell() != "EndX"
                                    && (s != null && s.getLine() != null && s.getLine().getBeginArrow()
                                            .getValue() > 0 && s.getLine().getEndArrow().getValue() <= 0)))) {
                for (int j = 0; j < page.getConnects().size(); j++) {
                    if (i != j) {
                        this.addIdIfNeed(page, categoryFilter, ids, i, j);
                    }
                }
            }
        }
        return ArrayUtil.arrayListToLongArray(ids);
    }

    private long[] getConnectedOutgoingIds(Page page, int flag, String categoryFilter) {
        ArrayList ids = new ArrayList();
        for (int i = 0; i < page.getConnects().size(); i++) {
            Shape s = page.getShapes().getShape(page.getConnects().get(i).getFromSheet());
            if (flag == ConnectedShapesFlags.CONNECTED_SHAPES_OUTGOING_NODES
                    && ((page.getConnects().get(i).getFromCell() != "EndX"
                            && (s != null && s.getLine() != null
                                    && (s.getLine().getBeginArrow().getValue() <= 0
                                            || s.getLine().getEndArrow().getValue() > 0)))
                            || (page.getConnects().get(i).getFromCell() != "BeginX"
                                    && (s != null && s.getLine() != null && s.getLine().getBeginArrow()
                                            .getValue() > 0 && s.getLine().getEndArrow().getValue() <= 0)))) {
                for (int j = 0; j < page.getConnects().size(); j++) {
                    if (i != j) {
                        this.addIdIfNeed(page, categoryFilter, ids, i, j);
                    }
                }
            }
        }
        return ArrayUtil.arrayListToLongArray(ids);
    }

    private void addIdIfNeed(Page page, String categoryFilter, ArrayList ids, int currentConnect,
            int targetConnect) {
        if ((page.getConnects().get(currentConnect).getToSheet() == this.mShape.getID())
                && (page.getConnects().isExist(targetConnect))
                && (page.getConnects().get(currentConnect).getFromSheet() == page.getConnects()
                        .get(targetConnect).getFromSheet())) {
            if (categoryFilter == null || categoryFilter.length() == 0) {
                ids.add((long) page.getConnects().get(targetConnect).getToSheet());
            } else {
                Shape connectedShape = page.getShapes().findShape(page.getConnects().get(targetConnect).getToSheet());
                this.addShapeIdIfCategoryIsMatched(connectedShape, categoryFilter, ids);
            }
        }
    }

    private long[] getConnectedAllIds(Page page, String categoryFilter) {
        ArrayList ids = new ArrayList();
        for (int i = 0; i < page.getConnects().size(); i++) {
            this.addIdIfNeed(page, categoryFilter, ids, i, i - 1);
            this.addIdIfNeed(page, categoryFilter, ids, i, i + 1);
        }
        return ArrayUtil.arrayListToLongArray(ids);
    }

    private void addShapeIdIfCategoryIsMatched(Shape connectedShape, String categoryFilter, ArrayList ids) {
        if ((connectedShape != null) && isMatchTheSpecifiedCategory(categoryFilter, connectedShape)) {
            ids.add(connectedShape.getID());
        }
    }

    private boolean isMatchTheSpecifiedCategory(String categoryFilter, Shape shape) {
        User user = shape.getUsers().getUserByName("msvShapeCategories");
        if (user == null) {
            return false;
        }
        String[] categories = user.getValue().getVal().split(";");
        for (String item : categories) {
            if (categoryFilter.equals(item)) {
                return true;
            }
        }
        return false;
    }

    private long[] getGluedIds(Page page, int flag, String categoryFilter, Shape otherShape) {
        ArrayList iDs = null;
        switch (flag) {
            case GluedShapesFlags.GLUED_SHAPES_ALL_1_D:
            case GluedShapesFlags.GLUED_SHAPES_INCOMING_1_D:
            case GluedShapesFlags.GLUED_SHAPES_OUTGOING_1_D:
                iDs = this.getGlued1DIds(page, flag, categoryFilter);
                break;
            case GluedShapesFlags.GLUED_SHAPES_ALL_2_D:
            case GluedShapesFlags.GLUED_SHAPES_INCOMING_2_D:
            case GluedShapesFlags.GLUED_SHAPES_OUTGOING_2_D:
                iDs = this.getGlued2DIds(page, flag, categoryFilter);
                break;
        }
        if ((otherShape == null) || (iDs.size() == 0)) {
            return ArrayUtil.arrayListToLongArray(iDs);
        } else {
            long[] arrIDs = ArrayUtil.arrayListToLongArray(iDs);
            long[] arrGluedIDsToOtherShape = otherShape.isOneD()
                    ? otherShape.gluedShapes(GluedShapesFlags.GLUED_SHAPES_ALL_2_D, null, null)
                    : otherShape.gluedShapes(GluedShapesFlags.GLUED_SHAPES_ALL_1_D, null, null);
            return this.intersect(arrIDs, arrGluedIDsToOtherShape);
        }
    }

    private long[] intersect(long[] arr1, long[] arr2) {
        ArrayList result = new ArrayList();
        for (long itemArr1 : arr1) {
            for (long itemArr2 : arr2) {
                if (itemArr1 == itemArr2) {
                    result.add(itemArr1);
                }
            }
        }
        return ArrayUtil.arrayListToLongArray(result);
    }

    private ArrayList getGlued1DIds(Page page, int flag, String categoryFilter) {
        ArrayList iDs = new ArrayList();
        if (this.mShape.isOneD())
            return iDs;
        for (int i = 0; i < page.getConnects().size(); i++) {
            if (page.getConnects().get(i).getToSheet() == this.mShape.getID()) {
                if (flag == GluedShapesFlags.GLUED_SHAPES_INCOMING_1_D && page.getConnects().get(i).getFromCell() != "EndX")
                    continue;
                if (flag == GluedShapesFlags.GLUED_SHAPES_OUTGOING_1_D && page.getConnects().get(i).getFromCell() != "BeginX")
                    continue;

                if (categoryFilter == null || categoryFilter.length() == 0) {
                    iDs.add((long) page.getConnects().get(i).getFromSheet());
                } else {
                    Shape connectedShape = page.getShapes().findShape(page.getConnects().get(i).getFromSheet());
                    this.addShapeIdIfCategoryIsMatched(connectedShape, categoryFilter, iDs);
                }
            }
        }
        return iDs;
    }

    private ArrayList getGlued2DIds(Page page, int flag, String categoryFilter) {
        ArrayList iDs = new ArrayList();
        if (!this.mShape.isOneD())
            return iDs;
        for (int i = 0; i < page.getConnects().size(); i++) {
            if (flag == GluedShapesFlags.GLUED_SHAPES_INCOMING_2_D && page.getConnects().get(i).getFromCell() != "BeginX")
                continue;
            if (flag == GluedShapesFlags.GLUED_SHAPES_OUTGOING_2_D && page.getConnects().get(i).getFromCell() != "EndX")
                continue;
            if (page.getConnects().get(i).getFromSheet() == this.mShape.getID()) {
                if (categoryFilter == null || categoryFilter.length() == 0) {
                    iDs.add((long) page.getConnects().get(i).getToSheet());
                } else {
                    Shape connectedShape = page.getShapes().findShape(page.getConnects().get(i).getToSheet());
                    this.addShapeIdIfCategoryIsMatched(connectedShape, categoryFilter, iDs);
                }
            }
        }
        return iDs;
    }

    static Shape getLastShape(Shape shape) {
        if (shape.getType() == TypeValue.GROUP) {
            if (shape.getShapes().size() > 0) {
                Shape child = shape.getShapes().get(shape.getShapes().size() - 1);
                if (child.getType() == TypeValue.GROUP) {
                    return getLastShape(child);
                } else {
                    return child;
                }
            }
        }
        return shape;
    }

    private long[] getDependsOnIds(Page page, Shape shape) {
        ArrayList iDs = new ArrayList();

        for (Shape sh : page.getShapes()) {
            if (sh.getLayout() == null) {
                continue;
            }
            int index = sh.getLayout().getRelationships().getUfe().getF().indexOf("DEPENDSON");
            if (index != -1) {
                Pattern regex = Pattern.compile("(?i)\\b(?:(?:Sheet\\.(\\d+))|([A-Za-z_][A-Za-z0-9_]*))!SheetRef\\b");
                Matcher matcher = regex.matcher(sh.getLayout().getRelationships().getUfe().getF());
                while (matcher.find()) {
                    if (matcher.group(1) != null) {
                        double shapeid = PalFormatter.parseDouble(matcher.group(1));
                        if (shape.getID() == shapeid) {
                            iDs.add(sh.getID());
                        }
                    } else if (matcher.group(2) != null) {
                        String shapeName = matcher.group(2);
                        if (shape.getNameU().equals(shapeName) || shape.getName().equals(shapeName)) {
                            iDs.add(sh.getID());
                        }
                    }
                }
            }
        }
        return ArrayUtil.arrayListToLongArray(iDs);
    }

    static String replaceSheetIDWithName(Shape shape, String formula) {
        if (shape.getPage() == null) {
            return formula;
        }
        String pattern = "Sheet\\.(\\d+)";
        Pattern regex = Pattern.compile(pattern);
        Matcher matcher = regex.matcher(formula);
        while (matcher.find()) {
            String sheetID = matcher.group(1);
            int id = PalFormatter.parseInt(sheetID);
            try {
                Shape targetShape = shape.getPage().getShapes().getShapeIncludingChild(id);
                if (targetShape != null) {
                    String shapeName = targetShape.getName();
                    formula = formula.replace("Sheet." + sheetID + "!", shapeName + "!");
                }
            } catch (Exception e) {
                // ignore
            }
        }
        return formula;
    }

    private Page getParentPage() {
        Page page = null;
        Node parentNode = this.getParentNode();
        if (parentNode instanceof Master.MasterNode) {
            Except.diagramException(Resource.getString("partofmastererr"));
        } else if (parentNode instanceof Page.PageNode) {
            page = (Page) ((Page.PageNode) parentNode).getObj();
        }
        return page;
    }

    private Node getParentNode() {
        Node node = this.mShape.getNode().getParent();
        while (node != null) {
            if ((node instanceof Master.MasterNode) || (node instanceof Page.PageNode))
                return node;
            node = node.getParent();
        }
        return node;
    }
}
