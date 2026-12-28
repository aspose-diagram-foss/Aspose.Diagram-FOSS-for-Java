package org.aspose.diagram;

import java.util.Hashtable;
import java.util.ArrayList;
import java.util.List;

/**
 * Keeps records with relations of name and value various properties of shape.
 */
class VariablesKeeper {
    private Hashtable values;
    private Shape currentShape;

    VariablesKeeper(Shape shape) {
        this.values = new Hashtable();
        this.currentShape = shape;
        this.update();
    }

    VariablesKeeper(Shape shape, Para para) {
        this.values = new Hashtable();
        this.currentShape = shape;
        this.setParaValue(para);
    }


    /**
     * Add or rewrite records at adding new child shape.
     */
    void addShapeRecords(Shape shape) {
        this.currentShape = shape;
        this.update();
    }

    /**
     * Determines whether the collection contains a specific key.
     */
    boolean isContains(String key) {
        return this.values.containsKey(key);
    }

    /**
     * Values of variables.
     */
    Hashtable getValues() {
        return this.values;
    }


    void addOrRewriteRecord(String key, Object value) {
        if (this.values.containsKey(key)) {
            this.values.put(key, value);
        } else {
            this.values.put(key, value);
        }
    }

    void update() {
        if (this.currentShape.getXForm() != null) {
            this.addOrRewriteRecord(FormulaConst.Variables.WIDTH, this.currentShape.getXForm().getWidth().getValue());
            this.addOrRewriteRecord(FormulaConst.Variables.HEIGHT, this.currentShape.getXForm().getHeight().getValue());
            this.addOrRewriteRecord(FormulaConst.Variables.PIN_X, this.currentShape.getXForm().getPinX().getValue());
            this.addOrRewriteRecord(FormulaConst.Variables.PIN_Y, this.currentShape.getXForm().getPinY().getValue());
            this.addOrRewriteRecord(FormulaConst.Variables.LOC_PIN_X, this.currentShape.getXForm().getLocPinX().getValue());
            this.addOrRewriteRecord(FormulaConst.Variables.LOC_PIN_Y, this.currentShape.getXForm().getLocPinY().getValue());
            this.addOrRewriteRecord(FormulaConst.Variables.ANGLE, this.currentShape.getXForm().getAngle().getValue());
        }

        Shape mShape = null;
        if (this.currentShape.getParentShape() != null
                && this.currentShape.getParentShape().getMasterShape() != null
                && this.currentShape.getParentShape().getMasterShape().getShapes() != null) { // java50634
            this.addOrRewriteRecord("Sheet." + this.currentShape.getParentShape().getMasterShape().getID() + "!" + FormulaConst.Variables.HEIGHT,
                    this.currentShape.getParentShape().getXForm().getHeight().getValue());
            this.addOrRewriteRecord("Sheet." + this.currentShape.getParentShape().getMasterShape().getID() + "!" + FormulaConst.Variables.WIDTH,
                    this.currentShape.getParentShape().getXForm().getWidth().getValue());

            for (Shape child : this.currentShape.getParentShape().getMasterShape().getShapes()) {
                if (child != null && this.currentShape.getParentShape().getShapes() != null) {
                    for (Shape sh : this.currentShape.getParentShape().getShapes()) {
                        if (sh.getMasterShape() != null && sh.getMasterShape().getID() == child.getID()) {
                            this.addOrRewriteRecord("Sheet." + child.getID() + "!" + FormulaConst.Variables.HEIGHT,
                                    sh.getXForm().getHeight().getValue());
                            this.addOrRewriteRecord("Sheet." + child.getID() + "!" + FormulaConst.Variables.WIDTH,
                                    sh.getXForm().getWidth().getValue());
                        }
                    }
                }
            }
        }

        if (this.currentShape.getMasterShape() != null && this.currentShape.getPage() != null) {
            mShape = this.currentShape.getPage().getShapes().getShapeIncludingChild((int) this.currentShape.getMasterShape().getID());
        }

        if (this.currentShape.getMasterShape() != null && this.currentShape.getPage() != null && mShape == null) {
            this.addOrRewriteRecord("Sheet." + this.currentShape.getMasterShape().getID() + "!" + FormulaConst.Variables.HEIGHT,
                    this.currentShape.getXForm().getHeight().getValue());
            this.addOrRewriteRecord("Sheet." + this.currentShape.getMasterShape().getID() + "!" + FormulaConst.Variables.WIDTH,
                    this.currentShape.getXForm().getWidth().getValue());
        }

        if (this.currentShape.getParentShape() != null) {
            this.setParentShapeValues();
        }

        if (this.currentShape.getPage() != null) {
            this.addOrRewriteRecord(FormulaConst.Variables.PAGE_WIDTH,
                    this.currentShape.getPage().getPageSheet().getPageProps().getPageWidth().getValue());
            this.addOrRewriteRecord(FormulaConst.Variables.PAGE_HEIGHT,
                    this.currentShape.getPage().getPageSheet().getPageProps().getPageHeight().getValue());
        }

        if (this.currentShape.getXForm1D() != null && !this.currentShape.getXForm1D().isDefault()) {
            this.setXForm1DValues();
        }
        if (this.currentShape.getGeoms() != null) {
            this.setGeomsValues();
        }
        this.setScratchValues();
        this.setUsersValues();
        if (this.currentShape.getMasterShape() != null && this.currentShape.getPage() != null && mShape == null) {
            this.setMasterShapeValues();
        }
        this.setControlsValues();
        this.setPropsValues();
        this.setParasValues();
        if (this.currentShape.getType() == TypeValue.FOREIGN) {
            this.setImageValues();
        }
        if (this.currentShape.getShapes() != null) {
            for (Shape sh : this.currentShape.getShapes()) {
                this.setChildShapeValues(sh);
            }
        }
    }

