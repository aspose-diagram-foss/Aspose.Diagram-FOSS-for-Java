package org.aspose.diagram;

/**
 * Contains elements that define a single layer and its properties for a page.
 */
public class Layer {

    // Private fields
    private int m_Del = ShareConst.BOOL_DEFAULT;
    private int m_IX = ShareConst.INT_DEFAULT;
    private Node m_Node;
    private Str2Value m_Name = new Str2Value(ShareConst.EMPTY);
    private ColorValue m_Color = new ColorValue(ShareConst.EMPTY, MeasureConst.UNDEFINED);
    private BoolValue m_Status = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_Visible = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_Print = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_Active = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_Lock = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_Snap = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_Glue = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private Str2Value m_NameUniv = new Str2Value(ShareConst.EMPTY);
    private DoubleValue m_ColorTrans = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);

    // Constructors
    /**
     * Constructor.
     */
    public Layer() {
        this(null);
    }

    Layer(Node parent) {
        m_Node = new LayerNode(this, parent);
    }


    /**
     * Gets the underlying node.
     */
    Node getNode() {
        return m_Node;
    }

    /**
     * Gets the node name.
     */
    String getNodeName() {
        return DGConst.LayerConst.LAYER;
    }

    /**
     * Is default state of object.
     */
    boolean isDefault() {
        return m_Del == ShareConst.BOOL_DEFAULT &&
               m_IX == ShareConst.INT_DEFAULT &&
               m_Name.isDefault() &&
               m_Color.isDefault() &&
               m_Status.isDefault() &&
               m_Visible.isDefault() &&
               m_Print.isDefault() &&
               m_Active.isDefault() &&
               m_Lock.isDefault() &&
               m_Snap.isDefault() &&
               m_Glue.isDefault() &&
               m_NameUniv.isDefault() &&
               m_ColorTrans.isDefault();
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
     * A flag indicating whether the element has been deleted locally.
     * A value of 1 indicates that the element was deleted locally.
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
     * Name element specifies the name of a layer.
     *
     * @return name element specifies the name of a layer.
     */
    public Str2Value getName() {
        return m_Name;
    }

    /**
     * The index of the color in the color table used to display the layer
     * or an RGB value specifying a custom color not in the color table (e.g. "#ff9900").
     *
     * @return the index of the color in the color table used to display the layer or an RGB value specifying a custom color not in the color table (e.g. "#ff9900").
     */
    public ColorValue getColor() {
        return m_Color;
    }

   

    /**
     * Specifies whether the layer is a valid layer for a document.
     *
     * @return the layer is a valid layer for a document.
     */
    public BoolValue getStatus() {
        return m_Status;
    }

    /**
     * Specifies whether shapes belonging to the layer are visible on the drawing page.
     *
     * @return shapes belonging to the layer are visible on the drawing page.
     */
    public BoolValue getVisible() {
        return m_Visible;
    }

    /**
     * Specifies whether shapes belonging to the layer are printed when the drawing is printed.
     *
     * @return shapes belonging to the layer are printed when the drawing is printed.
     */
    public BoolValue getPrint() {
        return m_Print;
    }

    /**
     * Specifies whether a layer is active. Shapes that are not preassigned to layers are
     * assigned to the active layer(s) when dropped on the drawing page.
     *
     * @return a layer is active. Shapes that are not preassigned to layers are assigned to the active layer(s) when dropped on the drawing page.
     */
    public BoolValue getActive() {
        return m_Active;
    }

    /**
     * Specifies whether shapes belonging to the layer are locked against being selected or edited.
     *
     * @return shapes belonging to the layer are locked against being selected or edited.
     */
    public BoolValue getLock() {
        return m_Lock;
    }

    /**
     * Specifies whether other shapes can snap to shapes assigned to the layer.
     * Shapes assigned to the layer can snap to other shapes, but other shapes cannot snap to them.
     *
     * @return other shapes can snap to shapes assigned to the layer. Shapes assigned to the layer can snap to other shapes, but other shapes cannot snap to them.
     */
    public BoolValue getSnap() {
        return m_Snap;
    }

    /**
     * Specifies whether shapes belonging to the layer can be glued to.
     *
     * @return shapes belonging to the layer can be glued to.
     */
    public BoolValue getGlue() {
        return m_Glue;
    }

    /**
     * Specifies the universal name of a layer.
     *
     * @return the universal name of a layer.
     */
    public Str2Value getNameUniv() {
        return m_NameUniv;
    }

    /**
     * Determines the degree of transparency for a layer or shape's text color,
     * from 0 (completely opaque) to 1 (completely transparent).
     *
     * @return the degree of transparency for a layer or shape's text color, from 0 (completely opaque) to 1 (completely transparent).
     */
    public DoubleValue getColorTrans() {
        return m_ColorTrans;
    }

    /**
     * Copies data from a source layer.
     *
     * @param layer Source Layer object.
     */
    void copy(Layer layer) {
        this.getActive().setValue(layer.getActive().getValue());
        this.getColor().setValue(layer.getColor().getValue());
        this.getColorTrans().setValue(layer.getColorTrans().getValue());
        this.setDel(layer.getDel());
        this.getGlue().setValue(layer.getGlue().getValue());
        this.setIX(layer.getIX());
        this.getLock().setValue(layer.getLock().getValue());
        this.getName().setValue(layer.getName().getValue());
        this.getPrint().setValue(layer.getPrint().getValue());
        this.getSnap().setValue(layer.getSnap().getValue());
        this.getStatus().setValue(layer.getStatus().getValue());
        this.getVisible().setValue(layer.getVisible().getValue());
    }

    static class LayerNode extends Node {
        // Private fields
        private Layer m_obj;

        // Public Constructors
        LayerNode(Layer obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        LayerNode(Layer obj) {
            this(obj, null);
        }

        // Public Properties
        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }

        // Protected Methods
        @Override
        protected String getInternalPath() {
            return super.getInternalPath() + String.format(ShareConst.INDEX, m_obj.getIX());
        }
    }
}
