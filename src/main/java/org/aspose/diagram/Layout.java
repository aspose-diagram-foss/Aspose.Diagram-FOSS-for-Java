package org.aspose.diagram;

/**
 * Contains elements that control shape placement and connector routing settings.
 */
public class Layout {

    // Private fields
    private int m_Del = ShareConst.BOOL_DEFAULT;
    private Node m_Node;
    private ShapePlaceStyle m_ShapePlaceStyle = new ShapePlaceStyle(ShapePlaceStyleValue.UNDEFINED);
    private BoolValue m_ShapePermeableX = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_ShapePermeableY = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_ShapePermeablePlace = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private ShapeFixedCode m_ShapeFixedCode = new ShapeFixedCode(ShapeFixedCodeValue.UNDEFINED);
    private ShapePlowCode m_ShapePlowCode = new ShapePlowCode(ShapePlowCodeValue.UNDEFINED);
    private ShapeRouteStyle m_ShapeRouteStyle = new ShapeRouteStyle(ShapeRouteStyleValue.UNDEFINED);
    private ConFixedCode m_ConFixedCode = new ConFixedCode(ConFixedCodeValue.UNDEFINED);
    private ConLineJumpCode m_ConLineJumpCode = new ConLineJumpCode(ConLineJumpCodeValue.UNDEFINED);
    private ConLineJumpStyle m_ConLineJumpStyle = new ConLineJumpStyle(ConLineJumpStyleValue.UNDEFINED);
    private ConLineJumpDirX m_ConLineJumpDirX = new ConLineJumpDirX(ConLineJumpDirXValue.UNDEFINED);
    private ConLineJumpDirY m_ConLineJumpDirY = new ConLineJumpDirY(ConLineJumpDirYValue.UNDEFINED);
    private ShapePlaceFlip m_ShapePlaceFlip = new ShapePlaceFlip(ShapePlaceFlipValue.UNDEFINED);
    private ConLineRouteExt m_ConLineRouteExt = new ConLineRouteExt(ConLineRouteExtValue.UNDEFINED);
    private BoolValue m_ShapeSplit = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_ShapeSplittable = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_Relationships = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private IntValue m_DisplayLevel = new IntValue(ShareConst.INT_DEFAULT, MeasureConst.UNDEFINED);

    Layout(Node parent) {
        m_Node = new LayoutNode(this, parent);
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return DGConst.LayoutConst.LAYOUT;
    }