    // -------------------------------------------------------------------------
    // Xform1D
    // -------------------------------------------------------------------------
    private void setXForm1DValues() {
        this.addOrRewriteRecord(FormulaConst.Variables.BEGIN_X, this.currentShape.getXForm1D().getBeginX().getValue());
        this.addOrRewriteRecord(FormulaConst.Variables.BEGIN_Y, this.currentShape.getXForm1D().getBeginY().getValue());
        this.addOrRewriteRecord(FormulaConst.Variables.END_X, this.currentShape.getXForm1D().getEndX().getValue());
        this.addOrRewriteRecord(FormulaConst.Variables.END_Y, this.currentShape.getXForm1D().getEndY().getValue());
    }

    // -------------------------------------------------------------------------
    // TextXform
    // -------------------------------------------------------------------------
    void setTextXFormValues() {
        this.addOrRewriteRecord(FormulaConst.Variables.TXT_WIDTH, this.currentShape.getTextXForm().getTxtWidth().getValue());
        this.addOrRewriteRecord(FormulaConst.Variables.TXT_HEIGHT, this.currentShape.getTextXForm().getTxtHeight().getValue());
    }

    // -------------------------------------------------------------------------
    // MasterShape
    // -------------------------------------------------------------------------
    private void setMasterShapeValues() {
        this.addOrRewriteRecord(this.getMasterShapeKey(FormulaConst.Variables.WIDTH),
                this.currentShape.getXForm().getWidth().getValue());
        this.addOrRewriteRecord(this.getMasterShapeKey(FormulaConst.Variables.HEIGHT),
                this.currentShape.getXForm().getHeight().getValue());
        this.addOrRewriteRecord(this.getMasterShapeKey(FormulaConst.Variables.PIN_X),
                this.currentShape.getXForm().getPinX().getValue());
        this.addOrRewriteRecord(this.getMasterShapeKey(FormulaConst.Variables.PIN_Y),
                this.currentShape.getXForm().getPinY().getValue());
        this.addOrRewriteRecord(this.getMasterShapeKey(FormulaConst.Variables.LOC_PIN_X),
                this.currentShape.getXForm().getLocPinX().getValue());
        this.addOrRewriteRecord(this.getMasterShapeKey(FormulaConst.Variables.LOC_PIN_Y),
                this.currentShape.getXForm().getLocPinY().getValue());

        if (this.currentShape.getParentShape() != null && this.currentShape.getParentShape().getMasterShape() != null) {
            this.addOrRewriteRecord(this.getMasterParentShapeKey(FormulaConst.Variables.WIDTH),
                    this.currentShape.getParentShape().getXForm().getWidth().getValue());
            this.addOrRewriteRecord(this.getMasterParentShapeKey(FormulaConst.Variables.HEIGHT),
                    this.currentShape.getParentShape().getXForm().getHeight().getValue());
        }
    }

