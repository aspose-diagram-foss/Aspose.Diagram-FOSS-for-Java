package org.aspose.diagram;

/**
 * Contains elements for defining custom properties and elements for associating data with a shape.
 */
public class Prop {

    // Private fields
    private int m_Del = ShareConst.BOOL_DEFAULT;
    private String m_Name = ShareConst.EMPTY;
    private String m_NameU = ShareConst.EMPTY;
    private int m_ID = ShareConst.INT_DEFAULT;
    private int m_IX = ShareConst.INT_DEFAULT;
    private Node m_Node;
    private Value m_Value;
    private Str2Value m_Prompt = new Str2Value(ShareConst.EMPTY);
    private Str2Value m_Label = new Str2Value(ShareConst.EMPTY);
    private StrValue m_Format = new StrValue(ShareConst.EMPTY);
    private Str2Value m_SortKey = new Str2Value(ShareConst.EMPTY);
    private TypeProp m_Type = new TypeProp(TypePropValue.UNDEFINED);
    private BoolValue m_Invisible = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private BoolValue m_Verify = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private IntValue m_LangID = new IntValue(ShareConst.INT_DEFAULT, MeasureConst.UNDEFINED);
    private Calendar m_Calendar = new Calendar(CalendarValue.UNDEFINED);


    // Constructors
    /**
     * Constructor.
     */
    public Prop() {
        this(null);
    }

