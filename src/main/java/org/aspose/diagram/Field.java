package org.aspose.diagram;

/**
 * Contains elements that specify functions and formulas inserted in the shape's text.
 */
public class Field {

    // Private fields
    private int m_Del = ShareConst.BOOL_DEFAULT;
    private int m_IX = ShareConst.INT_DEFAULT;
    private Node m_Node;
    private Value m_Value;
    private DoubleValue m_EditMode = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private Value m_Format;
    private TypeField m_Type = new TypeField(TypeFieldValue.UNDEFINED);
    private DoubleValue m_UICat = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_UICod = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_UIFmt = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private Calendar m_Calendar = new Calendar(CalendarValue.UNDEFINED);
    private ObjectKind m_ObjectKind = new ObjectKind(ObjectKindValue.UNDEFINED);

    // Constructors
    /**
     * Constructor.
     */
    public Field() {
        this(null);
    }

    Field(Node parent) {
        m_Node = new FieldNode(this, parent);
        m_Value = new Value(DGConst.VALUE, m_Node);
        m_Format = new Value(DGConst.FieldConst.FORMAT, m_Node);
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return DGConst.FieldConst.FIELD;
    }

    /** Is default state of object */
    boolean isDefault() {
        return m_Del == ShareConst.BOOL_DEFAULT &&
               m_IX == ShareConst.INT_DEFAULT &&
               m_Value.isDefault() &&
               m_EditMode.isDefault() &&
               m_Format.isDefault() &&
               m_Type.isDefault() &&
               m_UICat.isDefault() &&
               m_UICod.isDefault() &&
               m_UIFmt.isDefault() &&
               m_Calendar.isDefault() &&
               m_ObjectKind.isDefault();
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
     * A flag indicating whether the element has been deleted locally. A value of 1 indicates that
     * the element was deleted locally.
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
     * It contains the value for a text field.
     *
     * @return it contains the value for a text field.
     */
    public Value getValue() {
        return m_Value;
    }

    /**
     * Reserved for future use.
     *
     * @return reserved for future use.
     */
    public DoubleValue getEditMode() {
        return m_EditMode;
    }

    /**
     * Format element specifies the formatting for a text field that is a string, number, date or
     * time, duration, or currency. The text field type is specified in the corresponding Type
     * element.
     *
     * @return format element specifies the formatting for a text field that is a string, number, date or time, duration, or currency. The text field type is specified in the corresponding Type element.
     */
    public Value getFormat() {
        return m_Format;
    }

    /**
     * Type specifies a data type for the text field value.
     *
     * @return type specifies a data type for the text field value.
     */
    public TypeField getType() {
        return m_Type;
    }

    /**
     * Specifies the category of an inserted field in versions of Microsoft Visio earlier than Visio 2000.
     *
     * @return the category of an inserted field in versions of Microsoft Visio earlier than Visio 2000.
     */
    public DoubleValue getUICat() {
        return m_UICat;
    }

    /**
     * Specifies the code of an inserted field in versions of Microsoft Visio earlier than Visio 2000.
     *
     * @return the code of an inserted field in versions of Microsoft Visio earlier than Visio 2000.
     */
    public DoubleValue getUICod() {
        return m_UICod;
    }

    /**
     * Specifies the format of an inserted field in versions of Microsoft Visio earlier than Visio 2000.
     *
     * @return the format of an inserted field in versions of Microsoft Visio earlier than Visio 2000.
     */
    public DoubleValue getUIFmt() {
        return m_UIFmt;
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
     * Indicates the type of text field.
     *
     * @return the type of text field.
     */
    public ObjectKind getObjectKind() {
        return m_ObjectKind;
    }

    // ICloneable Members
    /**
     * Creates deep copy of this instance.
     */
    @Override
    public Object clone() {
        Field copy = new Field(this.getNode());
        copy.m_Value = (Value) this.m_Value.clone();
        copy.m_Format = (Value) this.m_Format.clone();
        copy.m_EditMode = (DoubleValue) this.m_EditMode.clone();
        copy.m_Type = (TypeField) this.m_Type.clone();
        copy.m_UICat = (DoubleValue) this.m_UICat.clone();
        copy.m_UICod = (DoubleValue) this.m_UICod.clone();
        copy.m_UIFmt = (DoubleValue) this.m_UIFmt.clone();
        copy.m_Calendar = (Calendar) this.m_Calendar.clone();
        copy.m_ObjectKind = (ObjectKind) this.m_ObjectKind.clone();
        copy.setIX(this.getIX());
        copy.setDel(this.getDel());
        return copy;
    }

    static class FieldNode extends Node {
        private Field m_obj;

        // Constructors
        FieldNode(Field obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        FieldNode(Field obj) {
            this(obj, null);
        }

        // Overrides
        @Override
        boolean isDefault() {
            return m_obj.isDefault();
        }

        @Override
        protected String getInternalPath() {
            return super.getInternalPath() + String.format(ShareConst.INDEX, m_obj.getIX());
        }
    }
}