    private String getMasterParentShapeKey(String variableName) {
        return String.format("%s.%s!%s",
                FormulaConst.Variables.SHEET,
                this.currentShape.getParentShape().getMasterShape().getID(),
                variableName);
    }

    private String getMasterShapeKey(String variableName) {
        return String.format("%s.%s!%s",
                FormulaConst.Variables.SHEET,
                this.currentShape.getMasterShape().getID(),
                variableName);
    }

    // -------------------------------------------------------------------------
    // Child shape values
    // -------------------------------------------------------------------------
    private void setChildShapeValues(Shape shape) {
        Shape root = shape.getRootShape();
        if (root != null && root.getMasterShape() != null && shape.getXForm() != null && root.getMasterShape().getID() != shape.getID()) {
            this.addOrRewriteRecord(this.getBrotherShapeKey(FormulaConst.Variables.WIDTH, shape), shape.getXForm().getWidth().getValue());
            this.addOrRewriteRecord(this.getBrotherShapeKey(FormulaConst.Variables.HEIGHT, shape), shape.getXForm().getHeight().getValue());
            this.addOrRewriteRecord(this.getBrotherShapeKey(FormulaConst.Variables.PIN_X, shape), shape.getXForm().getPinX().getValue());
            this.addOrRewriteRecord(this.getBrotherShapeKey(FormulaConst.Variables.PIN_Y, shape), shape.getXForm().getPinY().getValue());
            this.addOrRewriteRecord(this.getBrotherShapeKey(FormulaConst.Variables.LOC_PIN_X, shape), shape.getXForm().getLocPinX().getValue());
            this.addOrRewriteRecord(this.getBrotherShapeKey(FormulaConst.Variables.LOC_PIN_Y, shape), shape.getXForm().getLocPinY().getValue());
        }

        String shapeFormat = this.getBrotherShapeKey(FormulaConst.Variables.PROP, shape);
        this.setShapePropsValues(shapeFormat, shape.getProps());

        String format = this.getBrotherShapeKey(FormulaConst.Variables.SCRATCH, shape);
        this.setShapeScratchValues(format, shape.getScratchs());
    }

    // -------------------------------------------------------------------------
    // ParentShape
    // -------------------------------------------------------------------------
    private void setParentShapeValues() {
        this.addOrRewriteRecord(this.getParentShapeKey(FormulaConst.Variables.WIDTH),
                this.currentShape.getParentShape().getXForm().getWidth().getValue());
        this.addOrRewriteRecord(this.getParentShapeKey(FormulaConst.Variables.HEIGHT),
                this.currentShape.getParentShape().getXForm().getHeight().getValue());
        this.addOrRewriteRecord(this.getParentShapeKey(FormulaConst.Variables.PIN_X),
                this.currentShape.getParentShape().getXForm().getPinX().getValue());
        this.addOrRewriteRecord(this.getParentShapeKey(FormulaConst.Variables.PIN_Y),
                this.currentShape.getParentShape().getXForm().getPinY().getValue());
        this.addOrRewriteRecord(this.getParentShapeKey(FormulaConst.Variables.LOC_PIN_X),
                this.currentShape.getParentShape().getXForm().getLocPinX().getValue());
        this.addOrRewriteRecord(this.getParentShapeKey(FormulaConst.Variables.LOC_PIN_Y),
                this.currentShape.getParentShape().getXForm().getLocPinY().getValue());

        for (Shape bro : this.currentShape.getParentShape().getShapes()) {
            if (bro.getID() != this.currentShape.getID() && bro.getXForm() != null
                    && (this.currentShape.getParentShape() != null
                    && (this.currentShape.getParentShape().getMasterShape() == null
                    || (this.currentShape.getParentShape().getMasterShape() != null && bro.getID() != this.currentShape.getParentShape().getMasterShape().getID())))) {
                this.addOrRewriteRecord(this.getBrotherShapeKey(FormulaConst.Variables.WIDTH, bro), bro.getXForm().getWidth().getValue());
                this.addOrRewriteRecord(this.getBrotherShapeKey(FormulaConst.Variables.HEIGHT, bro), bro.getXForm().getHeight().getValue());
                this.addOrRewriteRecord(this.getBrotherShapeKey(FormulaConst.Variables.PIN_X, bro), bro.getXForm().getPinX().getValue());
                this.addOrRewriteRecord(this.getBrotherShapeKey(FormulaConst.Variables.PIN_Y, bro), bro.getXForm().getPinY().getValue());
                this.addOrRewriteRecord(this.getBrotherShapeKey(FormulaConst.Variables.LOC_PIN_X, bro), bro.getXForm().getLocPinX().getValue());
                this.addOrRewriteRecord(this.getBrotherShapeKey(FormulaConst.Variables.LOC_PIN_Y, bro), bro.getXForm().getLocPinY().getValue());
            }
        }

        String parentFormat = this.getParentShapeKey(FormulaConst.Variables.PROP);
        this.setShapePropsValues(parentFormat, this.currentShape.getParentShape().getProps());

        if (this.currentShape.getMasterShape() != null && this.currentShape.getMasterShape().getParentShape() != null) {
            parentFormat = this.getBrotherShapeKey(FormulaConst.Variables.PROP, this.currentShape.getMasterShape().getParentShape());
            this.setShapePropsValues(parentFormat, this.currentShape.getMasterShape().getParentShape().getProps());
        }
        this.setUsersValues();
    }