    /** Contains elements for defining custom properties and elements for associating data with a shape. */
    Prop(Node parent) {
        this.m_Node = new PropNode(this, parent);
        this.m_Value = new Value(DGConst.VALUE, this.m_Node);
        setID(1);
    }


    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return DGConst.PropConst.PROP;
    }

    /**
     * Is default state of object
     */
    boolean isDefault() {
        return m_Del == ShareConst.BOOL_DEFAULT &&
               (m_Name == null ? ShareConst.EMPTY == null : m_Name.equals(ShareConst.EMPTY)) &&
               (m_NameU == null ? ShareConst.EMPTY == null : m_NameU.equals(ShareConst.EMPTY)) &&
               m_ID == ShareConst.INT_DEFAULT &&
               m_Value.isDefault() &&
               m_Prompt.isDefault() &&
               m_Label.isDefault() &&
               m_Format.isDefault() &&
               m_SortKey.isDefault() &&
               m_Type.isDefault() &&
               m_Invisible.isDefault() &&
               m_Verify.isDefault() &&
               m_LangID.isDefault() &&
               m_Calendar.isDefault();
    }

    /**
     * Contains solution-specific, well-formed XML data that is prefixed in an explicit namespace and is stored with a document.
     *
     * @return solution-specific, well-formed XML data that is prefixed in an explicit namespace and is stored with a document.
     */
    public Value getValue() {
        return m_Value;
    }

    /**
     * The name of the element.
     *
     * @return the name of the element.
     */
    public String getName() {
        return m_Name;
    }

    /**
     * Sets the name of the element.
     *
     * @param value the new name of the element.
     */
    public void setName(String value) {
        m_Name = value;
    }

    /**
     * The universal name of the element.
     *
     * @return the universal name of the element.
     */
    public String getNameU() {
        return m_NameU;
    }

    /**
     * Sets the universal name of the element.
     *
     * @param value the new universal name of the element.
     */
    public void setNameU(String value) {
        m_NameU = value;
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
     * The unique ID of the element within its parent element.
     *
     * @return the unique ID of the element within its parent element.
     */
    public int getID() {
        return m_ID;
    }

    /**
     * Sets the unique ID of the element within its parent element.
     *
     * @param value the new unique ID of the element within its parent element.
     */
    public void setID(int value) {
        m_ID = value;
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
     * Prompt element specifies descriptive or instructional text that appears to users in the Custom Properties dialog box when the property is selected. This text also appears as a tool tip when the mouse pointer is paused over the property in the Custom Properties window.
     *
     * @return prompt element specifies descriptive or instructional text that appears to users in the Custom Properties dialog box when the property is selected. This text also appears as a tool tip when the mouse pointer is paused over the property in the Custom Properties window.
     */
    public Str2Value getPrompt() {
        return m_Prompt;
    }

    /**
     * Specifies the label that appears to users in the Custom Properties dialog box.
     *
     * @return the label that appears to users in the Custom Properties dialog box.
     */
    public Str2Value getLabel() {
        return m_Label;
    }

    /**
     * Format element specifies the formatting of a custom property that is a string, fixed list, number, variable list, date or time, duration, or currency. The custom property type is specified in the corresponding Type element.
     *
     * @return format element specifies the formatting of a custom property that is a string, fixed list, number, variable list, date or time, duration, or currency. The custom property type is specified in the corresponding Type element.
     */
    public StrValue getFormat() {
        return m_Format;
    }

    /**
     * It specifies a key that determines the order in which custom properties are listed in the application's user interface.
     *
     * @return it specifies a key that determines the order in which custom properties are listed in the application's user interface.
     */
    public Str2Value getSortKey() {
        return m_SortKey;
    }

    /**
     * Type specifies a data type for the custom property value.
     *
     * @return type specifies a data type for the custom property value.
     */
    public TypeProp getType() {
        return m_Type;
    }

    /**
     * Invisible element specifies whether the custom property is visible in the Custom Properties dialog box in Microsoft Visio.
     *
     * @return invisible element specifies whether the custom property is visible in the Custom Properties dialog box in Microsoft Visio.
     */
    public BoolValue getInvisible() {
        return m_Invisible;
    }

    /**
     * Specifies whether the user is queried to enter custom property information for a shape when an instance is created or the shape is duplicated or copied.
     *
     * @return the user is queried to enter custom property information for a shape when an instance is created or the shape is duplicated or copied.
     */
    public BoolValue getVerify() {
        return m_Verify;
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
     * Determines the calendar that is used for custom properties, text fields, and element formulas.
     *
     * @return the calendar that is used for custom properties, text fields, and element formulas.
     */
    public Calendar getCalendar() {
        return m_Calendar;
    }

    /**
     * Creates deep copy of this instance.
     */
    public Prop clone() {
        Prop clone = new Prop();
        clone.setID(this.getID());
        clone.setDel(this.getDel());
        clone.setName(this.getName());
        clone.setNameU(this.getNameU());

        clone.getPrompt().setValue(this.getPrompt().getValue());
        clone.getPrompt().setUfe((UnitFormulaErr) this.getPrompt().getUfe().clone());

        clone.getCalendar().setValue(this.getCalendar().getValue());
        clone.getCalendar().setUfe((UnitFormulaErr) this.getCalendar().getUfe().clone());

        clone.getFormat().setValue(this.getFormat().getValue());
        clone.getFormat().setUfe((UnitFormulaErr) this.getFormat().getUfe().clone());

        clone.getInvisible().setValue(this.getInvisible().getValue());
        clone.getInvisible().setUfe((UnitFormulaErr) this.getInvisible().getUfe().clone());

        clone.getLabel().setValue(this.getLabel().getValue());
        clone.getLabel().setUfev((UnitFormulaErrV) this.getLabel().getUfev().clone());

        clone.getLangID().setValue(this.getLangID().getValue());
        clone.getLangID().setUfe((UnitFormulaErr) this.getLangID().getUfe().clone());

        clone.getSortKey().setValue(this.getSortKey().getValue());
        clone.getSortKey().setUfe((UnitFormulaErr) this.getSortKey().getUfe().clone());

        clone.getValue().setVal(this.getValue().getVal());
        clone.getValue().setUfev((UnitFormulaErrV) this.getValue().getUfev().clone());

        clone.getType().setValue(this.getType().getValue());
        clone.getType().setUfe((UnitFormulaErr) this.getType().getUfe().clone());

        clone.getVerify().setValue(this.getVerify().getValue());
        clone.getVerify().setUfe((UnitFormulaErr) this.getVerify().getUfe().clone());

        clone.setIX(this.getIX());
        return clone;
    }

    // ------------------------------------------------------------------------
    // Nested class PropNode
    // ------------------------------------------------------------------------
    static class PropNode extends Node {
        private Prop m_obj;

        PropNode(Prop obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        PropNode(Prop obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }

        @Override
        protected String getInternalPath() {
            return super.getInternalPath() + String.format(ShareConst.INDEX, m_obj.getID());
        }
    }
}
