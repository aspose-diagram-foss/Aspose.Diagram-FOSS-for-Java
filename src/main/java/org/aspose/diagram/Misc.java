package org.aspose.diagram;

/**
 * Contains various elements of shapes and groups, such as those that control selection highlighting and visibility.
 */
public class Misc {

    // Private fields
    private int m_Del = ShareConst.BOOL_DEFAULT;
    private Node m_Node;
    private BoolValue m_NoObjHandles = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_NonPrinting = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_NoCtlHandles = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_NoAlignBox = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_UpdateAlignBox = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_HideText = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private DynFeedback m_DynFeedback = new DynFeedback(DynFeedbackValue.UNDEFINED);
    private GlueType m_GlueType = new GlueType(GlueTypeValue.UNDEFINED);
    private WalkPreference m_WalkPreference = new WalkPreference(WalkPreferenceValue.UNDEFINED);
    private DoubleValue m_BegTrigger = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_EndTrigger = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private ObjType m_ObjType = new ObjType(ObjTypeValue.UNDEFINED);
    private Str2Value m_Comment = new Str2Value(ShareConst.EMPTY);
    private BoolValue m_IsDropSource = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_IsReplaceLockShapeData = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_NoLiveDynamics = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_LocalizeMerge = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private Calendar m_Calendar = new Calendar(CalendarValue.UNDEFINED);
    private IntValue m_LangID = new IntValue(ShareConst.INT_DEFAULT, MeasureConst.UNDEFINED);
    private Str2Value m_ShapeKeywords = new Str2Value(ShareConst.EMPTY);
    private DoubleValue m_DropOnPageScale = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);

    Misc(Node parent) {
        m_Node = new MiscNode(this, parent);
    }


    /**
     * Gets the associated Node.
     */
    Node getNode() {
        return m_Node;
    }

    /**
     * Gets the node name.
     */
    String getNodeName() {
        return DGConst.MiscConst.MISC;
    }

    /**
     * Determines whether the object is in its default state.
     */
    boolean isDefault() {
        return m_Del == ShareConst.BOOL_DEFAULT &&
               m_NoObjHandles.isDefault() &&
               m_NonPrinting.isDefault() &&
               m_NoCtlHandles.isDefault() &&
               m_NoAlignBox.isDefault() &&
               m_UpdateAlignBox.isDefault() &&
               m_HideText.isDefault() &&
               m_DynFeedback.isDefault() &&
               m_GlueType.isDefault() &&
               m_WalkPreference.isDefault() &&
               m_BegTrigger.isDefault() &&
               m_EndTrigger.isDefault() &&
               m_ObjType.isDefault() &&
               m_Comment.isDefault() &&
               m_IsDropSource.isDefault() &&
               m_NoLiveDynamics.isDefault() &&
               m_LocalizeMerge.isDefault() &&
               m_Calendar.isDefault() &&
               m_LangID.isDefault() &&
               m_ShapeKeywords.isDefault() &&
               m_IsReplaceLockShapeData.isDefault() &&
               m_DropOnPageScale.isDefault();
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
     * Specifies whether selection handles are displayed when the shape is selected.
     *
     * @return selection handles are displayed when the shape is selected.
     */
    public BoolValue getNoObjHandles() {
        return m_NoObjHandles;
    }

    /**
     * Specifies whether a selected shape can be printed.
     *
     * @return a selected shape can be printed.
     */
    public BoolValue getNonPrinting() {
        return m_NonPrinting;
    }

    /**
     * Specifies whether control handles are displayed when the shape is selected.
     *
     * @return control handles are displayed when the shape is selected.
     */
    public BoolValue getNoCtlHandles() {
        return m_NoCtlHandles;
    }

    /**
     * Specifies whether the selection rectangle is displayed when the shape is selected.
     *
     * @return the selection rectangle is displayed when the shape is selected.
     */
    public BoolValue getNoAlignBox() {
        return m_NoAlignBox;
    }

    /**
     * Specifies whether to recalculate a shape's selection rectangle whenever a control handle is moved.
     *
     * @return to recalculate a shape's selection rectangle whenever a control handle is moved.
     */
    public BoolValue getUpdateAlignBox() {
        return m_UpdateAlignBox;
    }

    /**
     * Hides the text for a shape. You can view text, edit properties, and apply styles to the text in the text block,
     * although the changes will not appear until you specify the HideText element as 0.
     *
     * @return hides the text for a shape. You can view text, edit properties, and apply styles to the text in the text block, although the changes will not appear until you specify the HideText element as 0.
     */
    public BoolValue getHideText() {
        return m_HideText;
    }

    /**
     * Specifies the type of visual feedback provided to users when they drag a connector.
     *
     * @return the type of visual feedback provided to users when they drag a connector.
     */
    public DynFeedback getDynFeedback() {
        return m_DynFeedback;
    }

    /**
     * Specifies whether dynamic (shape-to-shape) glue is allowed when connecting to a shape.
     *
     * @return dynamic (shape-to-shape) glue is allowed when connecting to a shape.
     */
    public GlueType getGlueType() {
        return m_GlueType;
    }

    /**
     * Specifies whether an endpoint of a 1-D shape moves to a horizontal or vertical connection point on the shape it is glued to,
     * using dynamic glue, when the shape is moved to an ambiguous position.
     *
     * @return an endpoint of a 1-D shape moves to a horizontal or vertical connection point on the shape it is glued to, using dynamic glue, when the shape is moved to an ambiguous position.
     */
    public WalkPreference getWalkPreference() {
        return m_WalkPreference;
    }

    /**
     * Contains a trigger formula generated by Microsoft Visio that determines whether to move the begin point of a 1-D shape
     * to maintain its connection to another shape.
     *
     * @return a trigger formula generated by Microsoft Visio that determines whether to move the begin point of a 1-D shape to maintain its connection to another shape.
     */
    public DoubleValue getBegTrigger() {
        return m_BegTrigger;
    }

    /**
     * Contains a trigger formula generated by Microsoft Visio. This trigger formula determines whether to move the end point of a 1-D shape
     * to maintain its connection to another shape.
     *
     * @return a trigger formula generated by Microsoft Visio. This trigger formula determines whether to move the end point of a 1-D shape to maintain its connection to another shape.
     */
    public DoubleValue getEndTrigger() {
        return m_EndTrigger;
    }

    /**
     * Specifies whether objects are placeable or routable in diagrams when you use Microsoft Visio to lay out shapes on the drawing page.
     *
     * @return objects are placeable or routable in diagrams when you use Microsoft Visio to lay out shapes on the drawing page.
     */
    public ObjType getObjType() {
        return m_ObjType;
    }

    /**
     * Contains the comment text in string format for a shape.
     *
     * @return the comment text in string format for a shape.
     */
    public Str2Value getComment() {
        return m_Comment;
    }

    /**
     * Specifies whether the shape can be added to a group by dropping it onto the group.
     *
     * @return the shape can be added to a group by dropping it onto the group.
     */
    public BoolValue getIsDropSource() {
        return m_IsDropSource;
    }

    /**
     * Indicates whether the values of specified cells in a master shape overwrite the values (including local values) of a shape being replaced during a shape replacement operation.
     *
     * @return the values of specified cells in a master shape overwrite the values (including local values) of a shape being replaced during a shape replacement operation.
     */
    public BoolValue getIsReplaceLockShapeData() {
        return m_IsReplaceLockShapeData;
    }

    /**
     * Specifies whether a shape dynamically resizes or rotates as the user manipulates it.
     *
     * @return a shape dynamically resizes or rotates as the user manipulates it.
     */
    public BoolValue getNoLiveDynamics() {
        return m_NoLiveDynamics;
    }

    /**
     * Determines whether shapes are localized (whether their LangID element is reset) when they are copied between documents.
     *
     * @return shapes are localized (whether their LangID element is reset) when they are copied between documents.
     */
    public BoolValue getLocalizeMerge() {
        return m_LocalizeMerge;
    }

    /**
     * Determines the calendar that is used for custom properties, text fields, and element formulas.
     *
     * @return the calendar that is used for custom properties, text fields, and element formulas.
     */
    public Calendar getCalendar() {
        return m_Calendar;
    }

    /**
     * Indicates the locale ID (LCID) of the language in which the cell formula, text, custom property, or comment was entered.
     *
     * @return the locale ID (LCID) of the language in which the cell formula, text, custom property, or comment was entered.
     */
    public IntValue getLangID() {
        return m_LangID;
    }

    /**
     * Contains search keywords that have been assigned to custom master shapes.
     *
     * @return search keywords that have been assigned to custom master shapes.
     */
    public Str2Value getShapeKeywords() {
        return m_ShapeKeywords;
    }

    /**
     * Determines the percentage by which a shape is scaled when it is dropped on the drawing page.
     *
     * @return the percentage by which a shape is scaled when it is dropped on the drawing page.
     */
    public DoubleValue getDropOnPageScale() {
        return m_DropOnPageScale;
    }

    // Internal nested class (public in Java)
    static class MiscNode extends Node {
        private Misc m_obj;

        /**
         * Constructs a MiscNode with the given Misc owner and parent node.
         */
        MiscNode(Misc obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        /**
         * Constructs a MiscNode with the given Misc owner and no parent.
         */
        MiscNode(Misc obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }
    }
}