    private String getParentShapeKey(String variableName) {
        return String.format("%s.%s!%s",
                FormulaConst.Variables.SHEET,
                this.currentShape.getParentShape().getID(),
                variableName);
    }

    private String getBrotherShapeKey(String variableName, Shape brother) {
        return String.format("%s.%s!%s",
                FormulaConst.Variables.SHEET,
                brother.getID(),
                variableName);
    }

    // -------------------------------------------------------------------------
    // Scratch
    // -------------------------------------------------------------------------
    private void setScratchValues() {
        this.setShapeScratchValues(FormulaConst.Variables.SCRATCH, this.currentShape.getScratchs());

        String sheetformat = FormulaConst.Variables.SHEET + "." + this.currentShape.getID() + "!" + FormulaConst.Variables.SCRATCH;
        this.setShapeScratchValues(sheetformat, this.currentShape.getScratchs());

        if (this.currentShape.getMasterShape() != null) {
            String format = this.getMasterShapeKey(FormulaConst.Variables.SCRATCH);
            this.setShapeScratchValues(format, this.currentShape.getScratchs());
        }

        if (this.currentShape.getParentShape() != null && this.currentShape.getParentShape().getMasterShape() != null) {
            String format = this.getMasterParentShapeKey(FormulaConst.Variables.SCRATCH);
            this.setShapeScratchValues(format, this.currentShape.getParentShape().getScratchs());
        }
    }

    private void setShapeScratchValues(String format, ScratchCollection scratchs) {
        if (scratchs == null) {
            return;
        }
        for (int i = 0; i < scratchs.getCount(); i++) {
            Scratch scratch = scratchs.get(i);
            String keyX = String.format("%s.%s%s", format, FormulaConst.Variables.X, Integer.toString(i + 1));
            String keyY = String.format("%s.%s%s", format, FormulaConst.Variables.Y, Integer.toString(i + 1));
            String keyA = String.format("%s.%s%s", format, FormulaConst.Variables.A, Integer.toString(i + 1));
            String keyB = String.format("%s.%s%s", format, FormulaConst.Variables.B, Integer.toString(i + 1));
            String keyC = String.format("%s.%s%s", format, FormulaConst.Variables.C, Integer.toString(i + 1));
            String keyD = String.format("%s.%s%s", format, FormulaConst.Variables.D, Integer.toString(i + 1));

            this.addOrRewriteRecord(keyX, scratch.getX().getValue());
            this.addOrRewriteRecord(keyY, scratch.getY().getValue());

            double[] aHolder = new double[1];
            double[] bHolder = new double[1];
            double[] cHolder = new double[1];
            double[] dHolder = new double[1];
            MiscUtils.tryParse(scratch.getA().getVal(), aHolder);
            MiscUtils.tryParse(scratch.getB().getVal(), bHolder);
            MiscUtils.tryParse(scratch.getC().getVal(), cHolder);
            MiscUtils.tryParse(scratch.getD().getVal(), dHolder);
            double aValue = aHolder[0];
            double bValue = bHolder[0];
            double cValue = cHolder[0];
            double dValue = dHolder[0];

            this.addOrRewriteRecord(keyA, aValue);
            this.addOrRewriteRecord(keyB, bValue);
            this.addOrRewriteRecord(keyC, cValue);
            this.addOrRewriteRecord(keyD, dValue);
        }
    }

