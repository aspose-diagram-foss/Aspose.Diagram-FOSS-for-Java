package org.aspose.diagram;

/**
 * The ConnectionABCD element is an obsolete version of the Connection element and exists only for backward compatibility.
 */
public class ConnectionABCD {

    // Private fields
    private String m_Name = ShareConst.EMPTY;
    private String m_NameU = ShareConst.EMPTY;
    private int m_ID = ShareConst.INT_DEFAULT;
    private int m_Del = ShareConst.BOOL_DEFAULT;
    private int m_IX = ShareConst.INT_DEFAULT;
    private Node m_Node;
    private DoubleValue m_X = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_Y = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_A = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_B = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_C = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
    private DoubleValue m_D = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);

    // Constructors
    /**
     * Constructor.
     */
    public ConnectionABCD() {
        this(null);
    }

    /**
     * The ConnectionABCD element is an obsolete version of the Connection element and exists only for backward compatibility.
     */
    ConnectionABCD(Node parent) {
        m_Node = new ConnectionABCDNode(this, parent);
    }

    // Internal properties
    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return DGConst.ConnectionABCDConst.CONNECTION_ABCD;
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
               m_A.isDefault() &&
               m_B.isDefault() &&
               m_C.isDefault() &&
               m_D.isDefault();
    }

    // Public properties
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
     * Specifies an x-coordinate on a shape in local coordinates. The following table describes the X element based on the element that contains it.
     *
     * @return an x-coordinate on a shape in local coordinates. The following table describes the X element based on the element that contains it.
     */
    public DoubleValue getX() {
        return m_X;
    }

    /**
     * Specifies a y-coordinate on a shape in local coordinates. Local coordinates are those whose frame of reference is the shape, instead of the page.
     *
     * @return a y-coordinate on a shape in local coordinates. Local coordinates are those whose frame of reference is the shape, instead of the page.
     */
    public DoubleValue getY() {
        return m_Y;
    }

    /**
     * Represents different information depending on its parent element.
     *
     * @return different information depending on its parent element.
     */
    public DoubleValue getA() {
        return m_A;
    }

    /**
     * Represents different information depending on its parent element.
     *
     * @return different information depending on its parent element.
     */
    public DoubleValue getB() {
        return m_B;
    }

    /**
     * Represents different information based on its parent element.
     *
     * @return different information based on its parent element.
     */
    public DoubleValue getC() {
        return m_C;
    }

    /**
     * Represents different information based on its parent element.
     *
     * @return different information based on its parent element.
     */
    public DoubleValue getD() {
        return m_D;
    }

    /**
     * Creates deep copy of this instance.
     */
    @Override
    public Object clone() {
        ConnectionABCD copy = new ConnectionABCD();
        copy.m_X = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
        copy.m_X = (DoubleValue) this.m_X.clone();
        copy.m_Y = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
        copy.m_Y = (DoubleValue) this.m_Y.clone();

        copy.m_A = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
        copy.m_A = (DoubleValue) this.m_A.clone();
        copy.m_B = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
        copy.m_B = (DoubleValue) this.m_B.clone();

        copy.m_C = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
        copy.m_C = (DoubleValue) this.m_C.clone();
        copy.m_D = new DoubleValue(ShareConst.DOUBLE_DEFAULT, MeasureConst.UNDEFINED);
        copy.m_D = (DoubleValue) this.m_D.clone();

        copy.m_Del = this.m_Del;
        copy.m_IX = this.m_IX;
        copy.setID(this.getID());
        copy.setName(this.getName());
        copy.setNameU(this.getNameU());

        return copy;
    }

    // ------------------------------------------------------------------------
    // Internal Class
    // ------------------------------------------------------------------------
    /**
     * Node implementation for ConnectionABCD.
     */
    static class ConnectionABCDNode extends Node {
        private ConnectionABCD m_obj;

        ConnectionABCDNode(ConnectionABCD obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        ConnectionABCDNode(ConnectionABCD obj) {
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