    boolean isDefault() {
        return m_Del == ShareConst.BOOL_DEFAULT &&
               m_ShapePermeableX.isDefault() &&
               m_ShapePermeableY.isDefault() &&
               m_ShapePermeablePlace.isDefault() &&
               m_ShapeFixedCode.isDefault() &&
               m_ShapePlowCode.isDefault() &&
               m_ShapeRouteStyle.isDefault() &&
               m_ConFixedCode.isDefault() &&
               m_ConLineJumpCode.isDefault() &&
               m_ConLineJumpStyle.isDefault() &&
               m_ConLineJumpDirX.isDefault() &&
               m_ConLineJumpDirY.isDefault() &&
               m_ShapePlaceFlip.isDefault() &&
               m_ShapePlaceStyle.isDefault() &&
               m_ConLineRouteExt.isDefault() &&
               m_ShapeSplit.isDefault() &&
               m_ShapeSplittable.isDefault() &&
               m_DisplayLevel.isDefault() &&
               m_Relationships.isDefault();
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
     * Determines the placement style for children.
     *
     * @return the placement style for children.
     */
    public ShapePlaceStyle getShapePlaceStyle() {
        return m_ShapePlaceStyle;
    }

    /**
     * Sets the placement style for children.
     *
     * @param value the new placement style for children.
     */
    public void setShapePlaceStyle(ShapePlaceStyle value) {
        m_ShapePlaceStyle = value;
    }

    /**
     * Specifies whether a connector can route horizontally through a shape.
     *
     * @return a connector can route horizontally through a shape.
     */
    public BoolValue getShapePermeableX() {
        return m_ShapePermeableX;
    }

    /**
     * Specifies whether a connector can route vertically through a shape.
     *
     * @return a connector can route vertically through a shape.
     */
    public BoolValue getShapePermeableY() {
        return m_ShapePermeableY;
    }

    /**
     * Specifies whether placeable shapes can be placed on top of a shape when a user selects Lay Out Shapes (Shapes menu).
     *
     * @return placeable shapes can be placed on top of a shape when a user selects Lay Out Shapes (Shapes menu).
     */
    public BoolValue getShapePermeablePlace() {
        return m_ShapePermeablePlace;
    }

    /**
     * Specifies placement behavior for a placeable shape.
     *
     * @return placement behavior for a placeable shape.
     */
    public ShapeFixedCode getShapeFixedCode() {
        return m_ShapeFixedCode;
    }

    /**
     * Specifies whether a placeable shape moves away when you drag another placeable shape near the shape on the drawing page.
     *
     * @return a placeable shape moves away when you drag another placeable shape near the shape on the drawing page.
     */
    public ShapePlowCode getShapePlowCode() {
        return m_ShapePlowCode;
    }

    /**
     * Specifies the routing style and direction for a connector on the drawing page.
     *
     * @return the routing style and direction for a connector on the drawing page.
     */
    public ShapeRouteStyle getShapeRouteStyle() {
        return m_ShapeRouteStyle;
    }

    /**
     * Determines when a connector reroutes.
     *
     * @return when a connector reroutes.
     */
    public ConFixedCode getConFixedCode() {
        return m_ConFixedCode;
    }

    /**
     * Determines whether a connector jumps when two connectors cross,.
     *
     * @return a connector jumps when two connectors cross,.
     */
    public ConLineJumpCode getConLineJumpCode() {
        return m_ConLineJumpCode;
    }

    /**
     * Determines the line jump style for line jumps on a dynamic connector.
     *
     * @return the line jump style for line jumps on a dynamic connector.
     */
    public ConLineJumpStyle getConLineJumpStyle() {
        return m_ConLineJumpStyle;
    }

    /**
     * Determines the line jump direction for line jumps occurring on a horizontal segment of a dynamic connector.
     *
     * @return the line jump direction for line jumps occurring on a horizontal segment of a dynamic connector.
     */
    public ConLineJumpDirX getConLineJumpDirX() {
        return m_ConLineJumpDirX;
    }

    /**
     * Determines the line jump direction for line jumps occurring on a vertical segment of a dynamic connector.
     *
     * @return the line jump direction for line jumps occurring on a vertical segment of a dynamic connector.
     */
    public ConLineJumpDirY getConLineJumpDirY() {
        return m_ConLineJumpDirY;
    }

    /**
     * Specifies how a placeable shape flips and/or rotates on the page when a user selects Lay Out Shapes (Shapes menu).
     *
     * @return how a placeable shape flips and/or rotates on the page when a user selects Lay Out Shapes (Shapes menu).
     */
    public ShapePlaceFlip getShapePlaceFlip() {
        return m_ShapePlaceFlip;
    }

    /**
     * Determines the appearance of a connector.
     *
     * @return the appearance of a connector.
     */
    public ConLineRouteExt getConLineRouteExt() {
        return m_ConLineRouteExt;
    }

    /**
     * Determines whether this shape can split shapes that are splittable.
     *
     * @return this shape can split shapes that are splittable.
     */
    public BoolValue getShapeSplit() {
        return m_ShapeSplit;
    }

    /**
     * Determines whether this 1-D shape can be split.
     *
     * @return this 1-D shape can be split.
     */
    public BoolValue getShapeSplittable() {
        return m_ShapeSplittable;
    }

    /**
     * Stores the relationships between containers, lists, callouts, and shapes.
     *
     * @return stores the relationships between containers, lists, callouts, and shapes.
     */
    public BoolValue getRelationships() {
        return m_Relationships;
    }

    /**
     * Determines the display level band (the relative range of Z-order grouping) for the shape.
     *
     * @return the display level band (the relative range of Z-order grouping) for the shape.
     */
    public IntValue getDisplayLevel() {
        return m_DisplayLevel;
    }

    static class LayoutNode extends Node {
        private Layout m_obj;

        LayoutNode(Layout obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        LayoutNode(Layout obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }
    }

    @Override
    public Object clone() {
        Layout copy = new Layout(this.getNode());

        copy.m_ConFixedCode = new ConFixedCode(ConFixedCodeValue.UNDEFINED);
        copy.m_ConFixedCode.setValue(this.m_ConFixedCode.getValue());
        copy.m_ConFixedCode.setUfe((UnitFormulaErr) this.m_ConFixedCode.getUfe().clone());

        copy.m_ShapePlaceStyle = new ShapePlaceStyle(ShapePlaceStyleValue.UNDEFINED);
        copy.m_ShapePlaceStyle.setValue(this.m_ShapePlaceStyle.getValue());
        copy.m_ShapePlaceStyle.setUfe((UnitFormulaErr) this.m_ShapePlaceStyle.getUfe().clone());

        copy.m_ShapePermeableX = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
        copy.m_ShapePermeableX.setValue(this.m_ShapePermeableX.getValue());
        copy.m_ShapePermeableX.setUfe((UnitFormulaErr) this.m_ShapePermeableX.getUfe().clone());

        copy.m_ShapePermeableY = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
        copy.m_ShapePermeableY.setValue(this.m_ShapePermeableY.getValue());
        copy.m_ShapePermeableY.setUfe((UnitFormulaErr) this.m_ShapePermeableY.getUfe().clone());

        copy.m_ShapePermeablePlace = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
        copy.m_ShapePermeablePlace.setValue(this.m_ShapePermeablePlace.getValue());
        copy.m_ShapePermeablePlace.setUfe((UnitFormulaErr) this.m_ShapePermeablePlace.getUfe().clone());

        copy.m_ShapeFixedCode = new ShapeFixedCode(ShapeFixedCodeValue.UNDEFINED);
        copy.m_ShapeFixedCode.setValue(this.m_ShapeFixedCode.getValue());
        copy.m_ShapeFixedCode.setUfe((UnitFormulaErr) this.m_ShapeFixedCode.getUfe().clone());

        copy.m_ShapePlowCode = new ShapePlowCode(ShapePlowCodeValue.UNDEFINED);
        copy.m_ShapePlowCode.setValue(this.m_ShapePlowCode.getValue());
        copy.m_ShapePlowCode.setUfe((UnitFormulaErr) this.m_ShapePlowCode.getUfe().clone());

        copy.m_ShapeRouteStyle = new ShapeRouteStyle(ShapeRouteStyleValue.UNDEFINED);
        copy.m_ShapeRouteStyle.setValue(this.m_ShapeRouteStyle.getValue());
        copy.m_ShapeRouteStyle.setUfe((UnitFormulaErr) this.m_ShapeRouteStyle.getUfe().clone());

        copy.m_ConFixedCode = new ConFixedCode(ConFixedCodeValue.UNDEFINED);
        copy.m_ConFixedCode.setValue(this.m_ConFixedCode.getValue());
        copy.m_ConFixedCode.setUfe((UnitFormulaErr) this.m_ConFixedCode.getUfe().clone());

        copy.m_ConLineJumpCode = new ConLineJumpCode(ConLineJumpCodeValue.UNDEFINED);
        copy.m_ConLineJumpCode.setValue(this.m_ConLineJumpCode.getValue());
        copy.m_ConLineJumpCode.setUfe((UnitFormulaErr) this.m_ConLineJumpCode.getUfe().clone());

        copy.m_ConLineJumpStyle = new ConLineJumpStyle(ConLineJumpStyleValue.UNDEFINED);
        copy.m_ConLineJumpStyle.setValue(this.m_ConLineJumpStyle.getValue());
        copy.m_ConLineJumpStyle.setUfe((UnitFormulaErr) this.m_ConLineJumpStyle.getUfe().clone());

        copy.m_ConLineJumpDirX = new ConLineJumpDirX(ConLineJumpDirXValue.UNDEFINED);
        copy.m_ConLineJumpDirX.setValue(this.m_ConLineJumpDirX.getValue());
        copy.m_ConLineJumpDirX.setUfe((UnitFormulaErr) this.m_ConLineJumpDirX.getUfe().clone());

        copy.m_ConLineJumpDirY = new ConLineJumpDirY(ConLineJumpDirYValue.UNDEFINED);
        copy.m_ConLineJumpDirY.setValue(this.m_ConLineJumpDirY.getValue());
        copy.m_ConLineJumpDirY.setUfe((UnitFormulaErr) this.m_ConLineJumpDirY.getUfe().clone());

        copy.m_ShapePlaceFlip = new ShapePlaceFlip(ShapePlaceFlipValue.UNDEFINED);
        copy.m_ShapePlaceFlip.setValue(this.m_ShapePlaceFlip.getValue());
        copy.m_ShapePlaceFlip.setUfe((UnitFormulaErr) this.m_ShapePlaceFlip.getUfe().clone());

        copy.m_ConLineRouteExt = new ConLineRouteExt(ConLineRouteExtValue.UNDEFINED);
        copy.m_ConLineRouteExt.setValue(this.m_ConLineRouteExt.getValue());
        copy.m_ConLineRouteExt.setUfe((UnitFormulaErr) this.m_ConLineRouteExt.getUfe().clone());

        copy.m_ShapeSplit = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
        copy.m_ShapeSplit.setValue(this.m_ShapeSplit.getValue());
        copy.m_ShapeSplit.setUfe((UnitFormulaErr) this.m_ShapeSplit.getUfe().clone());

        copy.m_ShapeSplittable = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
        copy.m_ShapeSplittable.setValue(this.m_ShapeSplittable.getValue());
        copy.m_ShapeSplittable.setUfe((UnitFormulaErr) this.m_ShapeSplittable.getUfe().clone());

        copy.m_Relationships = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
        copy.m_Relationships.setValue(this.m_Relationships.getValue());
        copy.m_Relationships.setUfe((UnitFormulaErr) this.m_Relationships.getUfe().clone());

        copy.m_DisplayLevel = new IntValue(ShareConst.INT_DEFAULT, MeasureConst.UNDEFINED);
        copy.m_DisplayLevel.setValue(this.m_DisplayLevel.getValue());
        copy.m_DisplayLevel.setUfe((UnitFormulaErr) this.m_DisplayLevel.getUfe().clone());

        copy.setDel(this.getDel());
        return copy;
    }
}