    // -------------------------------------------------------------------------
    // Image
    // -------------------------------------------------------------------------
    private void setImageValues() {
        if (this.currentShape.getForeign() == null) {
            return;
        }
        this.addOrRewriteRecord(FormulaConst.Variables.IMG_WIDTH, this.currentShape.getForeign().getImgWidth().getValue());
        this.addOrRewriteRecord(FormulaConst.Variables.IMG_HEIGHT, this.currentShape.getForeign().getImgHeight().getValue());
        this.addOrRewriteRecord(FormulaConst.Variables.IMG_OFFSET_X, this.currentShape.getForeign().getImgOffsetX().getValue());
        this.addOrRewriteRecord(FormulaConst.Variables.IMG_OFFSET_Y, this.currentShape.getForeign().getImgOffsetY().getValue());
    }

    // -------------------------------------------------------------------------
    // Users
    // -------------------------------------------------------------------------
    private void setUsersValues() {
        this.setShapeUsersValues(FormulaConst.Variables.USER, this.currentShape.getUsers());
        if (this.currentShape.getMasterShape() != null) {
            String format = this.getMasterShapeKey(FormulaConst.Variables.USER);
            if (this.currentShape.getUsers() == null || this.currentShape.getUsers().getCount() == 0) {
                format = FormulaConst.Variables.USER;
            }
            if (this.currentShape.getUsers() == null || this.currentShape.getUsers().getCount() == 0) {
                this.setShapeUsersValues(format, this.currentShape.getMasterShape().getUsers());
            } else {
                this.setShapeUsersValues(format, this.currentShape.getUsers());
            }
        }

        if (this.currentShape.getParentShape() != null && this.currentShape.getParentShape().getMasterShape() != null) {
            String parentFormat = this.getMasterParentShapeKey(FormulaConst.Variables.USER);
            if (this.currentShape.getParentShape().getUsers() == null || this.currentShape.getParentShape().getUsers().getCount() == 0) {
                this.setShapeUsersValues(parentFormat, this.currentShape.getParentShape().getMasterShape().getUsers());
            } else {
                this.setShapeUsersValues(parentFormat, this.currentShape.getParentShape().getUsers());
            }
        }

        if (this.currentShape.getParentShape() != null) {
            this.addShapeParentFormat(this.currentShape);
        }
    }

    private void addShapeParentFormat(Shape shape) {
        if (shape.getParentShape() != null) {
            String parentFormat = FormulaConst.Variables.SHEET + "." + shape.getParentShape().getID() + "!" + FormulaConst.Variables.USER;
            this.setShapeUsersValues(parentFormat, shape.getParentShape().getUsers());
            this.addShapeParentFormat(shape.getParentShape());
        }
    }

    private void setShapeUsersValues(String format, UserCollection users) {
        if (users == null) {
            return;
        }
        for (User user : users) {
            String name = user.getNameU();
            if (name.length() == 0) {
                name = user.getName();
            }
            String key = format + "." + name + "." + FormulaConst.Variables.VALUE;
            double[] valueHolder = new double[1];
            if (MiscUtils.tryParse(user.getValue().getVal(), valueHolder)) {
                this.addOrRewriteRecord(key, valueHolder[0]);
            } else {
                this.addOrRewriteRecord(key, user.getValue().getVal());
            }

            key = format + "." + name;
            if (MiscUtils.tryParse(user.getValue().getVal(), valueHolder)) {
                this.addOrRewriteRecord(key, valueHolder[0]);
            } else {
                this.addOrRewriteRecord(key, user.getValue().getVal());
            }
        }
    }

