package org.aspose.diagram;

/**
 * Contains elements for one connection point defined for the shape.
 */
public class Connection {

    // Private fields
    private String m_Name = ShareConst.EMPTY;
    private String m_NameU = ShareConst.EMPTY;
    private int m_ID = ShareConst.INT_DEFAULT;
    private int m_Del = ShareConst.BOOL_DEFAULT;
    private int m_IX = ShareConst.INT_DEFAULT;
    private Node m_Node;
    private DoubleValue m_X = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_Y = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_DirX = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_DirY = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private TypeConnection m_Type = new TypeConnection(TypeConnectionValue.UNDEFINED);
    private BoolValue m_AutoGen = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
    private Str2Value m_Prompt = new Str2Value(ShareConst.EMPTY);

    // Constructors
    /**
     * Constructor.
     */
    public Connection() {
        this(null);
    }

    /**
     * Contains elements for one connection point defined for the shape.
     */
    Connection(Node parent) {
        m_Node = new ConnectionNode(this, parent);
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return DGConst.ConnectionConst.CONNECTION;
    }

    /**
     * Is default state of object
     */
    boolean isDefault() {
        return m_Name.equals(ShareConst.EMPTY) &&
               m_NameU.equals(ShareConst.EMPTY) &&
               m_ID == ShareConst.INT_DEFAULT &&
               m_Del == ShareConst.BOOL_DEFAULT &&
               m_IX == ShareConst.INT_DEFAULT &&
               m_X.isDefault() &&
               m_Y.isDefault() &&
               m_DirX.isDefault() &&
               m_DirY.isDefault() &&
               m_Type.isDefault() &&
               m_AutoGen.isDefault() &&
               m_Prompt.isDefault();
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
     * Specifies an x-coordinate on a shape in local coordinates.
     *
     * @return an x-coordinate on a shape in local coordinates.
     */
    public DoubleValue getX() {
        return m_X;
    }

    void setInternalX(DoubleValue x) {
        m_X = x;
    }

    /**
     * Specifies a y-coordinate on a shape in local coordinates. Local coordinates are those whose frame of reference is the shape, instead of the page.
     *
     * @return a y-coordinate on a shape in local coordinates. Local coordinates are those whose frame of reference is the shape, instead of the page.
     */
    public DoubleValue getY() {
        return m_Y;
    }

    void setInternalY(DoubleValue y) {
        m_Y = y;
    }

    /**
     * Specifies the x-component for the required alignment vector of a matching connection point. The DirX element is also used to orient the attached leg of a dynamic connector.
     *
     * @return the x-component for the required alignment vector of a matching connection point. The DirX element is also used to orient the attached leg of a dynamic connector.
     */
    public DoubleValue getDirX() {
        return m_DirX;
    }

    void setInternalDirX(DoubleValue dirX) {
        m_DirX = dirX;
    }

    /**
     * Specifies the y-component for the required alignment vector of a matching connection point. The DirY element is also used to orient the attached leg of a dynamic connector.
     *
     * @return the y-component for the required alignment vector of a matching connection point. The DirY element is also used to orient the attached leg of a dynamic connector.
     */
    public DoubleValue getDirY() {
        return m_DirY;
    }

    void setInternalDirY(DoubleValue dirY) {
        m_DirY = dirY;
    }

    /**
     * Specifies various types, based on the element in which it is contained.
     *
     * @return various types, based on the element in which it is contained.
     */
    public TypeConnection getType() {
        return m_Type;
    }

    void setInternalType(TypeConnection type) {
        m_Type = type;
    }

    /**
     * Specifies if the connection point is generated automatically. A value of 1 indicates that the connection point is generated automatically.
     *
     * @return if the connection point is generated automatically. A value of 1 indicates that the connection point is generated automatically.
     */
    public BoolValue getAutoGen() {
        return m_AutoGen;
    }

    void setInternalAutoGen(BoolValue autoGen) {
        m_AutoGen = autoGen;
    }

    /**
     * Contains varying prompt information, based on the element in which it is contained.
     *
     * @return varying prompt information, based on the element in which it is contained.
     */
    public Str2Value getPrompt() {
        return m_Prompt;
    }

    void setInternalPrompt(Str2Value prompt) {
        m_Prompt = prompt;
    }

    // ICloneable Members
    /**
     * Creates deep copy of this instance.
     */
    @Override
    public Object clone() {
        Connection copy = new Connection();
        copy.m_X = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
        copy.m_X = (DoubleValue) this.m_X.clone();
        copy.m_Y = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
        copy.m_Y = (DoubleValue) this.m_Y.clone();
        copy.m_DirX = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
        copy.m_DirX = (DoubleValue) this.m_DirX.clone();
        copy.m_DirY = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
        copy.m_DirY = (DoubleValue) this.m_DirY.clone();
        copy.m_Type = new TypeConnection(TypeConnectionValue.UNDEFINED);
        copy.m_Type = (TypeConnection) this.m_Type.clone();
        copy.m_AutoGen = new BoolValue(ShareConst.BOOL_DEFAULT, MeasureConst.UNDEFINED);
        copy.m_AutoGen = (BoolValue) this.m_AutoGen.clone();
        copy.m_Prompt = new Str2Value(ShareConst.EMPTY);
        copy.m_Prompt = (Str2Value) this.m_Prompt.clone();
        copy.m_Del = this.m_Del;
        copy.m_IX = this.m_IX;
        copy.setName(this.getName());
        copy.setID(this.getID());
        copy.m_NameU = this.getNameU();
        return copy;
    }

    // -----------------------------------------------------------------
    // Internal Class
    // -----------------------------------------------------------------
    /**
     * ConnectionNode is a specialized Node for a Connection.
     */
    static class ConnectionNode extends Node {
        private Connection m_obj;

        ConnectionNode(Connection obj, Node parent) {
            super(obj.getNodeName(), parent);
            m_obj = obj;
        }

        ConnectionNode(Connection obj) {
            this(obj, null);
        }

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