    // -------------------------------------------------------------------------
    // Props
    // -------------------------------------------------------------------------
    private void setPropsValues() {
        this.setShapePropsValues(FormulaConst.Variables.PROP, this.currentShape.getProps());
        if (this.currentShape.getMasterShape() != null) {
            String format = this.getMasterShapeKey(FormulaConst.Variables.PROP);
            this.setShapePropsValues(format, this.currentShape.getProps());
        }

        if (this.currentShape.getParentShape() != null && this.currentShape.getParentShape().getMasterShape() != null) {
            String parentFormat = this.getMasterParentShapeKey(FormulaConst.Variables.PROP);
            this.setShapePropsValues(parentFormat, this.currentShape.getParentShape().getProps());
        }
    }

    private void setShapePropsValues(String format, PropCollection props) {
        if (props == null) {
            return;
        }
        for (Prop prop : props) {
            String key = String.format("%s.%s", format, prop.getNameU());
            String keyValue = format + "." + prop.getNameU() + "." + "Value";
            String formatValue = format + "." + prop.getNameU() + "." + "Format";
            double[] valueHolder = new double[1];
            if (MiscUtils.tryParse(prop.getValue().getVal(), valueHolder)
                    && prop.getType().getValue() != TypePropValue.STRING
                    && prop.getType().getValue() != TypePropValue.VARIABLE_LIST
                    && prop.getType().getValue() != TypePropValue.FIXED_LIST) {
                this.addOrRewriteRecord(key, valueHolder[0]);
            } else {
                this.addOrRewriteRecord(key, prop.getValue().getVal());
                this.addOrRewriteRecord(keyValue, prop.getValue().getVal());
                this.addOrRewriteRecord(formatValue, prop.getFormat().getValue());
            }
        }
    }

    // -------------------------------------------------------------------------
    // Controls
    // -------------------------------------------------------------------------
    private void setControlsValues() {
        this.setShapeControlsValues(FormulaConst.Variables.CONTROLS, this.currentShape.getControls());
        if (this.currentShape.getMasterShape() != null) {
            String format = this.getMasterShapeKey(FormulaConst.Variables.CONTROLS);
            this.setShapeControlsValues(format, this.currentShape.getMasterShape().getControls());

            format = this.getMasterShapeKey(FormulaConst.Variables.CONTROLS_DEFAULT);
            this.setShapeControlsValues(format, this.currentShape.getControls());
        }
        if (this.currentShape.getParentShape() != null && this.currentShape.getParentShape().getMasterShape() != null) {
            String format = this.getMasterParentShapeKey(FormulaConst.Variables.CONTROLS);
            this.setShapeControlsValues(format, this.currentShape.getParentShape().getControls());
            format = this.getMasterParentShapeKey(FormulaConst.Variables.CONTROLS_DEFAULT);
            this.setShapeControlsValues(format, this.currentShape.getParentShape().getControls());
        }

        if (this.currentShape.getParentShape() != null) {
            this.addShapeControlParentFormat(this.currentShape);
        }
    }

    private void addShapeControlParentFormat(Shape shape) {
        if (shape.getParentShape() != null) {
            String parentFormat = FormulaConst.Variables.SHEET + "." + shape.getParentShape().getID() + "!" + FormulaConst.Variables.CONTROLS;
            this.setShapeControlsValues(parentFormat, shape.getParentShape().getControls());
            this.addShapeControlParentFormat(shape.getParentShape());
        }
    }

    private void setShapeControlsValues(String format, ControlCollection controls) {
        if (controls == null) {
            return;
        }
        for (int i = 0; i < controls.getCount(); i++) {
            Control control = controls.get(i);
            String keyXDefault = String.format("%s%s", format, Integer.toString(i + 1));
            String keyX = String.format("%s%s.%s", format, Integer.toString(i + 1), FormulaConst.Variables.X);
            String keyY = String.format("%s%s.%s", format, Integer.toString(i + 1), FormulaConst.Variables.Y);
            String keyXDyn = String.format("%s%s.%s", format, Integer.toString(i + 1), DGConst.ControlConst.X_DYN);
            String keyYDyn = String.format("%s%s.%s", format, Integer.toString(i + 1), DGConst.ControlConst.Y_DYN);
            this.addOrRewriteRecord(keyXDefault, control.getX().getValue());
            this.addOrRewriteRecord(keyX, control.getX().getValue());
            this.addOrRewriteRecord(keyXDyn, control.getXDyn().getValue());
            this.addOrRewriteRecord(keyYDyn, control.getYDyn().getValue());

            this.addOrRewriteRecord(format + control.getName(), control.getX().getValue());
            this.addOrRewriteRecord(format + control.getName() + "." + FormulaConst.Variables.X, control.getX().getValue());
            this.addOrRewriteRecord(format + control.getName() + "." + FormulaConst.Variables.Y, control.getY().getValue());

            this.addOrRewriteRecord(format.substring(0, format.length() - 4) + control.getName(), control.getX().getValue());
            this.addOrRewriteRecord(keyY, control.getY().getValue());
        }
    }

    // -------------------------------------------------------------------------
    // Geoms
    // -------------------------------------------------------------------------
    private void setGeomsValues() {
        GeomCollection geoms = this.currentShape.getGeoms();
        for (int k = 0; k < geoms.getCount(); k++) {
            Geom geom = geoms.get(k);
            for (int i = 0; i < geom.getCoordinateCol().getCount(); i++) {
                Coordinate coord = geom.getCoordinateCol().get(i);
                if (coord instanceof MoveTo) {
                    this.setMoveToValues((MoveTo) coord, k + 1, i + 1);
                } else if (coord instanceof RelMoveTo) {
                    this.setRelMoveToValues((RelMoveTo) coord, k + 1, i + 1);
                } else if (coord instanceof LineTo) {
                    this.setLineToValues((LineTo) coord, k + 1, i + 1);
                } else if (coord instanceof RelLineTo) {
                    this.setRelLineToValues((RelLineTo) coord, k + 1, i + 1);
                } else if (coord instanceof EllipticalArcTo) {
                    this.setEllipticalArcToValues((EllipticalArcTo) coord, k + 1, i + 1);
                } else if (coord instanceof ArcTo) {
                    this.setArcToValues((ArcTo) coord, k + 1, i + 1);
                } else if (coord instanceof Ellipse) {
                    this.setEllipseValues((Ellipse) coord, k + 1, i + 1);
                }
            }
        }
    }

    private void setMoveToValues(MoveTo coord, int geomIndex, int rowIndex) {
        this.addOrRewriteRecord(this.getGeometryKey(FormulaConst.Variables.X, geomIndex, rowIndex), coord.getX().getValue());
        this.addOrRewriteRecord(this.getGeometryKey(FormulaConst.Variables.Y, geomIndex, rowIndex), coord.getY().getValue());
    }

    private void setRelMoveToValues(RelMoveTo coord, int geomIndex, int rowIndex) {
        this.addOrRewriteRecord(this.getGeometryKey(FormulaConst.Variables.X, geomIndex, rowIndex), coord.getX().getValue());
        this.addOrRewriteRecord(this.getGeometryKey(FormulaConst.Variables.Y, geomIndex, rowIndex), coord.getY().getValue());
    }

    private void setRelLineToValues(RelLineTo coord, int geomIndex, int rowIndex) {
        this.addOrRewriteRecord(this.getGeometryKey(FormulaConst.Variables.X, geomIndex, rowIndex), coord.getX().getValue());
        this.addOrRewriteRecord(this.getGeometryKey(FormulaConst.Variables.Y, geomIndex, rowIndex), coord.getY().getValue());
    }

    private void setLineToValues(LineTo coord, int geomIndex, int rowIndex) {
        this.addOrRewriteRecord(this.getGeometryKey(FormulaConst.Variables.X, geomIndex, rowIndex), coord.getX().getValue());
        this.addOrRewriteRecord(this.getGeometryKey(FormulaConst.Variables.Y, geomIndex, rowIndex), coord.getY().getValue());
    }

    private void setEllipseValues(Ellipse coord, int geomIndex, int rowIndex) {
        this.addOrRewriteRecord(this.getGeometryKey(FormulaConst.Variables.X, geomIndex, rowIndex), coord.getX().getValue());
        this.addOrRewriteRecord(this.getGeometryKey(FormulaConst.Variables.Y, geomIndex, rowIndex), coord.getY().getValue());
        this.addOrRewriteRecord(this.getGeometryKey(FormulaConst.Variables.A, geomIndex, rowIndex), coord.getA().getValue());
        this.addOrRewriteRecord(this.getGeometryKey(FormulaConst.Variables.B, geomIndex, rowIndex), coord.getB().getValue());
        this.addOrRewriteRecord(this.getGeometryKey(FormulaConst.Variables.C, geomIndex, rowIndex), coord.getC().getValue());
        this.addOrRewriteRecord(this.getGeometryKey(FormulaConst.Variables.D, geomIndex, rowIndex), coord.getD().getValue());
    }

    private void setEllipticalArcToValues(EllipticalArcTo coord, int geomIndex, int rowIndex) {
        this.addOrRewriteRecord(this.getGeometryKey(FormulaConst.Variables.X, geomIndex, rowIndex), coord.getX().getValue());
        this.addOrRewriteRecord(this.getGeometryKey(FormulaConst.Variables.Y, geomIndex, rowIndex), coord.getY().getValue());
        this.addOrRewriteRecord(this.getGeometryKey(FormulaConst.Variables.A, geomIndex, rowIndex), coord.getA().getValue());
        this.addOrRewriteRecord(this.getGeometryKey(FormulaConst.Variables.B, geomIndex, rowIndex), coord.getB().getValue());
        this.addOrRewriteRecord(this.getGeometryKey(FormulaConst.Variables.C, geomIndex, rowIndex), coord.getC().getValue());
        this.addOrRewriteRecord(this.getGeometryKey(FormulaConst.Variables.D, geomIndex, rowIndex), coord.getD().getValue());
    }

    private void setArcToValues(ArcTo coord, int geomIndex, int rowIndex) {
        this.addOrRewriteRecord(this.getGeometryKey(FormulaConst.Variables.X, geomIndex, rowIndex), coord.getX().getValue());
        this.addOrRewriteRecord(this.getGeometryKey(FormulaConst.Variables.Y, geomIndex, rowIndex), coord.getY().getValue());
        this.addOrRewriteRecord(this.getGeometryKey(FormulaConst.Variables.A, geomIndex, rowIndex), coord.getA().getValue());
    }

    private String getGeometryKey(String name, int geomIndex, int rowIndex) {
        return FormulaConst.Variables.GEOMETRY + geomIndex + "." + name + rowIndex;
    }

    // -------------------------------------------------------------------------
    // Paras
    // -------------------------------------------------------------------------
    private void setParaValue(Para para) {
        String keyHa = String.format("%s.%s", FormulaConst.Variables.PARA, FormulaConst.Variables.HORZ_ALIGN);
        String keyIf = String.format("%s.%s", FormulaConst.Variables.PARA, FormulaConst.Variables.IND_FIRST);
        String keyIl = String.format("%s.%s", FormulaConst.Variables.PARA, FormulaConst.Variables.IND_LEFT);
        String keyFlag = String.format("%s.%s", FormulaConst.Variables.PARA, FormulaConst.Variables.FLAGS);

        this.addOrRewriteRecord(keyHa, para.getHorzAlign().getValue());
        this.addOrRewriteRecord(keyIf, para.getIndFirst().getValue());
        this.addOrRewriteRecord(keyIl, para.getIndFirst().getValue());
        this.addOrRewriteRecord(keyFlag, para.getFlags().getValue());
    }

    private void setParasValues() {
        this.setShapeParasValues(FormulaConst.Variables.PARA, this.currentShape.getParas());
        if (this.currentShape.getMasterShape() != null) {
            String format = this.getMasterShapeKey(FormulaConst.Variables.PARA);
            this.setShapeParasValues(FormulaConst.Variables.PARA, this.currentShape.getMasterShape().getParas());
        }
    }

    private void setShapeParasValues(String format, ParaCollection paras) {
        if (paras == null) {
            return;
        }
        for (int i = 0; i < paras.getCount(); i++) {
            Para para = paras.get(i);
            String keyHa = String.format("%s.%s", format, FormulaConst.Variables.HORZ_ALIGN);
            String keyIf = String.format("%s.%s", format, FormulaConst.Variables.IND_FIRST);
            String keyIl = String.format("%s.%s", format, FormulaConst.Variables.IND_LEFT);
            String keyFlag = String.format("%s.%s", format, FormulaConst.Variables.FLAGS);

            this.addOrRewriteRecord(keyHa, para.getHorzAlign().getValue());
            this.addOrRewriteRecord(keyIf, para.getIndFirst().getValue());
            this.addOrRewriteRecord(keyIl, para.getIndFirst().getValue());
            this.addOrRewriteRecord(keyFlag, para.getFlags().getValue());
        }
    }
}
